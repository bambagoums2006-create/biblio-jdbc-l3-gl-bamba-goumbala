package sn.isi.biblio.model;
import sn.isi.biblio.model.*;

import java.time.LocalDate;


public class Loan {
    private int id;
    private Student student;
    private  Book book;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private  LocalDate returnDate;
    private  int penalty;

    public  Loan(){

    }

    public Loan(Student student, Book book, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, int penalty) {
        this.student = student;
        this.book = book;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.penalty = penalty;
    }

    public Loan(int id, Student student, Book book, LocalDate loandate, LocalDate duedate, LocalDate returndate, int penalty) {
        this.id = id;
        this.student = student;
        this.book = book;
        this.loanDate = loandate;
        this.dueDate = duedate;
        this.returnDate = returndate;
        this.penalty = penalty;
    }

    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Student getStudent() {
        return student;
    }

    public LocalDate getLoandate() {
        return loanDate;
    }

    public LocalDate getDuedate() {
        return dueDate;
    }

    public LocalDate getReturndate() {
        return returnDate;
    }

    public int getPenalty() {
        return penalty;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setLoandate(LocalDate loandate) {
        this.loanDate = loandate;
    }

    public void setDuedate(LocalDate duedate) {
        this.dueDate = duedate;
    }

    public void setReturndate(LocalDate returndate) {
        this.returnDate = returndate;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }
    @Override
    public String toString() {
        return "Loan [id=" + id + ", loanDate=" + loanDate
                + ", dueDate=" + dueDate + ", returnDate=" + returnDate
                + ", penalty=" + penalty + "]";    }
}

