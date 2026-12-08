package pdc;
import java.net.*;import java.io.*;import java.util.*;import java.util.concurrent.*;
public class Master {public static int[] scan(List<String>a,List<Integer> ports)throws Exception{if(ports.isEmpty())throw new IllegalArgumentException("No workers");int[] out=new int[a.size()];ExecutorService p=Executors.newFixedThreadPool(ports.size());try{List<Callable<Void>> jobs=new ArrayList<>(