import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int x = sc.nextInt();
            String s = sc.next();

            int chef = 0;
            int carlsen = 0;

            for (int i = 0; i < 14; i++) {

                if (s.charAt(i) == 'C') {
                    carlsen += 2;
                }
                else if (s.charAt(i) == 'N') {
                    chef += 2;
                }
                else {
                    chef += 1;
                    carlsen += 1;
                }
            }

            if (carlsen > chef) {
                System.out.println(60 * x);
            }
            else if (carlsen == chef) {
                System.out.println(55 * x);
            }
            else {
                System.out.println(40 * x);
            }
        }
    }
}

