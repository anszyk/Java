import java.util.Random;

public class Lesson3Array {

    public static Random random = new Random();

    public static void main(String[] args) {

        int[] firstArray = firstExCreate(7); //создали переменную, чтобы засунуть в нее массив и потом к переменной обращаться


//        System.out.println("До: ");
//        print(firstArray);
//        System.out.println("\nПосле: ");
//        print(firstExChange(firstArray));
        secondExCreate(100);
//        print(thirdExCreateAndChange());
//        fourthExDiagonal();
//        sixthExMinMax();
//        sixthExMinMax2();
//        System.out.println(seventhExBool(thirdExCreateAndChange()));
//        print(fifthExReturn(10, 3));
    }

    public static int[] firstExCreate(int length) {
        int[] array = new int[length];
        for (int i = 0; i < array.length; i ++) {
            array[i] = random.nextInt(2);
        }
        return array;
    }

    public static int[] firstExChange(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] += 1;
            } else if (array[i] == 1) {
                array[i] -= 1;
            }
        }
        return array;
    }

    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "\t");
        }
    }

    public static void secondExCreate(int length) {
        int[] arraySecond = new int[length];

        for (int i = 0; i < arraySecond.length; i++) {
            arraySecond[i] = i + 1;
        }
        System.out.println();

        for (int i = 0; i < arraySecond.length; i++) {
            System.out.print(arraySecond[i] + "\t");
        }
    }

    public static int[] thirdExCreateAndChange() {
        int[] thirdArray = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < thirdArray.length; i ++) {
            if (thirdArray[i] < 6) {
                thirdArray[i] *= 2;
            }
        }
        return thirdArray;
    }

    public static void fourthExDiagonal() {
        int[][] fourthArray = new int[10][10];
        for (int i = 0; i < fourthArray.length; i++) {
            for (int j = 0; j < fourthArray.length; j++) {
                fourthArray[i][i] = 1; //основная диагональ
                fourthArray[j][fourthArray.length - j - 1] = 1; //побочная диагональ
            }
        }

        for (int y = 0; y < fourthArray.length; y++) {
            for (int x = 0; x < fourthArray[y].length; x++) {
                System.out.print(fourthArray[y][x] + "\t");
            }
            System.out.println();
        }
    }

    //5. Написать метод, принимающий на вход два аргумента: len и initialValue, и возвращающий одномерный массив типа int длиной len, каждая ячейка которого равна initialValue;
    public static int[] fifthExReturn(int len, int initialValue) {
        int[] array5 = new int[len];
        for (int i = 0; i < array5.length; i++){
            array5[i] = initialValue;
        }
        return array5;
    }


    public static void sixthExMinMax() {
        int[] sixth = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < sixth.length; i++) { //цикл обеспечивает повторение процесса до окончания сортировки
            for (int j = 0; j < sixth.length - 1 - i; j ++) { //цикл меняет соседние элементы местами //"sixth.length - 1 - i" (-1 чтобы не вылететь за границу, -i пропускает отсортированные значения в конце списка)
                if (sixth[j] > sixth[j + 1]) { //сравнивает текущий элемент со следующим, если он больше
                    int tmp = sixth[j]; //то текущий кладет в буфер
                    sixth[j] = sixth[j + 1]; //берем правое(наше следующее значение) и кладем в текущую освободившуюся ячейку(слева)(потому что java читает справа налево)
                    sixth[j + 1] = tmp; //а значение из буфера кладем в освободившуюся следующую ячейку
                }
            }
        }
        System.out.println("Min = " + sixth[0] + ", " + "Max = " + sixth[sixth.length - 1]);
    }

    public static void sixthExMinMax2() {
        int[] sixth = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        int min = sixth[0];
        int max = sixth[0];
        for (int i = 1; i < sixth.length; i ++) {
            if (sixth[i] < min) {
                min = sixth[i];
            } else if (sixth[i] > max) {
                max = sixth[i];
            }
        } System.out.println(min + "\t" + max);
    }

    public static boolean seventhExBool(int[] array7) {
        int SUMCONST = 0;
        int sumLeft = 0;
        int sumRight;
        for (int i = 0; i < array7.length; i++) {
            SUMCONST += array7[i]; //сумма всех элементов массива
        }

        for (int i = 0; i < array7.length-1; i++) {
            sumLeft += array7[i];
            sumRight = SUMCONST - sumLeft;
            System.out.println(sumLeft + "\t" + sumRight);
            if (sumRight == sumLeft) {
                return true;
            }

        }
        return false;
    }
}
