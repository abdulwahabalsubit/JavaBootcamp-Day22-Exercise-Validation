package org.example.eventsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {
    @NotEmpty
    @Size(min = 3)
    private String id;
    @NotEmpty
    @Size(min = 16)
    private String description;
    @NotNull
    @Min(25)
    @Positive
    private int capacity;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    @Future
    private LocalDateTime startDate;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    @Future
    private LocalDateTime endDate;

}
