package org.example.kiemtra.dto;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class BookingRequest {
    private Long customerId;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private List<Long> roomIds;
}
