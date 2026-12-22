package org.example.eventsystem.EventController;

import jakarta.validation.Valid;
import org.example.eventsystem.ApiResponse.ApiResponse;
import org.example.eventsystem.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();


    @PostMapping("/add")
    public ResponseEntity<?> createEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body("hava error");
        }
        Event newEvent = new Event(event.getId(), event.getDescription(), event.getCapacity(), event.getStartDate(), event.getEndDate());
        events.add(newEvent);
        return ResponseEntity.status(200).body(new ApiResponse("event with id: " + event.getId() + " created successfully"));
    }

    @GetMapping("/events")
    public ResponseEntity<?> getAllStudent() {
        return ResponseEntity.status(200).body(events);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody Event event, @PathVariable String id) {

        for (Event updateEvent : events) {
            if (updateEvent.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                updateEvent.setDescription(event.getDescription());
                updateEvent.setCapacity(event.getCapacity());
//                updateEvent.setStartDate(event.getStartDate());
//                updateEvent.setEnd(event.getEndDate());
                return ResponseEntity.status(200).body(new ApiResponse("event id: " + id + " updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event with: " + id + " not exist"));
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteEvent(@PathVariable String id) {
        for (Event deleteEvent : events) {
            if (deleteEvent.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                events.remove(deleteEvent);
                return new ApiResponse("event id: " + id + " deleted successfully");
            }
        }
        return new ApiResponse("event with: " + id + " not exist");
    }

    @PutMapping("/changeeventcapacity/{id}")
    public ApiResponse changeEventCapacity(@RequestBody Event event, @PathVariable String id) {
        for (Event changeEventCapacity : events) {
            if (changeEventCapacity.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                changeEventCapacity.setCapacity(event.getCapacity());
                return new ApiResponse("event status with id: " + id + " changed successfully");
            }
        }
        return new ApiResponse("event with id: " + id + " not exist");
    }

    @GetMapping("/findevent/{id}")
    public ApiResponse findEventById(@PathVariable String id) {
        ArrayList<Event> findEvent = new ArrayList<>();
        for (Event event : events) {
            if (event.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                return new ApiResponse("event id: " + id + " " + event);
            }
        }
        return new ApiResponse("event with: " + id + " not exist");
    }
}
