package Veiculo.escoladeti.services;

import Veiculo.escoladeti.model.Veiculo;
import Veiculo.escoladeti.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {
    @Autowired
    private VeiculoRepository veiculoRepository;


    public boolean criarVeiculo(Veiculo v){
        Veiculo novoVeiculo = new Veiculo();
        novoVeiculo.setPlaca(v.getPlaca());
        novoVeiculo.setAnoFabricacao(v.getAnoFabricacao());
        novoVeiculo.setModelo(v.getModelo());

        veiculoRepository.save(novoVeiculo);
        return veiculoRepository.existsById(v.getPlaca());
    }

    public List<Veiculo> getVeiculos(){
        return veiculoRepository.findAll();
    }

    public Boolean editarVeiculo(String placa, Veiculo v){
        if(veiculoRepository.existsById(placa)){
            Veiculo veiculoAtualizado = new Veiculo();
            veiculoAtualizado.setModelo(v.getModelo());
            veiculoAtualizado.setPlaca(v.getPlaca());
            veiculoAtualizado.setAnoFabricacao(v.getAnoFabricacao());
            veiculoRepository.save(veiculoAtualizado);
            return true;
        } return false;
    }

    public boolean deletarVeiculo(String placa){
        if(veiculoRepository.existsById(placa)){
            veiculoRepository.deleteById(placa);
            return true;
        } return  false;
    }
}
