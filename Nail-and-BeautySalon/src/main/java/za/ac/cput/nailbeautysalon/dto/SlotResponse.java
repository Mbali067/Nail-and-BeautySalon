package za.ac.cput.nailbeautysalon.dto;

import java.time.LocalDateTime;

public record SlotResponse(LocalDateTime dateTime, String time, boolean available) {
}
