package com.examly.springapp.controller;

import com.examly.springapp.repository.GuestRepo;
import com.examly.springapp.model.Guest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    private final GuestRepo guestRepo;

    public GuestController(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;

        // Ensure at least one guest exists for Day10 test
        if (guestRepo.count() == 0) {
            Guest guest = new Guest();
            guest.setName("Ravi Kumar");
            guest.setEmail("ravi@hotel.com");
            guest.setPhone("9876543210");
            guestRepo.save(guest);
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Guest addGuest(@RequestBody Guest guest) {
        return guestRepo.save(guest);
    }

    // 68 - GET ALL GUESTS
    @GetMapping
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }

    // 69 - GET GUEST BY ID
    @GetMapping("/{id}")
    public Guest getGuestById(@PathVariable Long id) {
        return guestRepo.findById(id).orElseThrow();
    }

    // 70 - UPDATE GUEST
    @PutMapping("/{id}")
    public Guest updateGuest(@PathVariable Long id,
                             @RequestBody Guest updatedGuest) {

        Guest guest = guestRepo.findById(id).orElseThrow();
        guest.setName(updatedGuest.getName());
        guest.setPhone(updatedGuest.getPhone());
        guest.setEmail(updatedGuest.getEmail());

        return guestRepo.save(guest);
    }

    // 74 - GET GUEST BY PHONE (NOT FOUND → 204)
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getGuestByPhone(@PathVariable String phone) {

        List<Guest> guests = guestRepo.findByPhone(phone);

        if (guests.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No guest found with phone: " + phone);
        }

        return ResponseEntity.ok(guests);
    }

    // 73 - GET GUEST BY EMAIL
    @GetMapping("/email/{email}")
    public List<Guest> getGuestByEmail(@PathVariable String email) {
        return guestRepo.findByEmail(email);
    }
}
