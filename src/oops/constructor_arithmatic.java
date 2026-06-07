package oops;

class arithmatic {
    int a=10;
    int b=15;
    public void add(int a,int b){
        this.a=a;
        this.b=b;
        System.out.print(this.a+this.b);
    }
    public void sub(int a,int b){
        this.a=a;
        this.b=b;
        System.out.print(this.a-this.b);
    }
}
public class constructor_arithmatic {
    public static void main(String args[]){
        arithmatic ar=new arithmatic();
        ar.add(5,10);
    }
}
