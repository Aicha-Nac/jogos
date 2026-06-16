package br.edu.ifpb.jogos.repository;

import static org.assertj.core.api.Assertions.assertThat;

import br.edu.ifpb.jogos.TestcontainersConfiguration;
import br.edu.ifpb.jogos.model.Game;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;

    @Test
    public void givenGame_whenSave_thenGamelsPersisted() {
        Game game = aGame("Mega Man Zero 3", 15, new BigDecimal("150.00"));

        Game savedGame = gameRepository.save(game);

        assertThat(savedGame.getId()).isNotNull();
        assertThat(savedGame.getName()).isEqualTo("Mega Man Zero 3");
    }

    @Test
    public void givenExistingGame_whenUpdate_thenGamelsUpdated() {
        Game game = aGame("Sifu", 20, new BigDecimal("80.00"));
        Game savedGame = gameRepository.save(game);

        savedGame.setName("Sifu Deluxe Edition");
        Game updatedGame = gameRepository.save(savedGame);

        Optional<Game> found = gameRepository.findById(updatedGame.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Sifu Deluxe Edition");
    }

    private Game aGame(String name, Integer durationHours, BigDecimal price) {
        Game game = new Game();
        game.setName(name);
        game.setDurationHours(durationHours);
        game.setPrice(price);
        game.setReleaseDate(LocalDate.now());
        game.setMultiplayer(false);
        return game;
    }
}