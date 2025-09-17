package com.parkin.Library.Management.Mini_System.controller;

import com.parkin.Library.Management.Mini_System.dto.AddBook;
import com.parkin.Library.Management.Mini_System.service.LibararyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final LibararyService libararyService;

    public BookController(LibararyService libararyService) {
        this.libararyService = libararyService;
    }

    @PostMapping
    public ResponseEntity<?> addBook(@Valid @RequestBody AddBook addBookReq){
        return ResponseEntity.ok(libararyService.addBook(addBookReq));
    }

    @GetMapping
    public ResponseEntity<List<?>> listOfAllBook(){
        return ResponseEntity.ok(libararyService.listBooks());
    }


}
