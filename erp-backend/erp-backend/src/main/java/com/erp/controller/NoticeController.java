package com.erp.controller;

import com.erp.model.Notice;
import com.erp.repository.NoticeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/notices")
public class NoticeController {

    private final NoticeRepository repo;

    public NoticeController(NoticeRepository repo) {
        this.repo = repo;
    }

    // ✅ GET all notices
    @GetMapping
    public List<Notice> getAll() {
        return repo.findAll();
    }

    // ✅ POST (add notice)
    @PostMapping
    public Notice add(@RequestBody Notice notice) {
        return repo.save(notice);
    }

    // ✅ UPDATE notice
    @PutMapping("/{id}")
    public Notice update(@PathVariable Long id, @RequestBody Notice n) {
        return repo.findById(id).map(existing -> {
            existing.setTitle(n.getTitle());
            existing.setContent(n.getContent());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Notice not found with id: " + id));
    }

    // ✅ DELETE notice (FIXED VERSION)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Notice not found with id: " + id);
        }

        repo.deleteById(id);
        return "Notice deleted successfully";
    }
}