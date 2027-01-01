package Multithreading;

public class p1 extends Thread{
    @Override
    public void run() {
        for (int i = 1;i<300;i++){
            System.out.println(Thread.currentThread().getName());
        }
    }
}

