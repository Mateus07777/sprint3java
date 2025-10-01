package com.mottu.repository;

import com.mottu.entity.Moto;
import com.mottu.entity.Moto.StatusMoto;
import com.mottu.entity.Moto.LocalizacaoMoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MotoRepository extends JpaRepository<Moto, Long> {

    List<Moto> findByStatus(StatusMoto status);

    List<Moto> findByLocalizacao(LocalizacaoMoto localizacao);

    @Query("SELECT m FROM Moto m WHERE m.bateria < :bateriaMinima")
    List<Moto> findComBateriaBaixa(Double bateriaMinima);

    boolean existsByPlaca(String placa);
}
