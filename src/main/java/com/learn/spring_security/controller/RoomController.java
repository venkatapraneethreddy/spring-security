package com.learn.spring_security.controller;

import com.learn.spring_security.dto.RoomDto;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @PostMapping
//    @PreAuthorize("hasRole('ADMIN')")
    @PreAuthorize("hasAuthority('ROOM_ADD')")
    public String addRoom(){
        return "Room added";
    }

    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN','STAFF','GUEST')")
    @PreAuthorize("hasAuthority('ROOM_READ')")
    @PostAuthorize("returnObject.assignedTo == authentication.name")
    public RoomDto getRoomById(@PathVariable Long id){
        return new RoomDto(id,"mahesh");
    }

    @GetMapping
//    @PreAuthorize("hasRole('ADMIN','STAFF')")
    @PreAuthorize("hasAuthority('ROOM_READ_ALL')")
    public String getRooms(){
        return "All Rooms";
    }
}
