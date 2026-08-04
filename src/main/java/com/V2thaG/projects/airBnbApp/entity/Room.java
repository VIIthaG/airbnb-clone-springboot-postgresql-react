package com.V2thaG.projects.airBnbApp.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Room {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn( name = "hotel_id", nullable = false) // owning side
    private Hotel hotel;                              // used to specify the kind of hotel when you create a room

    @Column( nullable = false)
    private String type;                              // used to specify the room type as in: is it deluxe? basic? and so on

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal basePrice;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "TEXT[]") // Maps the Java String[] to PostgreSQL's native TEXT[] array type. Since PostgreSQL doesn't have String DataType
    private String[] photos;             // stores each individual url for the images of things we want to display on the frontend

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "TEXT[]")
    private String[] amenities;

    @Column(nullable = false)
    private Integer totalCount;

    @Column(nullable = false)
    private Integer capacity;

    @CreationTimestamp
    @Column(updatable  = false)
    private LocalDateTime createdAt;     // specifies when an entry is created

    @UpdateTimestamp
    private LocalDateTime updatedAt;     // specifies when an entry has been updated



}
