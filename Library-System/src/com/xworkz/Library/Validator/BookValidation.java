package com.xworkz.Library.Validator;

import com.xworkz.Library.book.Book;

public class BookValidation {

    Book book;

    public boolean validateBook(Book book){
        boolean isBookValid=false;

        boolean isBookIdVaild=false;
        boolean isBookTitleValid=false;
        boolean isBookAuthorValid=false;
        boolean isPublisherValid=false;
        boolean isBookLangValid=false;
        boolean isBookPriceValid=false;

        if(book.getBookId()!=0){
            isBookIdVaild=true;
        }else {
            System.out.println("not valid");
        }

        if(book.getPrice()!=0){
            isBookPriceValid=true;
        }else {
            System.out.println("not valid");
        }

        if(book.getAuthor()!=null){
            isBookAuthorValid=true;
        }else {
            System.out.println("not valid");
        }

        if(book.getTitle()!=null){
            isBookTitleValid=true;
        }else {
            System.out.println("not valid");
        }
        if(book.getPublisher()!=null){
            isPublisherValid=true;
        }else {
            System.out.println("not valid");
        }

        if(book.getLanguage()!=null){
            isBookLangValid=true;
        }else {
            System.out.println("not valid");
        }

        if( isBookAuthorValid && isBookTitleValid && isPublisherValid && isBookPriceValid && isBookLangValid && isBookIdVaild ){

            isBookValid=true;

        }else {
            System.out.println("not valid");
        }



        return isBookValid;
    }


}
