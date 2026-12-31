
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            String s = sc.next();

            char[] a = s.toCharArray();

            int carry = 1;

            for (int i = a.length - 1; i >= 0; i--) {

                int digit = a[i] - '0';

                int sum = digit + carry;

                a[i] = (char)('0' + (sum % 10));

                carry = sum / 10;

                if (carry == 0) {
                    break;
                }
            }

            if (carry == 1) {
                System.out.print("1");
            }

            System.out.println(new String(a));
        }
    }
}
