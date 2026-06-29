package AdvanceJava.LearnThreads.RaceCondition;


class Book{
    int seat =1;
    public synchronized void booking(String name){
        if(seat>=1){
            System.out.println("The seat is booked for "+name);
            seat--;

        }else{
            System.out.println("No Seats Available");
        }
    }
}

public class BookMyShow {
    public static void main(String[] args) throws InterruptedException {
        Book b=new Book();
        System.out.println("My Booking Website");
        System.out.println("You can book");
        Thread t1=new Thread(()->{
            b.booking("Bhanu");
        });
        //System.out.println("No seat Available");
        Thread t2=new Thread(()->{
            b.booking("Venne");
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Done");
    }
}
