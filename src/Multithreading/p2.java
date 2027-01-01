package Multithreading;
//Main thread
public class p2
{
    public static void main(String[] args) {
        p1 p = new p1(); // new state

        p.start(); // Runnable

        for (int i = 1;i<300;i++){
            System.out.println(Thread.currentThread().getName());
        }
    }
}
