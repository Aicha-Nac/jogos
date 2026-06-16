package br.edu.ifpb.jogos.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

import br.edu.ifpb.jogos.repository.GameRepository;
import br.edu.ifpb.jogos.model.Game;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class GameServiceTest {

    @Mock
    private GameRepository gameRepository;

    private GameService gameService;

    @BeforeEach
    void setUp() {
        gameService = new GameService(gameRepository);
    }

    @Test
    void givenValidGame_whenSave_thenDelegatesAndReturnsSavedGame() {
        Game unsavedGame = aGame("Jogo Base");
        given(gameRepository.save(unsavedGame)).willReturn(aSavedGame("Jogo Base", 1L));

        Game result = gameService.save(unsavedGame);

        assertThat(result.getId()).as("O jogo salvo deve possuir um ID atribuído pelo banco.").isEqualTo(1L);
        assertThat(result.getName()).as("O nome do jogo retornado deve ser igual ao de entrada.").isEqualTo("Jogo Base");
        then(gameRepository).should(times(1)).save(unsavedGame);
    }

    @Test
    void givenExistingGame_whenUpdateGame_thenAppliesNewFieldsToManagedEntity() {
        Game managedGame = aGame("Jogo Antigo");
        given(gameRepository.findById(1L)).willReturn(Optional.of(managedGame));

        Optional<Game> result = gameService.updateGame(
                1L,
                "Jogo Atualizado",
                new BigDecimal("120.00"),
                35,
                LocalDate.now(),
                true
        );

        assertThat(result).isPresent();
        assertThat(managedGame.getName())
                .as("O método updateGame deve sobrescrever o nome da entidade gerenciada para 'Jogo Atualizado'")
                .isEqualTo("Jogo Atualizado");

        assertThat(managedGame.getPrice())
                .as("O preço da entidade gerenciada deve ter sido atualizado para 120.00")
                .isEqualByComparingTo("120.00");

        then(gameRepository).should().findById(1L);
    }


    private static Game aGame(String name) {
        Game game = new Game();
        game.setName(name);
        game.setDurationHours(10);
        game.setPrice(new BigDecimal("99.90"));
        game.setReleaseDate(LocalDate.now());
        game.setMultiplayer(false);
        return game;
    }

    private static Game aSavedGame(String name, Long id) {
        Game game = aGame(name);
        game.setId(id);
        return game;
    }
}