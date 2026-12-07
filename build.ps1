$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force out | Out-Null
$src = @(Get-ChildItem Hamza,Abdullah,Masroor,tests -Filter *.java -Recurse | ForEach-Object FullName)
& javac --release 17 -d out @src
if($LASTEXITCODE -ne 0){throw 'Compilation failed'}
& java -cp out pdc.Smoke
if($LASTEXITCODE -ne 0){throw 'Smoke test failed'}
