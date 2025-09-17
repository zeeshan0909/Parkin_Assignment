package com.parkin.Library.Management.Mini_System.service;


import com.parkin.Library.Management.Mini_System.dto.AddBook;
import com.parkin.Library.Management.Mini_System.dto.AddMember;
import com.parkin.Library.Management.Mini_System.entity.Book;
import com.parkin.Library.Management.Mini_System.entity.Member;

import java.util.List;

public interface LibararyService {

    Book addBook(AddBook addBookReq);
    Member addMember(AddMember addMemberReq);
    List<Book> listBooks();
    List<Member> listMember();
    void borrowBook(Long memberId, Long bookId);
    void returnBook(Long memberId, Long bookId);

}
