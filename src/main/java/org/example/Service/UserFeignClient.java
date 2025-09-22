package org.example.Service;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;


import java.util.UUID;

@FeignClient(name = "user-service",url = "http://localhost:8082")
public interface UserFeignClient {

    @DeleteMapping("/api/v1/{uuid}")
    void delete(@PathVariable UUID uuid);

}
