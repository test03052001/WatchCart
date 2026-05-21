package com.watchcart.service;

import com.watchcart.dto.WatchRequest;
import com.watchcart.dto.WatchResponse;
import com.watchcart.entity.Category;
import com.watchcart.entity.Watch;
import com.watchcart.exception.ResourceNotFoundException;
import com.watchcart.mapper.EntityMapper;
import com.watchcart.repository.WatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WatchService {

    private final WatchRepository watchRepository;
    private final CategoryService categoryService;

    public WatchService(WatchRepository watchRepository, CategoryService categoryService) {
        this.watchRepository = watchRepository;
        this.categoryService = categoryService;
    }

    @Transactional(readOnly = true)
    public List<WatchResponse> findAll() {
        return watchRepository.findAll().stream()
                .map(EntityMapper::toWatchResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public WatchResponse findById(Long id) {
        return EntityMapper.toWatchResponse(getWatch(id));
    }

    @Transactional(readOnly = true)
    public List<WatchResponse> findFeatured() {
        return watchRepository.findByFeaturedTrue().stream()
                .map(EntityMapper::toWatchResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<WatchResponse> findByCategory(Long categoryId) {
        categoryService.findById(categoryId);
        return watchRepository.findByCategoryId(categoryId).stream()
                .map(EntityMapper::toWatchResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<WatchResponse> search(String keyword) {
        return watchRepository.search(keyword).stream()
                .map(EntityMapper::toWatchResponse)
                .toList();
    }

    @Transactional
    public WatchResponse create(WatchRequest request) {
        Watch watch = mapRequestToEntity(new Watch(), request);
        return EntityMapper.toWatchResponse(watchRepository.save(watch));
    }

    @Transactional
    public WatchResponse update(Long id, WatchRequest request) {
        Watch watch = getWatch(id);
        mapRequestToEntity(watch, request);
        return EntityMapper.toWatchResponse(watchRepository.save(watch));
    }

    @Transactional
    public void delete(Long id) {
        if (!watchRepository.existsById(id)) {
            throw new ResourceNotFoundException("Watch not found with id: " + id);
        }
        watchRepository.deleteById(id);
    }

    Watch getWatch(Long id) {
        return watchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Watch not found with id: " + id));
    }

    private Watch mapRequestToEntity(Watch watch, WatchRequest request) {
        watch.setName(request.getName());
        watch.setBrand(request.getBrand());
        watch.setPrice(request.getPrice());
        watch.setDescription(request.getDescription());
        watch.setImageUrl(request.getImageUrl());
        watch.setStock(request.getStock());
        watch.setFeatured(request.getFeatured() != null && request.getFeatured());
        if (request.getCategoryId() != null) {
            Category category = categoryService.getCategory(request.getCategoryId());
            watch.setCategory(category);
        } else {
            watch.setCategory(null);
        }
        return watch;
    }
}
