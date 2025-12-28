import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        int N = 10; // Четное число

        // Создаем список через Collection Framework
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            list.add(i);
        }

        System.out.println("Лист до обмена: " + list);

        // Используем Collections.swap() для попарного обмена
        try {


            for (int i = 0; i < N; i += 2) {
                Collections.swap(list, i, i + 1);
            }

            System.out.println("После обмена: " + list);
        } catch (Exception e) {
            throw new IllegalArgumentException("N должно быть чётным числом");
        }

    }
}
