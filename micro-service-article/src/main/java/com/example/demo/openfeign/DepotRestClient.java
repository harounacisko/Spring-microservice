package com.example.demo.openfeign;

import com.example.demo.model.Depot;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "depot-service")
public interface DepotRestClient {
    @GetMapping("/ws/depots")
    public List<Depot> getDepots();

    @GetMapping("/ws/depots/{id}")
    public Depot getDepot(@PathVariable("id") long id);
}
