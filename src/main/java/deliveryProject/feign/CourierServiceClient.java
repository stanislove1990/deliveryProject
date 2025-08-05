package deliveryProject.feign;

import deliveryProject.DTO.CourierDto;
import deliveryProject.DTO.CourierRequestDTO;
import deliveryProject.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "newProgectCoducation", url =  "${newProgectCoducation.service.url}",
configuration = FeignConfig.class)
public interface CourierServiceClient {
    @GetMapping("/api/couriers/{id}")
    CourierDto getCourierById(@PathVariable Long id);

    @PostMapping("/couriers/get")
    CourierDto getCourierByIdPost(@RequestBody CourierRequestDTO request);
}
