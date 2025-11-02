package homework1;

import java.util.List;

class Book {
    private final String title;
    private final int year;
    private final int pages;

    public Book(String title, int year, int pages) {
        this.title = title;
        this.year = year;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }
    public int getYear() {
        return year;
    }
    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "Book {" + "title=" + title + ", year=" + year + ", pages=" + pages + '}';
    }
}

public class Student {
    private final String name;
    private final List<Book> books;

    Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() {
        return name;
    }
    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString(){
        return "Имя студента: " + name + ". Список книг:" + books;
    }
}
