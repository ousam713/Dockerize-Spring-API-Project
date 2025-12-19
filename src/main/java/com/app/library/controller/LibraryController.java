package com.app.library.controller;

import com.app.library.model.Book;
import com.app.library.model.Member;
import com.app.library.model.BorrowingRecord;
import com.app.library.service.LibraryService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class LibraryController {

    // Create a logger instance
    private static final Logger logger = LoggerFactory.getLogger(LibraryController.class);

    @Autowired
    private LibraryService libraryService;

    // ==================== Book Endpoints ====================

    // Get all books
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = libraryService.getAllBooks();
        logger.info("The list of books returned"+books);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        Optional<Book> book = libraryService.getBookById(id);
        logger.info("The book returned with id "+book);
        return book.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/add")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        List<Book> books = libraryService.getAllBooks();
        books.add(book);
        logger.info("The book "+ book + " added successfully");
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable("id") Long id,@RequestBody Book updatedBook){
        if(!libraryService.getBookById(id).isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.updateBook(updatedBook);
        logger.info("The book "+ updatedBook + " updated successfully");
        return new ResponseEntity<>(updatedBook, HttpStatus.OK);
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        if(!libraryService.getBookById(id).isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.deleteBook(id);
        logger.info("The book with id "+ id + " deleted successfully");
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }








    // ==================== Member Endpoints ====================

    @GetMapping("/members")
    public ResponseEntity<List<Member>> getAllMembers(){
        List<Member> members = libraryService.getAllMembers();
        logger.info("returned all members");
        return new ResponseEntity<>(members, HttpStatus.OK);
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id){
        Optional<Member> member = libraryService.getMemberById(id);
        logger.info("The member returned with id "+id);
        return member.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));                       
    }

    @PostMapping("/members")
    public ResponseEntity<Member> addMember(@RequestBody Member member){
        libraryService.addMember(member);
        logger.info("The member "+ member + " added successfully");
        return new ResponseEntity<>(member, HttpStatus.CREATED);
    }

    @PutMapping("/members/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable("id") Long id, @RequestBody Member updatedMember){
        if(!libraryService.getMemberById(id).isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.updateMember(updatedMember);
        logger.info("The member with id"+ id + " is updated");
        return new ResponseEntity<>(updatedMember, HttpStatus.OK);
    }

    @DeleteMapping("/members/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id){
        if(!libraryService.getMemberById(id).isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        libraryService.deleteMember(id);
        logger.info("The member with id "+ id +" removed successfully");
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }



    // ===================== BorrowingRecord Endpoints ====================

    @GetMapping("/borrowing-records")
    public ResponseEntity<List<BorrowingRecord>> getAllBorrowingRecords(){
        List<BorrowingRecord> records = libraryService.getBorrowingRecordAll();
        logger.info("The records has been retrieved "+records);
        return new ResponseEntity<>(records, HttpStatus.OK);
    }


    @PostMapping("/borrow/{id}")
    public ResponseEntity<BorrowingRecord> borrowBook(@PathVariable("id") Long id, @RequestBody BorrowingRecord record){
        record.setBorrowingDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        libraryService.borrowBook(record);
        logger.info("The book with id "+ id + " borrowed successfully");
        return new ResponseEntity<>(record, HttpStatus.CREATED);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<BorrowingRecord> returnBook(@PathVariable("id") Long id){
        libraryService.returnBook(id, LocalDate.now());
        logger.info("The book with borrowing record id "+ id + " returned successfully");
        return new ResponseEntity<>(HttpStatus.OK);
    }
}