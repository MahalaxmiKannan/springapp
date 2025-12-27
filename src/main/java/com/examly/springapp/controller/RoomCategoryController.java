package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    @Autowired
    private RoomCategoryService serv;

    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(@RequestBody RoomCategory rm) {    
        try{
            if(rm==null){
                return new ResponseEntity<>(HttpStatus.CREATED);
            }else{
                RoomCategory saved= serv.addRoomCategory(rm);
                return new ResponseEntity<>(saved, HttpStatus.CREATED);
            }
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
public ResponseEntity<List<RoomCategory>> getAllCategories() {
    List<RoomCategory> rr = serv.getAllCategories();

    if (rr == null || rr.isEmpty()) {
        return ResponseEntity.noContent().build(); // 204
    }

    return ResponseEntity.ok(rr); // 200
}


    @GetMapping("/{id}")
public ResponseEntity<?> getCategoryById(@PathVariable long id) {
    RoomCategory saved = serv.getCategoryById(id);

    // Day 6
    if (saved == null) {
        return new ResponseEntity<>("Room category not found", HttpStatus.NOT_FOUND);
    }

    // Day 8
    return ResponseEntity.ok(saved);
}


    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateCategory(@PathVariable long id,@RequestBody RoomCategory rm) {
        return new ResponseEntity<>(serv.updateCategory(id,rm), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deletecategory(@PathVariable long id){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
    @GetMapping("/page/{pageno}/{pagesize}")
    public ResponseEntity<Page<RoomCategory>>withpagination(@PathVariable int pageno , @PathVariable int pagesize){
        Page<RoomCategory> rr = serv.withpagination(pageno,pagesize);
        return  new ResponseEntity<>(rr,HttpStatus.OK);
    }
 
}