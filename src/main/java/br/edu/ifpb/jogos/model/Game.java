package br.edu.ifpb.jogos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "GAME")
public class Game {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "GAME_ID")
  private Long id;

  @NotBlank(message = "O nome do jogo é obrigatório.")
  @Column(name = "GAME_NAME", nullable = false, length = 150)
  private String name;

  @NotNull(message = "A duração em horas é obrigatória.")
  @Positive(message = "A duração deve ser um número positivo maior que zero.")
  @Column(name = "DURATION_HOURS", nullable = false)
  private Integer durationHours;

  @NotNull(message = "O preço é obrigatório.")
  @Positive(message = "O preço deve ser um valor positivo maior que zero.")
  @Column(name = "PRICE", nullable = false, precision = 10, scale = 2)
  private BigDecimal price;

  @NotNull(message = "A data de lançamento é obrigatória.")
  @FutureOrPresent(message = "A data de lançamento deve ser hoje ou uma data futura.")
  @Column(name = "RELEASE_DATE", nullable = false)
  private LocalDate releaseDate;

  @NotNull(message = "A indicação de multiplayer é obrigatória.")
  @Column(name = "MULTIPLAYER", nullable = false)
  private Boolean multiplayer;

  public Game() {
  }

  public Game(Long id, String name, Integer durationHours, BigDecimal price, LocalDate releaseDate, Boolean multiplayer) {
    this.id = id;
    this.name = name;
    this.durationHours = durationHours;
    this.price = price;
    this.releaseDate = releaseDate;
    this.multiplayer = multiplayer;
}
  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getName() {
    return name;
  }

  public void setName(String Name) {
    this.name = name;
  }


  public Integer getDurationHours() {
    return durationHours;
  }

  public void setDurationHours(Integer durationHours) {
    this.durationHours = durationHours;
  }


  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }


  public LocalDate getReleaseDate() {
    return releaseDate;
  }

  public void setReleaseDate(LocalDate releaseDate) {
    this.releaseDate = releaseDate;
  }


  public Boolean getMultiplayer() {
    return multiplayer;
  }

  public void setMultiplayer(Boolean multiplayer) {
    this.multiplayer = multiplayer;
  }

}
