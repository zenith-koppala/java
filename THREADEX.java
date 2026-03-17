import java.io.*;
 class MyThread extends Thread {
   public void run(){
    for(int i=1;i<=100;i++){
        System.out.println("Thread one :"+i);
        try{
            Thread.sleep(700);
            } catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
   }
  
class ThreadTwo implements Runnable{
    public void run(){
        for(int i=101;i<=200;i++){
            System.out.println("Thread two :"+i);
            try{
                Thread.sleep(1500);
            } catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
   class THREADEX {
    public static void main(String args[]){
        MyThread t1=new MyThread();
        Thread t2=new Thread(new ThreadTwo());
        t1.start();
        t2.start();
        
    }
   }