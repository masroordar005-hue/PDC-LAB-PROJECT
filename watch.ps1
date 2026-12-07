param([Parameter(Mandatory=$true)][ValidateSet('Masroor','Hamza','Abdullah')][string]$Member,[int]$Minutes=10)
$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
$branch=$Member.ToLowerInvariant()
if((git branch --show-current) -ne $branch){throw "Checkout $branch first"}
while($true){
 if((git branch --show-current) -ne $branch){throw 'Branch changed'}
 $changes = @(git status --porcelain -- $Member)
 if($changes.Count -gt 0){
  try {
   & "$PSScriptRoot\build.ps1"
   git add -- $Member
   if($LASTEXITCODE -ne 0){throw 'git add failed'}
   git diff --cached --quiet -- $Member
   if($LASTEXITCODE -eq 1){
    git commit --only -m "$Member`: tested module update" -- $Member
    if($LASTEXITCODE -ne 0){throw 'Commit failed'}
   }
  }catch{Write-Warning $_}
 }
 git push origin "HEAD:refs/heads/$branch"
 if($LASTEXITCODE -ne 0){Write-Warning 'Push failed; check credentials or remote branch'}
 Start-Sleep -Seconds ($Minutes*60)
}
