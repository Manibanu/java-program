import java.util.Scanner;

public class checkpassword {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        if (str.length() < 4 || Character.isDigit(str.charAt(0))) {
            System.out.println(0);
            return;
        }

        int upper = 0, lower = 0, digit = 0, invalid = 0;

        for (char ch : str.toCharArray()) {
            if (Character.isUpperCase(ch))
                upper++;
            else if (Character.isLowerCase(ch))
                lower++;
            else if (Character.isDigit(ch))
                digit++;
            else if (ch == ' ' || ch == '/')
                invalid++;
        }

        if (upper > 0 && lower > 0 && digit > 0 && invalid == 0)
            System.out.println(1);
        else
            System.out.println(0);
    }
}