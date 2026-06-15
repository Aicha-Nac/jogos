package br.edu.ifpb.jogos;

import org.springframework.boot.SpringApplication;

public class TestJogosApplication {

	public static void main(String[] args) {
		SpringApplication.from(JogosApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
