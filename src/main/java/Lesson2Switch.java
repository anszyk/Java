public class Lesson2Switch {

    public static void main(String[] args) {

        System.out.println(first(10, 11));
        System.out.println(secondExercise(0));
        System.out.println(thirdExercise(-7));
        fourthExercise("Test", 4);
        System.out.println(fifthExercise(100));
    }

    public static boolean first(int a, int b) {
        return (a + b >= 10 && a + b <= 20);
    }


    public static String secondExercise(int c) {
        if (c >= 0) {
            return "Число положительное";
        } else return "Число отрицательное";
    }

    public static boolean thirdExercise(int d) {
            return (d < 0);
    }

    public static void fourthExercise(String e, int f) {
        for (int i = 1; i <= f; i++) {
            System.out.println(e);
        }
    }

    public static boolean fifthExercise(int years) {
         return (years % 4 == 0 && years % 100 != 0 || years % 400 == 0);
    }
}
