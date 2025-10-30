package ru.chernyaev.delivery.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Address {

    @Id
    @UuidGenerator
    UUID addressId;

    @Column(length = 20)
    String country;

    @Column(length = 30)
    String city;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "Поле 'улица' обязательно для заполнения")
    String street;

    @Column(length = 10)
    String house;

    @Column(length = 10)
    String flat;
}