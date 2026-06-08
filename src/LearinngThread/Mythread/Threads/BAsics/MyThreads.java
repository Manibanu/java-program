package LearinngThread.Mythread.Threads.BAsics;

public class MyThreads extends Thread {
    @Override
    public void run() {
        //System.out.println("Thread is running...");
        for (int i = 1; i <=3; i++) {
            try{
                Thread.sleep(1000);
                System.out.println(i+" i am ");
            }
            catch (InterruptedException e){
                System.out.println(e.getMessage());
            }

        }
    }

}
