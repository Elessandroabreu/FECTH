package br.com.judev.farmacia.controller;

import br.com.judev.farmacia.dto.ClienteDto;
import br.com.judev.farmacia.model.Cargo;
import br.com.judev.farmacia.model.Cliente;
import br.com.judev.farmacia.repository.ClienteRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteRepository clienteRepository;


    @PostMapping("/register")
    public ResponseEntity<Cliente> register(@Valid @RequestBody ClienteDto clienteDto){
        Cliente cliente = new Cliente();
        BeanUtils.copyProperties(clienteDto, cliente);
        return ResponseEntity.ok().body(clienteRepository.save(cliente));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> getAll(){
        return ResponseEntity.ok(clienteRepository.findAll());
    }
}
