import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		 Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        while (t > 0) {

            String s = sc.nextLine();

            String[] words = s.split(" ");

            for (int i = 0; i < words.length; i++) {

                if (words[i].equals(words[i].toUpperCase())) {
                    System.out.print(words[i] + " ");
                }
                else {
                    String word = words[i].toLowerCase();

                    word = Character.toUpperCase(word.charAt(0))
                            + word.substring(1);

                    System.out.print(word + " ");
                }
            }

            System.out.println();
            t--;
        }

	}
}
