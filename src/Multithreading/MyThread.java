package Multithreading;

public class MyThread extends Thread
{
    @Override
    public void run() {
        System.out.println("RUNNING");
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println(t1.getState()); //NEW

        System.out.println(t1.getState()); //RUNNABLE

        System.out.println(Thread.currentThread().getState()); // RUNNABLE

        Thread.sleep(100);

        t1.run();
    }
}
