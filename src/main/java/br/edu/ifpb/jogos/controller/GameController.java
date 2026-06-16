package br.edu.ifpb.jogos.controller;

import br.edu.ifpb.jogos.model.Game;
import org.springframework.security.access.prepost.PreAuthorize;
import br.edu.ifpb.jogos.service.GameService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService)
    {
        this.gameService = gameService;
    }

    @GetMapping( "/login" )
    public String login()
    {
        return "login";
    }

    @GetMapping({"/", "/games"})
    public String listGames( Model model )
    {
        model.addAttribute( "games", gameService.findAll() );
        return "games-list";
    }

    @ModelAttribute( "game" )
    private Game bindGameToHtmlForm()
    {
        return new Game();
    }

    @GetMapping({"/games/new", "/games/add" })
    @PreAuthorize("hasAuthority('ADMIN')")
    public String showAddForm()
    {
        return "add_game";
    }

    @PostMapping( "/games/save" )
    @PreAuthorize("hasAuthority('ADMIN')")
    public String addGame( @Valid @ModelAttribute Game game, BindingResult result )
    {
        if ( result.hasErrors() )
        {
        if (game.getId() == 0) {
            return "add_game";
        }
            return "edit_game";
        }
        gameService.save( game );
        return "redirect:/games";
    }


    @GetMapping( "/games/delete/{id}" )
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteGame( @PathVariable Long id)
    {
        gameService.deleteById(id);
        return "redirect:/games";
    }

    @GetMapping("/games/edit/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String showEditForm(@PathVariable("id") Long id, Model model)
    {
        Optional<Game> game = gameService.findById( id );
        if (game.isPresent()) {
            model.addAttribute("game", game.get());
            return "edit_game";
        }
        return "redirect:/games";
    }

    @PostMapping("/games/edit/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String updateGame(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("game") Game game,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "edit_game";
        }


        gameService.updateGame(id, game.getName(), game.getPrice(), game.getDurationHours(), game.getReleaseDate(), game.getMultiplayer());
        return "redirect:/games";
    }
}