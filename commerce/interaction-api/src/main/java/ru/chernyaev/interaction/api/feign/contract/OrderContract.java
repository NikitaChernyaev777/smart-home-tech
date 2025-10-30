package ru.chernyaev.interaction.api.feign.contract;

import org.springframework.data.domain.Page;
import ru.chernyaev.interaction.api.dto.order.OrderDto;

public interface OrderContract {

    Page<OrderDto>
}