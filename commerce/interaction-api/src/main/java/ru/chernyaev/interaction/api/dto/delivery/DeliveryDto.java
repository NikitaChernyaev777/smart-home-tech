package ru.chernyaev.interaction.api.dto.delivery;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;
import org.springframework.validation.annotation.Validated;
import ru.chernyaev.interaction.api.dto.AddressDto;
import ru.chernyaev.interaction.api.enums.delivery.DeliveryState;

import java.util.UUID;

@Getter
@Setter
@Builder
@ToString
@Validated
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DeliveryDto {

    UUID deliveryId;

    @Valid
    @NotNull
    AddressDto fromAddress;

    @Valid
    @NotNull
    AddressDto toAddress;

    @NotNull
    UUID orderId;

    @NotNull
    DeliveryState deliveryState;
}