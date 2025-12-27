package com.examly.springapp.controller;

import com.examly.springapp.repository.RoomRepo;
import com.examly.springapp.repository.RoomCategoryRepo;
import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import org.springframework.http.ResponseEntity;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomRepo roomRepo;
    private final RoomCategoryRepo roomCategoryRepo;

    public RoomController(RoomRepo roomRepo,
                          RoomCategoryRepo roomCategoryRepo) {
        this.roomRepo = roomRepo;
        this.roomCategoryRepo = roomCategoryRepo;
    }

    // ADD ROOM
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Room addRoom(@RequestBody Room room) {
        RoomCategory category = roomCategoryRepo
                .findById(room.getRoomCategory().getCategoryId())
                .orElseThrow();
        room.setRoomCategory(category);
        return roomRepo.save(room);
    }

    // GET ALL ROOMS
    @GetMapping
    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    // GET ROOM BY ID
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id) {
        return roomRepo.findById(id).orElseThrow();
    }

    // UPDATE ROOM
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id,
                           @RequestBody Room updatedRoom) {

        Room room = roomRepo.findById(id).orElseThrow();
        room.setRoomNumber(updatedRoom.getRoomNumber());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        room.setAvailable(updatedRoom.isAvailable());
        room.setRoomCategory(updatedRoom.getRoomCategory());

        return roomRepo.save(room);
    }

    // GET ROOMS BY CATEGORY NAME
    @GetMapping("/category/{categoryName}")
    public List<Room> getRoomsByCategoryName(@PathVariable String categoryName) {
        return roomRepo.findByRoomCategory_CategoryName(categoryName);
    }

    // GET ROOM BY ROOM NUMBER
@GetMapping("/number/{roomNumber}")
public ResponseEntity<?> getRoomByNumber(@PathVariable String roomNumber) {

    List<Room> rooms = roomRepo.findByRoomNumber(roomNumber);

    if (rooms.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No room found with number: " + roomNumber);
    }

    return ResponseEntity.ok(rooms);
}

}
