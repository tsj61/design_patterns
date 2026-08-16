package org.example.single_responsibility;

// класс, который освобождает книгу от обязанностей по печати, но и можем использовать наш  класс BookPrinter  для отправки текста на другие носители.
public class BookPrinter {

    void printTextToConsole(String text) {
        System.out.println(text);
    }

    void printTextToAnotherMedium(String text) {
        System.out.println(text);
    }
}
