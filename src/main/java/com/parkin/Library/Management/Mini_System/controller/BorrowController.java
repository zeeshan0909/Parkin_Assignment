package com.parkin.Library.Management.Mini_System.controller;

import com.parkin.Library.Management.Mini_System.entity.Book;
import com.parkin.Library.Management.Mini_System.entity.Member;
import com.parkin.Library.Management.Mini_System.repository.BookRepo;
import com.parkin.Library.Management.Mini_System.repository.MemberRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/borrow")
public class BorrowController {


    private final MemberRepo memberRepository;

    private final BookRepo bookRepository;

    public BorrowController(MemberRepo memberRepository, BookRepo bookRepository) {
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
    }

    @PostMapping
    public ResponseEntity<?> borrowBook(@RequestParam Long memberId, @RequestParam Long bookId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isAvailable()) {
            return ResponseEntity.badRequest().body("Book is not available");
        }

        member.getBorrowedBooks().add(book);
        book.setAvailable(false);

        memberRepository.save(member);
        bookRepository.save(book);

        return ResponseEntity.ok(" Book borrowed successfully ");
    }

}
