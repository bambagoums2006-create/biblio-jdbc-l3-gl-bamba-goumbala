package sn.isi.biblio.model;
import  sn.isi.biblio.model.*;

public class Book {
    private  int id;
    private  String isbn;
    private  String title;
    private  int publicationYear;
    private  String publisher;
    private  int pageCount;
    private  int totalCopies;
    private  int availableCopies;
    private  Category category;
    private Author author;

    public Book() {}

    public Book( String isbn, String title, int publicationYear, String publisher, int pageCount, int totalCopies, int availableCopies, Category category, Author author) {
        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
        this.pageCount = pageCount;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.category = category;
        this.author = author;
    }

    public Book(int id, String isbn, String title, int publicationYear, String publisher, int pageCount, int totalCopies, int availableCopies, Category category, Author author) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
        this.pageCount = pageCount;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.category = category;
        this.author = author;
    }

    public  int getId(){
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPageCount() {
        return pageCount;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public String getIsbn() {
        return isbn;
    }
    public  Category getCategory(){
        return category;
    }
    public  Author getAuthor(){
        return author;
    }
    public void setId(int id){
        this.id=id;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
    public void  setCategory(Category category){
        this.category = category;
    }
    public  void setAuthor(Author author){
        this.author=author;
    }
    @Override
    public String toString() {
        return "Book [id:"+ id +" ,isbn:"+isbn+" ,title"+title+ " ,publication year:" +publicationYear +" ,publisher:" +publisher +" ,page count:"+pageCount +" ,total copies:" +totalCopies+ " ,available copies:" +availableCopies +" ,categorie:"+category+" ,author:"+author+"]" ;
    }
}

