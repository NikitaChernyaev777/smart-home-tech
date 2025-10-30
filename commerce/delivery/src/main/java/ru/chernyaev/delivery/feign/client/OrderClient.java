package ru.chernyaev.delivery.feign.client;

import org.springframework.cloud.openfeign.FeignClient;
import ru.chernyaev.interaction.api.feign.contract.OrderContract;

@FeignClient(name = "order", path = "/api/v1/order")
public interface OrderClient extends OrderContract {
}