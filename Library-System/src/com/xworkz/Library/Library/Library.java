package com.xworkz.Library.Library;

import com.xworkz.Library.Validator.BookValidation;
import com.xworkz.Library.book.Book;

public class Library {

    Book book;

    public boolean addBook(Book book){

        boolean isBookAdded=false;

        BookValidation bookValidation=new BookValidation();

boolean isPatientValid=bookValidation.validateBook(book);

if(isPatientValid){
    this.book=book;
    isBookAdded=true;
}else {
    System.out.println("not valid");
}


        return isBookAdded;
    }


    public void printBookInfo(){

        System.out.println("book id:"+book.getBookId());
        System.out.println("book name:"+book.getTitle());
        System.out.println("book language:"+book.getLanguage());
        System.out.println("book author:"+book.getAuthor());
        System.out.println("book publisher:"+book.getPublisher());
        System.out.println("book price:"+book.getPrice());




    }

}
