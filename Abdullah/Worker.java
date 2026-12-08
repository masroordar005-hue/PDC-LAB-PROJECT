package pdc;
import java.net.*;import java.io.*;
public class Worker {public static void main(String[] args)throws Exception{int port=Integer.parseInt(args[0]);try(ServerSocket server=new ServerSocket(port,50,InetAddress.getByName("127.0.0.1"))){System.out.println("Worker on "+port);while(true){try(Socket s=server.accept()){s.setSoTimeout(10000);DataInputStream in=new DataInputStream(s.getInputStr