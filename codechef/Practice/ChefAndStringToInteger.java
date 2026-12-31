import java.util.Scanner;

class Main {

    static int myAtoi(String s) {
        int i = 0;
        int sign = 1;
        long num = 0;

        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        if (i < s.length() && s.charAt(i) == '-') {
            sign = -1;
            i++;
        } 
        else if (i < s.length() && s.charAt(i) == '+') {
            i++;
        }

        while (i < s.length() &&
               s.charAt(i) >= '0' && s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';
            num = num * 10 + digit;

            if (sign == 1 && num > 2147483647L)
                return 2147483647;

            if (sign == -1 && num > 2147483648L)
                return -2147483648;

            i++;
        }

        return (int)(num * sign);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());

        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println(myAtoi(s));
        }
    }
}
