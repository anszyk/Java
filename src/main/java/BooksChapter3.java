import java.util.Scanner;

public class BooksChapter3 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        firstExercise();
        fourExercise();
        nineExercise();
        tenExercise();
    }

    //1//
    public static void firstExercise() {
        char ch, point = '.';
        int count = 0;

        do {
            System.out.print("Введите предполагаемый символ: ");
            ch = scanner.nextLine().charAt(0);
            if (ch == ' ') count++;
            if (ch == point);
            else System.out.println("Попробуйте еще");
            System.out.println();
        } while (ch != point);
        System.out.println("Пробелов: " + count);
    }

    //4//
    public static void fourExercise() {
        for (int i = 1000; i >= 0; i -= 2){
            System.out.println("Число i = " + i);
        }
    }

    //9//
    public static void nineExercise() {
        for (int i = 1; i <= 64; i += i) {
            System.out.println(i);
        }
    }

    //10//
    public static void tenExercise() {
        char ch, point = '.';
        int changes = 0;

        do {
            System.out.print("Введите буквы: ");
            ch = scanner.nextLine().charAt(0);
            if (ch == point) {
                break;
            }
            if (ch >= 'A' && ch <= 'Z') {
                System.out.println("Буква преобразована: " + (char) (ch + 32));
                changes++;
            } else if (ch >= 'a' && ch <= 'z') {
                System.out.println("Буква преобразована: " + (char) (ch - 32));
                changes++;
            }
            System.out.println();
        } while (ch != point);
        System.out.println("Всего изменено " + changes);
    }
}