package com.example.eventsystem.Controller;

import Api.ApiResponse;
import com.example.eventsystem.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents(){
        return ResponseEntity.status(HttpStatus.OK).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }
        event.setStartDate(LocalDateTime.now());
        events.add(event);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }
        events.set(index, event);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index){
        events.remove(index);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Event deleted successfully"));
    }

    @PutMapping("/update/{index}/capacity/{capacity}")
    public ResponseEntity<?> updateCapacity(@PathVariable int index, @PathVariable int capacity){
        if(capacity <= 25){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("capacity should be greater than 25"));
        }
        events.get(index).setCapacity(capacity);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("capacity updated successfully"));
    }

    @GetMapping("/get-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        for(Event e : events){
            if(e.getId().equals(id)){
                return ResponseEntity.status(HttpStatus.OK).body(e);
            }
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No such event with this id"));
    }
}
