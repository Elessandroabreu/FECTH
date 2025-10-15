package br.com.judev.farmacia.controller;


import br.com.judev.farmacia.dto.CargoDto;
import br.com.judev.farmacia.dto.ClienteDto;
import br.com.judev.farmacia.model.Cargo;
import br.com.judev.farmacia.model.Cliente;
import br.com.judev.farmacia.model.Produto;
import br.com.judev.farmacia.repository.CargoRepository;
import br.com.judev.farmacia.repository.ClienteRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/cargos")
@RequiredArgsConstructor
public class CargoController {

    private final CargoRepository cargoRepository;


    @PostMapping("/register")
    public ResponseEntity<Cargo> registerCargo(@Valid @RequestBody CargoDto cargoDto){
        Cargo cargo = new Cargo();
        BeanUtils.copyProperties(cargoDto, cargo);
        return ResponseEntity.ok().body(cargoRepository.save(cargo));
    }
    @GetMapping
    public ResponseEntity<List<Cargo>> getAll(){
        return ResponseEntity.ok(cargoRepository.findAll());
    }

}
