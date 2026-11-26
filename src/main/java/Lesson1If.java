import java.util.Scanner;

public class Lesson1If {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
//        printThreeWords();
//        System.out.println("*************");
//        if (checkSumSign(270, 35)) {
//            System.out.println("Positive");
//        } else {
//        System.out.println("Negative");
//        }
//        System.out.println("*************");
//        System.out.println(printColor(220));
//        System.out.println("*************");
//        System.out.println(compareNumbers(15,155));

                char a1 = scanner.nextLine().charAt(0);
        System.out.println((char)( a1 + 1));
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static boolean checkSumSign(int a, int b) {
        return  (a + b) >= 0;
    }

    public static String printColor(int value) {
        if (value <= 0) {
            return "Красный";
        } else if (value > 0 && value <= 100) {
            return "Желтый";
        } else {
            return "Зеленый";
        }
    }

    public static String compareNumbers(int a, int b) {
        if (a >= b) {
            return "a >= b";
        } else return "a < b";
    }
}