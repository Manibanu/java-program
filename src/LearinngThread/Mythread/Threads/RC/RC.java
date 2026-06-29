package LearinngThread.Mythread.Threads.RC;
//this concept is called sychronized
//type: block-specified object
//      Method-current object
//       ststic-class object

class MyRace
{
    int count;
    synchronized void increment()
    {
        count++;
    }
    int getCount()
    {
        return count;
    }
}
public class RC {
    public static void main(String[] args) throws InterruptedException {
        MyRace r=new MyRace();
        Thread t1=new Thread(()->
        {
            for (int i = 1; i <=1000 ; i++) {
                r.increment();

            }
        });
        Thread t2=new Thread(()->
        {
            for (int i = 1; i <=1000 ; i++) {
                r.increment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final Count = " + r.getCount());
    }
}
