package com.example.school_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.school_management_system.entity.Assignment;
import com.example.school_management_system.service.AssignmentService;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;


    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public ResponseEntity<Assignment> create(
            @RequestBody Assignment assignment){

        return new ResponseEntity<>(
                assignmentService.save(assignment),
                HttpStatus.CREATED);
    }


    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping
    public ResponseEntity<List<Assignment>> getAll(){

        return ResponseEntity.ok(
                assignmentService.getAll());
    }

}
