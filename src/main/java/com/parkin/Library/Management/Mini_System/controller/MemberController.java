package com.parkin.Library.Management.Mini_System.controller;


import com.parkin.Library.Management.Mini_System.dto.AddMember;
import com.parkin.Library.Management.Mini_System.service.LibararyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {
    public final LibararyService libararyService;


    public MemberController(LibararyService libararyService) {
        this.libararyService = libararyService;
    }

    @PostMapping
    public ResponseEntity<?> addMamber(@Valid @RequestBody AddMember addMemberReq){
        return ResponseEntity.ok(libararyService.addMember(addMemberReq));
    }

    @GetMapping
    public ResponseEntity<List<?>> listOfAllMember(){
        return ResponseEntity.ok(libararyService.listMember());
    }
}
