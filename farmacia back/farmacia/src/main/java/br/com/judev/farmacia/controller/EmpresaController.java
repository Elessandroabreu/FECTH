package br.com.judev.farmacia.controller;

import br.com.judev.farmacia.dto.EmpresaDto;
import br.com.judev.farmacia.dto.FuncionarioDto;
import br.com.judev.farmacia.model.Cargo;
import br.com.judev.farmacia.model.Empresa;
import br.com.judev.farmacia.model.Funcionario;
import br.com.judev.farmacia.repository.EmpresaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/empresas")
public class EmpresaController {
    
    private final EmpresaRepository empresaRepository;

    public EmpresaController(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<Empresa> register(@Valid @RequestBody EmpresaDto empresaDto) {
        Empresa empresa = new Empresa();
        BeanUtils.copyProperties(empresaDto, empresa);
        return ResponseEntity.ok().body(empresaRepository.save(empresa));
    }

    @GetMapping
    public ResponseEntity<List<Empresa>> getAll(){
        return ResponseEntity.ok(empresaRepository.findAll());
    }
}
