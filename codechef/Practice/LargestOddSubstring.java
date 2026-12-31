import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();

        int i = num.length() - 1;

        while (i >= 0) {
            int digit = num.charAt(i) - '0';

            if (digit % 2 != 0) {
                break;
            }
            i--;
        }

        if (i == -1) {
            System.out.println(-1);
        } else {
            System.out.println(num.substring(0, i + 1));
        }
    }
}
