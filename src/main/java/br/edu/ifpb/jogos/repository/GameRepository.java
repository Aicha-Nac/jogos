package br.edu.ifpb.jogos.repository;

import br.edu.ifpb.jogos.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long>{
}
