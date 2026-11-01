package za.ac.cput.nailbeautysalon.dto;

import java.time.LocalDateTime;

public record AppointmentResponse(
        String appointmentId,
        LocalDateTime dateTime,
        String serviceSelected,
        AddressDto address,
        String notes,
        String status,
        String customerId,
        String customerName,
        String customerEmail,
        String customerCell,
        String paymentId,
        String paymentStatus,
        String paymentMethod,
        Double amount) {
}
