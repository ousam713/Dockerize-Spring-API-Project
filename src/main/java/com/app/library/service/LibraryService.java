package com.app.library.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.library.model.Book;
import com.app.library.model.BorrowingRecord;
import com.app.library.model.Member;

@Service
public class LibraryService {
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();
    List<BorrowingRecord> borrowingRecords = new ArrayList<>();

    // ============== Book Methods ==============
    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void updateBook(Book updatedBook){
        for (int i=0;i<books.size();i++){
            Book book = books.get(i);
            if(book.getId().equals(updatedBook.getId())){
                books.set(i, updatedBook);
                break;
            }
        }
    }

    public void deleteBook(Long id){
        books.removeIf(book->book.getId().equals(id));
    }






    // ============== Member Methods ==============
    
    public List<Member> getAllMembers(){
        return members;
    }

    public Optional<Member> getMemberById(Long id){
        return members.stream()
                .filter(member->member.getId().equals(id))
                .findFirst();
    }

    public void addMember(Member member){
        members.add(member);
    }

    public void updateMember(Member updatedMember){
        for (int i=0;i<members.size();i++){
            Member member = members.get(i);
            if(member.getId().equals(updatedMember.getId())){
                members.set(i, updatedMember);
                break;
            }
        }
    }

    public void deleteMember(Long id){
        members.removeIf(member->member.getId().equals(id));
    }






    // ============== BorrowingRecord Methods ==============

    public List<BorrowingRecord> getBorrowingRecordAll(){
        return borrowingRecords;
    }

    public void borrowBook(BorrowingRecord record){
        record.setBorrowingDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        borrowingRecords.add(record);

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() - 1);
    }

    public void returnBook(Long recordId, LocalDate returnDate){
        for (BorrowingRecord record : borrowingRecords){
            if (record.getId().equals(recordId)){
                record.setReturnDate(returnDate);
                
                
                Book book = record.getBook();
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                break;
            }
        }

        
    }
}
