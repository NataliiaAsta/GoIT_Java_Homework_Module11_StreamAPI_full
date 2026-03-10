package taskanameinfiltreformtostring;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {

    public static String formatNames(List<String> names) {

        return IntStream.range(0, names.size())
                .filter(i -> i % 2 == 1)
                .mapToObj(i -> i + ". " + names.get(i))
                .collect(Collectors.joining(", "));
    }

    public static void main(String[] args) {

        List<String> names = List.of(
                "Ivan",
                "Maria",
                "Peter",
                "Anna",
                "Oleg"
        );

        System.out.println(formatNames(names));

    }

    /*
     * Завдання 1
     * Метод приймає на вхід список імен. Необхідно повернути рядок вигляду
     * 1. Ivan, 3. Peter...
     * лише з тими іменами, що стоять під непарним індексом (1, 3 тощо)
     */
}
