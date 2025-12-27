package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    @Override
    public RoomCategory addRoomCategory(RoomCategory rm) {
        return repo.save(rm);
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return repo.findAll();
    }

    @Override
    public RoomCategory getCategoryById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory updateCategory(long id, RoomCategory rm) {
        rm.setCategoryId(id);
        return repo.save(rm);
    }

    @Override
    public void deleteCategory(long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<RoomCategory> withpagination(int pageno, int pagesize) {
        return repo.findAll(PageRequest.of(pageno, pagesize));
    }
}
