package taskezipstreams;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class MainZip {

    public static <T> Stream<T> zip(Stream<T> first, Stream<T> second) {

        Iterator<T> it1 = first.iterator();
        Iterator<T> it2 = second.iterator();

        List<T> result = new ArrayList<>();

        while (it1.hasNext() && it2.hasNext()) {

            result.add(it1.next());
            result.add(it2.next());

        }

        return result.stream();
    }

    public static void main(String[] args) {
        Stream<String> first =
                Stream.of("A", "B", "C", "D");

        Stream<String> second =
                Stream.of("1", "2", "3");

        Stream<String> result = zip(first, second);

        result.forEach(System.out::println);
    }

    /*
     * Завдання 5
     * Напишіть метод public static <T> Stream<T> zip(Stream<T> first, Stream<T> second)
     * який "перемішує" елементи зі стрімів first та second, зупиняючись тоді, коли у одного
     * зі стрімів закінчаться елементи.
     */

}
