package Veiculo.escoladeti.controller;

import Veiculo.escoladeti.model.Veiculo;
import Veiculo.escoladeti.services.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VeiculoController {
    @Autowired
    private VeiculoService veiculoService;

    @GetMapping
    List<Veiculo> obterVeiculos(){
        return veiculoService.getVeiculos();
    }
    @PostMapping
    ResponseEntity<String> criarVeiculo(@RequestBody Veiculo veiculo){
        if(veiculoService.criarVeiculo(veiculo)){
            return ResponseEntity.status(HttpStatus.CREATED).body("Veículo adicionado!");
        } return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Veículo não possui todas as informações necessárias");
    }

    @PutMapping("/{id}")
    ResponseEntity<String> alterarVeiculo(@PathVariable String placa, @RequestBody Veiculo veiculo){
        if(veiculoService.editarVeiculo(placa, veiculo)){
            return ResponseEntity.ok().body("Veículo alterado com sucesso!");
        } return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrado");
    }

    @DeleteMapping("/{id}")
    ResponseEntity<String> excluirVeiculo(@PathVariable String placa){
        if(veiculoService.deletarVeiculo(placa)){
            return ResponseEntity.ok().build();
        } return ResponseEntity.notFound().build();
    }
}
