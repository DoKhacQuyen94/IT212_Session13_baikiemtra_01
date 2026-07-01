package org.example.kiemtra.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String roomNumber;
    @ManyToOne
    @JoinColumn(name = "room_type_id")
    private RoomType roomType;
    private String status; // Available, Occupied, Cleaning, Maintenance
}
