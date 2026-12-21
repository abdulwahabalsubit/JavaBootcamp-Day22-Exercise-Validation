package org.example.day21lab5eventsystem.EventController;

import org.example.day21lab5eventsystem.ApiResponse.ApiResponse;
import org.example.day21lab5eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();


    @PostMapping("/add")
    public ApiResponse createEvent(@RequestBody Event event) {
        Event newEvent = new Event(event.getId(), event.getDescription(), event.getCapacity(), event.getStartDate(), event.getEndDate());
        events.add(newEvent);
        return new ApiResponse("event with id: " + event.getId() + " created successfully");
    }

    @GetMapping("/events")
    public ArrayList<Event> getAllStudent() {
        return events;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateStudent(@RequestBody Event event, @PathVariable String id) {

        for (Event updateEvent : events) {
            if (updateEvent.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                updateEvent.setDescription(event.getDescription());
                updateEvent.setCapacity(event.getCapacity());
//                updateEvent.setStartDate(event.getStartDate());
//                updateEvent.setEnd(event.getEndDate());
                return new ApiResponse("event id: " + id + " updated successfully");
            }
        }
        return new ApiResponse("event with: " + id + " not exist");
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
