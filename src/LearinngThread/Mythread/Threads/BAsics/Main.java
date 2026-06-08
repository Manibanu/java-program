package LearinngThread.Mythread.Threads.BAsics;
//import LearinngThread.Mythread.Threads.BAsics;
public class Main {
    public static void main(String[] args) {
        System.out.println("The Creation of Thread");
        MyThreads t=new MyThreads();
        //System.out.println(t.getState());//new
        t.start();
        //Thread

        for (int i = 1; i <= 3; i++) {
            try {
                Thread.sleep(1000);
                t.join();
                System.out.println(i+"I am main");
            }
            catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

        }
        //System.out.println(t.getState());//runnable
    }
}
