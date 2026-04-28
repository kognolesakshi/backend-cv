package com.example.ProjectBackend.Controller;

import com.example.ProjectBackend.Entity.Feedback;
import com.example.ProjectBackend.Service.FeedbackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/feedback")
public class FeedbackController {
    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody Feedback feedback){
        return service.create(feedback);
    }
    @GetMapping
    public ResponseEntity<List<Feedback>> all(){
        return   service.findAll();
    }
}
