import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String x = sc.next();
            String y = sc.next();

            boolean match = true;

            for (int i = 0; i < x.length(); i++) {
                if (x.charAt(i) != '?' && y.charAt(i) != '?' &&
                    x.charAt(i) != y.charAt(i)) {
                    match = false;
                    break;
                }
            }

            if (match)
                System.out.println("Yes");
            else
                System.out.println("No");
        }
    }
}
