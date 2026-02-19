package com.example.nsbmstudenthub.controller;


import com.example.nsbmstudenthub.model.Hub;
import com.example.nsbmstudenthub.service.HubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/students")
public class HubController {

    private final HubService hubService;
    public HubController(HubService hubService){
        this.hubService=hubService;
    }

    @PostMapping()
    public ResponseEntity<Hub> createStudent(@RequestBody Hub hub){
        Hub savedStudent=hubService.saveStudent(hub);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }



    @GetMapping("/{id}")
    public ResponseEntity<Hub> getStudentById(@PathVariable Long id){
        Hub hub=hubService.getStudentById(id);
        return ResponseEntity.ok().body(hub);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hub> updateStudent(@PathVariable Long id, @RequestBody Hub hub){
        Hub updated =hubService.updateStudent(id, hub);
        return ResponseEntity.ok().body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        hubService.deleteStudent(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    @GetMapping
    public ResponseEntity<Page<Hub>> getALlStudents(
            @RequestParam(defaultValue ="0") int page,
            @RequestParam(defaultValue ="5") int size,
            @RequestParam(defaultValue = "name")String sortBy){
        Page<Hub> students=hubService.getAllStudents(page,size,sortBy);
        return ResponseEntity.ok(students);
    }




}
