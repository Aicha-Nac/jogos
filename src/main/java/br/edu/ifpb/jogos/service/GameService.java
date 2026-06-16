package br.edu.ifpb.jogos.service;

import br.edu.ifpb.jogos.model.Game;
import br.edu.ifpb.jogos.repository.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Transactional(readOnly = true)
    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    @Transactional
    public Game save(Game entity) {
        return gameRepository.save(entity);
    }

    @Transactional
    public void deleteById(Long id) {
        gameRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Game> findById(Long id) {
        return gameRepository.findById(id);
    }

    @Transactional
    public Optional<Game> updateGame(Long id, String name, BigDecimal price,
                                     Integer durationHours, LocalDate releaseDate, Boolean multiplayer) {

        Optional<Game> existingGame = gameRepository.findById(id);

        if (existingGame.isPresent()) {
            Game updatedGame = existingGame.get();
            updatedGame.setName(name);
            updatedGame.setPrice(price);
            updatedGame.setDurationHours(durationHours);
            updatedGame.setReleaseDate(releaseDate);
            updatedGame.setMultiplayer(multiplayer);

            return Optional.of(updatedGame);
        }

        return Optional.empty();
    }
}