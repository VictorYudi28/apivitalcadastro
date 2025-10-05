package br.com.fiap.apivitalcadastro.controller;

import br.com.fiap.apivitalcadastro.model.Pessoa;
import br.com.fiap.apivitalcadastro.repository.PessoaRepository;
import br.com.fiap.apivitalcadastro.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
@CrossOrigin(origins = "*") // permite acesso de qualquer origem (útil para testes com Flutter ou Postman)
public class PessoaController {

    @Autowired
    private PessoaRepository repository;

    @Autowired
    private PessoaService pessoaService;

    @GetMapping
    public List<Pessoa> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Pessoa cadastrar(@RequestBody Pessoa pessoa) {
        return repository.save(pessoa);
    }

    // 🔹 Novo endpoint para calcular IMC via função Oracle
    @GetMapping("/imc")
    public ResponseEntity<Double> calcularImc(@RequestParam Double peso, @RequestParam Double altura) {
        Double imc = pessoaService.calcularImc(peso, altura);
        return ResponseEntity.ok(imc);
    }

    @GetMapping("/{id}/imc")
    public ResponseEntity<Double> calcularImcPorId(@PathVariable Long id) {
        Pessoa pessoa = repository.findById(id).orElse(null);
        if (pessoa == null || pessoa.getPeso() == null || pessoa.getAltura() == null) {
            return ResponseEntity.notFound().build();
        }
        Double imc = pessoaService.calcularImc(pessoa.getPeso(), pessoa.getAltura());
        return ResponseEntity.ok(imc);
    }



}

