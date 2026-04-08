package com.erp.service;

import com.erp.model.Notice;
import com.erp.repository.NoticeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeService {

    private final NoticeRepository repo;

    public NoticeService(NoticeRepository repo) {
        this.repo = repo;
    }

    public List<Notice> getAll() {
        return repo.findAll();
    }

    public Notice addNotice(Notice notice) {
        return repo.save(notice);
    }
}