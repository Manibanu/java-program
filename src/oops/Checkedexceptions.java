package oops;

class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

public class Checkedexceptions {

    static void chor(int amt, boolean isCaught) throws MyException {

        if (amt < 0) {
            throw new ArithmeticException("Amount cannot be negative");
        }

        if (isCaught) {
            throw new MyException("The thief is caught");
        }

        System.out.println("The thief escaped");
    }

    public static void main(String[] args) {

        try {
            chor(250, true);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e.getMessage());
        }
        catch (MyException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}