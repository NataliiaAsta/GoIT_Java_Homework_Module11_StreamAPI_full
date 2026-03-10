package taskbstringcapssorttolist;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainT {

    public static List<String> process(List<String> names) {

        return names.stream()
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> names = List.of(
                "Ivan",
                "Maria",
                "Peter",
                "Anna",
                "Oleg"
        );
        System.out.println(process(names));
    }

    /*
    * Завдання 2
    * Метод приймає на вхід список рядків (можна взяти список із Завдання 1).
    * Повертає список цих рядків у верхньому регістрі, і відсортованих
    * за спаданням (від Z до A).
    */
}
