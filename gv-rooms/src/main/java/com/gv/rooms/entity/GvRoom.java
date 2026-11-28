package com.gv.rooms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "gv_room")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GvRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    @NotBlank
    private String hotelName;

    @NotBlank
    private String roomType;

    @Positive
    private Double price;

    @Min(0)
    private Integer availability;
}