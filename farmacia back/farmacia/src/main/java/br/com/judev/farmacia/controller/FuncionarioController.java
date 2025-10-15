package br.com.judev.farmacia.controller;

import br.com.judev.farmacia.dto.FuncionarioDto;
import br.com.judev.farmacia.model.Cargo;
import br.com.judev.farmacia.model.Funcionario;
import br.com.judev.farmacia.repository.CargoRepository;
import br.com.judev.farmacia.repository.FuncionarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/funcionarios")
public class FuncionarioController {

    private final FuncionarioRepository funcionarioRepository;
    private final CargoRepository cargoRepository;

    public FuncionarioController(FuncionarioRepository funcionarioRepository, CargoRepository cargoRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.cargoRepository = cargoRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<Funcionario> register(@Valid @RequestBody FuncionarioDto funcionarioDto) {
        Funcionario funcionario = new Funcionario();
        BeanUtils.copyProperties(funcionarioDto, funcionario);

        Cargo cargo = cargoRepository.findById(funcionarioDto.cargoId())
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));

        funcionario.setCargo(cargo);
        Funcionario salvo = funcionarioRepository.save(funcionario);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Funcionario>> getAll(){
        return ResponseEntity.ok(funcionarioRepository.findAll());
    }
}
