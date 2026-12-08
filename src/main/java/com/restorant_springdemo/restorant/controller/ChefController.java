package com.restorant_springdemo.restorant.controller;

import com.restorant_springdemo.restorant.dto.ChefDto;
import com.restorant_springdemo.restorant.service.ChefService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chefs")
public class ChefController {

    private ChefService chefService;

    @Autowired
    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping
    public List<ChefDto> getAllChef() {

        return chefService.getAllChef();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{id}")
    public ChefDto getChefById(@PathVariable Long id) {

        return chefService.getChefById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ChefDto saveChef(
            @Valid @RequestBody ChefDto chefDto) {

        return chefService.saveChef(chefDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public ChefDto updateChef(
            @Valid @RequestBody ChefDto chefDto) {

        return chefService.updateChef(chefDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping
    public void deleteChefById(@RequestParam Long id) {

        chefService.deleteChefById(id);
    }
}