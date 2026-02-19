package com.example.nsbmstudenthub.service;


import com.example.nsbmstudenthub.model.Hub;
import com.example.nsbmstudenthub.repo.HubRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service

public class HubService {
    private final HubRepository hubRepository;
    public HubService(HubRepository hubRepository) {
        this.hubRepository=hubRepository;

    }
    public Hub saveStudent(Hub hub){
        return hubRepository.save(hub);
    }

    public Hub getStudentById(Long id){
        return hubRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Student Not Found"));
    }

    public Hub updateStudent(Long id, Hub updateStudent) {
        Hub existing = getStudentById(id);

        existing.setName(updateStudent.getName());
        existing.setEmail(updateStudent.getEmail());
        existing.setBatch(updateStudent.getBatch());
        existing.setGpa(updateStudent.getGpa());

        return hubRepository.save(existing);
    }
    public void deleteStudent(Long id) {
        Hub existing = getStudentById(id);
        hubRepository.delete(existing);
    }

    public Page<Hub> getAllStudents(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return hubRepository.findAll(pageable);

    }





}
