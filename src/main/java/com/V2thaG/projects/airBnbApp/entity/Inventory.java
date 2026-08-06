package com.V2thaG.projects.airBnbApp.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(uniqueConstraints = @UniqueConstraint(
        // Creates a composite unique constraint so the same room in the same hotel cannot be booked more than once on the same date.
        name = "unique_hotel_room_date",
        columnNames = {"hotel_id", "room_id", "date"}
))

public class Inventory {  //this entity basically stores information on a room but on different days so it can have a rooms data stored for one day, then its data after getting updated on another day etc...

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn( name ="hotel_id", nullable = false)
    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY) // Inventory has many to one mapping because a room's status can be updated at any time. The inventory table stores the entire details of a room each time it gets updated hence the many to one relationship
    @JoinColumn( name ="room_id", nullable = false)
    private Room room;

    @Column( nullable = false)
    private LocalDate date;

    @Column(nullable = false, columnDefinition = "INTEGER DEFAULT 0") // Makes this field required and defaults it to 0 if no value is provided when the row is created.
    private Integer bookedCount;

    @Column(nullable = false)
    private Integer totalCount;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal surgeFactor;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;                                        // this is nothing but the Base price that is stored in the room table multiplied by the surge factor for when we would like to change the price

    @CreationTimestamp
    private LocalDateTime createdAt;     // specifies when an entry is created

    @UpdateTimestamp
    private LocalDateTime updatedAt;     // specifies when an entry has been updated

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Boolean closed;

}
