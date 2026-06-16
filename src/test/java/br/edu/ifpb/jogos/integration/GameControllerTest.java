package br.edu.ifpb.jogos.integration;

import br.edu.ifpb.jogos.TestcontainersConfiguration;
import br.edu.ifpb.jogos.repository.GameRepository;
import br.edu.ifpb.jogos.model.Game;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@DisplayName("Testes de integração fim a fim para GameController")
@AutoConfigureMockMvc
@Import({TestcontainersConfiguration.class})
@ActiveProfiles("test")
@Transactional
public class GameControllerTest {

    @Autowired
    private MockMvcTester mockMvc;

    @Autowired
    private GameRepository gameRepository;

    @Test
    @WithMockUser(username = "pedro", password = "abc", roles = { "ADMIN" })
    public void givenAuthenticatedUser_whenPostGame_thenItIsSavedAndRedirects() {

        var response = mockMvc.perform(
                post("/games/add")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", "Jogo Novo")
                        .param("durationHours", "50")
                        .param("price", "199.90")
                        .param("releaseDate", LocalDate.now().toString())
                        .param("multiplayer", "true")
                        .with(csrf())
        );


        assertThat(response)
                .as("Esperado um redirecionamento 302 após a criação do jogo.")
                .hasStatus(HttpStatus.FOUND);

        assertThat(response)
                .redirectedUrl()
                .as("O teste deve falhar se o controller não redirecionar para /games.")
                .isEqualTo("/games");

        assertThat(gameRepository.count())
                .as("Esperado que exatamente um jogo tenha sido salvo no banco.")
                .isEqualTo(1);

        Game savedGame = gameRepository.findAll().getFirst();
        assertThat(savedGame.getName()).isEqualTo("Jogo Novo");
    }

    @Test
    @WithMockUser(username = "pedro", password = "abc", roles = { "ADMIN" })
    public void givenAuthenticatedUserAndExistingGame_whenEdit_thenItIsUpdatedAndRedirects() {
        Game game = aGame("Jogo Original", 30, BigDecimal.valueOf(99.90), LocalDate.now(), false);
        Game saved = gameRepository.saveAndFlush(game);


        var response = mockMvc.perform(
                post("/games/edit/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", "Jogo Modificado")
                        .param("durationHours", "35")
                        .param("price", "120.00")
                        .param("releaseDate", LocalDate.now().toString())
                        .param("multiplayer", "true")
                        .with(csrf())
        );

        assertThat(response)
                .as("Esperado um redirecionamento 302 após a edição do jogo.")
                .hasStatus(HttpStatus.FOUND);

        assertThat(response)
                .redirectedUrl()
                .as("O teste deve falhar se o controller não redirecionar para /games.")
                .isEqualTo("/games");


        Game updatedGame = gameRepository.findById(saved.getId()).orElseThrow();
        assertThat(updatedGame.getName())
                .as("O nome do jogo deveria ter sido atualizado para 'Jogo Modificado'.")
                .isEqualTo("Jogo Modificado");
    }


    private Game aGame(String name, Integer durationHours, BigDecimal price, LocalDate releaseDate, Boolean multiplayer) {
        Game game = new Game();
        game.setName(name);
        game.setDurationHours(durationHours);
        game.setPrice(price);
        game.setReleaseDate(releaseDate);
        game.setMultiplayer(multiplayer);
        return game;
    }
}