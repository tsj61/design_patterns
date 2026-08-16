package org.example.single_responsibility;

import java.util.Objects;

public class BadBook {
    private String name;
    private String author;
    private String text;

    public BadBook() {
    }

    public BadBook(String name, String author, String text) {
        this.name = name;
        this.author = author;
        this.text = text;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // methods that directly relate to the book properties
    public String replaceWordInText(String word, String replacementWord) {
        return text.replaceAll(word, replacementWord);
    }

    public boolean isWordInText(String word){
        return text.contains(word);
    }

    // Нарушение single responsibility
    public void printTextToConsole(){
        System.out.println(text);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BadBook badBook = (BadBook) o;
        return Objects.equals(name, badBook.name) &&
                Objects.equals(author, badBook.author) &&
                Objects.equals(text, badBook.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, author, text);
    }
}
