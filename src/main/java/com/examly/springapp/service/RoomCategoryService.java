package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory addRoomCategory(RoomCategory rm);

    List<RoomCategory> getAllCategories();

    RoomCategory getCategoryById(long id);

    RoomCategory updateCategory(long id, RoomCategory rm);

    void deleteCategory(long id);

    Page<RoomCategory> withpagination(int pageno, int pagesize);
}
