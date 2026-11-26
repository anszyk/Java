public class BooksChapter5 {

    public static void main(String[] args) {

        double[] one = new double[12];
        double[] two = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        int[] three = new int[5];

        for (int i = 0; i < three.length; i++) {
            three[i] = i + 1;
        }

        for (int i = 0; i < three.length; i++) {
            System.out.print(three[i] + " ");;
        }

        String nums[] = {"В траве", "сидел", "кузнечик", "The grasshopper", "was sitting", "in a grass"};
        int a, b;
        String t;
        int size;
        size = 6; // количество сортируемых элементов
        // Отобразить исходный массив
        System.out.print("Иcxoдный массив:");
        for (int i = 0; i < size; i++)
            System.out.print(" " + nums[i]);
        System.out.println();
        // Реализовать алгоритм пузырьковой сортировки
        for (a = 1; a < size; a++)
            for (b = size - 1; b >= a; b--) {
                if (nums[b - 1].compareTo(nums[b]) > 0) { // если требуемый порядок
                    t = nums[b - 1]; // следования не соблюдается,
                    nums[b - 1] = nums[b]; // поменять элементы местам
                    nums[b] = t;
                }
            }
        System.out.print("Oтcopтиpoвaнный массив:");
        for (int i = 0; i < size; i++)
            System.out.print(" " + nums[i]);
        System.out.println();

        double[] four = new double[10];

        double SUMCOUNT = 0;
        double avg;

        for (int i = 0; i < four.length; i++) {
            four[i] = (Math.random() * 10);
            SUMCOUNT += four[i];
        }

        for (int i = 0; i < four.length; i++) {
            System.out.println("[" + i + "]" + four[i]);
        }
        avg = SUMCOUNT / four.length;
        System.out.print("Сумма чисел равна = " + SUMCOUNT + " Average is " + avg);
    }
}
