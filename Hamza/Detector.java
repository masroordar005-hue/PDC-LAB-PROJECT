package pdc;
import java.net.URI;
import java.util.*;
import java.util.concurrent.*;
public class Detector {
 public static int score(String s){try{URI u=URI.create(s);String h=u.getHost();if(h==null||!Set.of("http","https").contains(u.getScheme()))return -1;int n=0; if(u.getScheme().equals("http"))n++;if(h.matches("[0-9.]+"))n+=2;if(u.getUserInfo()!=null)n+=2;if(s.toLowerCase(Locale.ROOT).matches(".*(verify|login|password|urgent).*"))n+=2;if(s.length()>100)n++;return n;}catch(Exception e){return -1;}}
 public static int[] sequential(List<String> a){return a.stream().mapToInt(Detector::score).toArray();}
 public static int[] parallel(List<String> a,int threads)throws Exception{ExecutorService pool=Executors.newFixedThreadPool(threads);try{List<Callable<Integer>> jobs=new ArrayList<>();for(String s:a)jobs.add(()->score(s));var results=pool.invokeAll(jobs);int[] out=new int[a.size()];for(int i=0;i<out.length;i++)out[i]=results.get(i).get();return out;}finally{pool.shutdownNow();}}
 public static int[] forkJoin(List<String> a,int threads){int[] out=new int[a.size()];ForkJoinPool p=new ForkJoinPool(threads);try{p.invoke(new Task(a,out,0,a.size()));return out;}finally{p.shutdown();}}
 static class Task extends RecursiveAction{final List<String>a;final int[]o;final int l,r;Task(List<String>a,int[]o,int l,int r){this.a=a;this.o=o;this.l=l;this.r=r;}protected void compute(){if(r-l<=32){for(int i=l;i<r;i++)o[i]=score(a.get(i));}else{int m=(l+r)/2;invokeAll(new Task(a,o,l,m),new Task(a,o,m,r));}}}
}
