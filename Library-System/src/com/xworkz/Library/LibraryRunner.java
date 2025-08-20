package com.xworkz.Library;

import com.xworkz.Library.Library.Library;
import com.xworkz.Library.book.Book;

public class LibraryRunner {

    public static void main(String[] args) {
        Book book=new Book();


        book.setBookId(123);
         book.setAuthor("basu");
         book.setLanguage("kannada");
         book.setPrice(239.00);
         book.setTitle("Avala nenapu");
         book.setPublisher("modhak");

        Library library=new Library();

        boolean result=library.addBook(book);

        if(result){
            library.printBookInfo();
        }
    }


}
