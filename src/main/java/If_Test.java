import java.util.Scanner;

public class If_Test {

    public static void main(String[] args) {
        System.out.println("Введите операцию");
        System.out.println("1. Сложение");
        System.out.println("2. Вычитание");
        System.out.println("3. Умножение");
        System.out.println("4. Деление");
        Scanner sc = new Scanner(System.in);
        int operation = sc.nextInt();
        System.out.println("Введите первое число");
        int a = sc.nextInt();
        System.out.println("Введите второе число");
        int b = sc.nextInt();
        int result;
        if (operation == 1) {
            result = a + b;
        } else if (operation == 2) {
            result = a - b;
        } else if (operation == 3) {
            result = a * b;
        } else {
            if (b == 0) {
                System.out.println("На ноль не делим");
            }
            result = a / b;
        }
        System.out.println("Результат = " + result);
    }
}