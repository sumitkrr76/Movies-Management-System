package com.example.springbootmongodbapp.controller;

import com.example.springbootmongodbapp.model.SampleModel;
import com.example.springbootmongodbapp.repository.SampleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/samples")
public class SampleController {

    @Autowired
    private SampleRepository sampleRepository;

    @GetMapping
    public List<SampleModel> getAllSamples() {
        return sampleRepository.findAll();
    }

    @PostMapping
    public SampleModel createSample(@RequestBody SampleModel sampleModel) {
        return sampleRepository.save(sampleModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SampleModel> getSampleById(@PathVariable String id) {
        return sampleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SampleModel> updateSample(@PathVariable String id, @RequestBody SampleModel sampleModel) {
        return sampleRepository.findById(id)
                .map(existingSample -> {
                    existingSample.setField1(sampleModel.getField1());
                    existingSample.setField2(sampleModel.getField2());
                    // Update other fields as necessary
                    SampleModel updatedSample = sampleRepository.save(existingSample);
                    return ResponseEntity.ok(updatedSample);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSample(@PathVariable String id) {
        return sampleRepository.findById(id)
                .map(existingSample -> {
                    sampleRepository.delete(existingSample);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}