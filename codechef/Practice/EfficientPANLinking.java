import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            String n = sc.next();

            int rem = 0;

            for (int i = 0; i < n.length(); i++) {

                int digit = n.charAt(i) - '0';

                rem = (rem * 10 + digit) % 20;
            }

            System.out.println(rem);
        }
    }
}
