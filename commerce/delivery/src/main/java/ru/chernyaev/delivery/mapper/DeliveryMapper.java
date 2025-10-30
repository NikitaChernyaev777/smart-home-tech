package ru.chernyaev.delivery.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import ru.chernyaev.delivery.model.Address;
import ru.chernyaev.delivery.model.Delivery;
import ru.chernyaev.interaction.api.dto.AddressDto;
import ru.chernyaev.interaction.api.dto.delivery.DeliveryDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface DeliveryMapper {

    @Mapping(target = "deliveryId", ignore = true)
    @Mapping(target = "fromAddress", source = "fromAddress", qualifiedByName = "toAddressEntity")
    @Mapping(target = "toAddress", source = "toAddress", qualifiedByName = "toAddressEntity")
    Delivery toDeliveryEntity(DeliveryDto dto);

    @Mapping(target = "fromAddress", source = "fromAddress", qualifiedByName = "toAddressDto")
    @Mapping(target = "toAddress", source = "toAddress", qualifiedByName = "toAddressDto")
    DeliveryDto toDeliveryDto(Delivery entity);

    @Named("toAddressEntity")
    @Mapping(target = "addressId", ignore = true)
    Address toAddressEntity(AddressDto dto);

    @Named("toAddressDto")
    AddressDto toAddressDto(Address entity);
}