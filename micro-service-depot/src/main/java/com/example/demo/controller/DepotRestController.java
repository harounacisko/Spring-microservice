package com.example.demo.controller;

import com.example.demo.dao.DepotRepository;
import com.example.demo.model.Depot;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class DepotRestController {
    private DepotRepository depotRepository;


    @GetMapping("/depots")
    public List<Depot> getDepots(){
        return depotRepository.findAll();
    }

    @GetMapping("/depots/{id}")
    public Depot getAdresse(@PathVariable("id") long id){
        return depotRepository.findById(id).orElse(null);
    }

    @PostMapping("/depots")
    public Depot addDepot(@RequestBody Depot depot){
        return depotRepository.save(depot);
    }
}
