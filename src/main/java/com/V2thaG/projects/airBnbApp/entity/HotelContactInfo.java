package com.V2thaG.projects.airBnbApp.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable // Embeds all the fields of this class as columns in the owning entity's table in kebab case.
public class HotelContactInfo {

    private String address;
    private String phoneNumber;
    private String email;
    private String location;
}
