package Veiculo.escoladeti.repository;

import Veiculo.escoladeti.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, String> {
}
