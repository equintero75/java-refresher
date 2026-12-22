package refresher;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Locale;

public class Warmups {
    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    static String fizzBuzz(int i) {
        if (i % 3 == 0 & i % 5 == 0) {
            return "FizzBuzz";
        }
        if (i % 3 == 0) {
            return "Fizz";
        }
        if (i % 5 == 0) {
            return "Buzz";
        } else {
            return String.valueOf(i);
        }
    }

    static String reverse(String text) {
        String ans = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            ans = ans + text.charAt(i);
        }
        return ans;
    }

    static int countVowels(String text) {
        int vowels = 0;
        text = text.toLowerCase(Locale.ROOT);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            }
        }
        return vowels;
    }

    public static void main(String[] args) {
//        for (int i = 1; i <= 5; i++){
//            System.out.println(i + " even? " + isEven(i));
//        }
//        System.out.println(fizzBuzz(3));
//        System.out.println(fizzBuzz(5));
//        System.out.println(fizzBuzz(15));
//        System.out.println(fizzBuzz(17));
//        System.out.println(reverse("pana"));
//        System.out.println(countVowels("paranguaricutirimicuaro"));
        System.out.println(new Order("Ana", "latte", Size.LARGE));
    }
}
