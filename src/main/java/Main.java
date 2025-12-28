/*
Задача #2. Замена ArrayList на массив
Перед вами код метода: реализации сортировки «пузырьком».

Перепишите код, чтобы вместо списка ArrayList<Integer> intList использовался массив int[] intArray.

public static void bubbleSort(ArrayList<Integer> intList) {
for (int i = 0; i < intList.size() - 1; i++) {
            for (int j = 0; j < intList.size() - i - 1; j++) {
                if (intList.get(j) > intList.get(j + 1)) {
                    int temp = intList.get(j);
                    intList.set(j, intList.get(j + 1));
                    intList.set(j + 1, temp);
                }
            }
        }
}

public static void bubbleSort(int[] intArray) {
	// Реализовать сортировку для массива
}
 */

public class Main {

    public static void main(String[] args) {
        int[] numbers = {58, 6, 1, 67, 12, 7};

        System.out.println("До сортировки: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println(" ");

        bubbleSort(numbers);

        System.out.println("\nПосле сортировки: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }

    public static void bubbleSort(int[] intArray) {
        for (int i = 0; i < intArray.length - 1; i++) {
            for (int j = 0; j < intArray.length - i - 1; j++) {
                if (intArray[j] > intArray[j + 1]) {
                    int temp = intArray[j];
                    intArray[j] = intArray[j + 1];
                    intArray[j + 1] = temp;
                }
            }
        }
    }
}