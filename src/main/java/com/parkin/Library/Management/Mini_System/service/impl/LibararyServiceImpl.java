package com.parkin.Library.Management.Mini_System.service.impl;

import com.parkin.Library.Management.Mini_System.dto.AddBook;
import com.parkin.Library.Management.Mini_System.dto.AddMember;
import com.parkin.Library.Management.Mini_System.entity.Book;
import com.parkin.Library.Management.Mini_System.entity.Member;
import com.parkin.Library.Management.Mini_System.exception.NotFoundException;
import com.parkin.Library.Management.Mini_System.repository.BookRepo;
import com.parkin.Library.Management.Mini_System.repository.MemberRepo;
import com.parkin.Library.Management.Mini_System.service.LibararyService;
import jakarta.transaction.Transactional;
import com.parkin.Library.Management.Mini_System.exception.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibararyServiceImpl implements LibararyService {

    private final BookRepo bookRepo;
    private final MemberRepo memberRepo;
    private static final int borrowBookLimit = 3;

    public LibararyServiceImpl(BookRepo bookRepo, MemberRepo memberRepo) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
    }


    @Override
    public Book addBook(AddBook addBookReq) {
        Book book = new Book();
        book.setTitle(addBookReq.getTitle());
        book.setAuthor(addBookReq.getAuthor());
        book.setAvailable(true);
        return bookRepo.save(book);
    }

    @Override
    public Member addMember(AddMember addMemberReq) {
        Member member = new Member();
        member.setName(addMemberReq.getName());
        return memberRepo.save(member);
    }

    @Override
    public List<Book> listBooks() {
        return bookRepo.findAll();
    }

    @Override
    public List<Member> listMember() {
        return memberRepo.findAll();
    }

    @Override
    @Transactional
    public void borrowBook(Long memberId, Long bookId) {
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new NotFoundException("Member with id " + memberId + " is not found"));
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book with id " + bookId + " is not found"));

        if(!book.isAvailable()){
            throw new BadRequestException("book is already issued");
        }
        if (member.getBorrowedBooks().size() >= borrowBookLimit){
            throw new BadRequestException("you reached the max limit of issued book ");
        }

        book.setAvailable(false);
        member.getBorrowedBooks().add(book);
        bookRepo.save(book);
        memberRepo.save(member);
    }

    @Override
    public void returnBook(Long memberId, Long bookId) {
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new NotFoundException("Member with " + memberId + " this is not found"));
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book with id " + bookId + " is not found"));

        boolean removed = member.getBorrowedBooks().removeIf(b -> b.getId() == bookId);
        if(!removed){
            throw new BadRequestException("this member did not borrow this book");
        }

        book.setAvailable(true);
        bookRepo.save(book);
        memberRepo.save(member);
    }
}
