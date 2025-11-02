package homework1;

import java.util.Comparator;
import java.util.List;

public class OneStream {
    public static void main(String[] args) {
        List<Student> students = getStudents();

        students.stream()
                // Вывести в консоль каждого студента
                .peek(System.out::println)
                // Получить для каждого студента список книг
                .flatMap(student -> student.getBooks().stream())
                // Отсортировать книги по количеству страниц
                .sorted(Comparator.comparing(Book::getPages))
                // Оставить только уникальные книги
                .distinct()
                // Отфильтровать книги, оставить выпущенные после 2000 года
                .filter(book -> book.getYear() > 2000)
                // Ограничить стрим на 3 элементах
                .limit(3)
                // Получить из книг годы выпуска
                .map(Book::getYear)
                // Вернуть Optional от книги (метод короткого замыкания)
                .findAny()
                // Обработать Optional и вывести результат
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книга не найдена")
                );
    }

    private static List<Student> getStudents() {
        List<Book> books1 = List.of(
                new Book("Head First Java", 2023, 720),
                new Book("Java для чайников", 2019, 624),
                new Book("Think Java: How to Think Like a Computer Scientist", 2020, 323),
                new Book("Java A Beginner's Guide", 2023, 752),
                new Book("Java. The Complete Reference", 2022, 1344)
        );

        List<Book> books2 = List.of(
                new Book("Java. Библиотека профессионала. Том 1", 2020, 864),
                new Book("Java 8 in Action: Lambdas, Streams, and Functional-Style Programming", 2014 , 424),
                new Book("Core Java for the Impatient", 2024, 512),
                new Book("Java. Справочник разработчика", 2019, 592),
                new Book("The Java Module System", 2021, 464)
        );

        List<Book> books3 = List.of(
                new Book("Classic Computer Science Problems in Java", 2022, 288),
                new Book("Head First Learn to Code", 2020 , 640),
                new Book("Чистый код: создание, анализ и рефакторинг", 2025, 464),
                new Book("Код. Тайный язык информатики", 2021, 448),
                new Book("Грокаем алгоритмы", 2025, 352)
        );

        return List.of(
                new Student("Александр", books1),
                new Student("Петр", books2),
                new Student("Иван", books3)
        );
    }
}
