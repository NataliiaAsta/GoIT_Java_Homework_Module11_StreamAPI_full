package taskcstringsplitsortjointostring;

import java.util.Arrays;
import java.util.stream.Collectors;

public class MainTh {

    public static String process(String[] arr) {

        return Arrays.stream(arr)
                .flatMap(s -> Arrays.stream(s.split(",")))
                .map(String::trim)
                .map(Integer::parseInt)
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
    }

    public static void main(String[] args) {
        String[] arrMain = {"1, 2, 0", "4, 5"};
        System.out.println(process(arrMain));
    }

    /*
    * Завдання 3
    * Є масив:
    * ["1, 2, 0", "4, 5"]
    * Необхідно отримати з масиву всі числа, і вивести їх у відсортованому вигляді через кому ", "
    * наприклад:
    * "0, 1, 2, 4, 5"
    */

}
