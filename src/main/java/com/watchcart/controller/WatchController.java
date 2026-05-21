package com.watchcart.controller;

import com.watchcart.dto.WatchRequest;
import com.watchcart.dto.WatchResponse;
import com.watchcart.service.WatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/watches")
public class WatchController {

    private final WatchService watchService;

    public WatchController(WatchService watchService) {
        this.watchService = watchService;
    }

    @GetMapping
    public List<WatchResponse> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Boolean featured) {
        if (Boolean.TRUE.equals(featured)) {
            return watchService.findFeatured();
        }
        if (search != null && !search.isBlank()) {
            return watchService.search(search.trim());
        }
        if (categoryId != null) {
            return watchService.findByCategory(categoryId);
        }
        return watchService.findAll();
    }

    @GetMapping("/{id}")
    public WatchResponse getById(@PathVariable Long id) {
        return watchService.findById(id);
    }

    @PostMapping
    public ResponseEntity<WatchResponse> create(@Valid @RequestBody WatchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(watchService.create(request));
    }

    @PutMapping("/{id}")
    public WatchResponse update(@PathVariable Long id, @Valid @RequestBody WatchRequest request) {
        return watchService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        watchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
