package br.edu.ifpb.jogos.config;

import br.edu.ifpb.jogos.model.User;
import br.edu.ifpb.jogos.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Component
public class MyUsernamePwdAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        System.out.println("=== TESTE DE LOGIN ===");
        System.out.println("Tentando logar com o usuário: " + username);

        java.util.Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isEmpty()) {
            System.out.println("ERRO: Usuário " + username + " NÃO foi encontrado no banco de dados!");
            throw new BadCredentialsException("Credenciais inválidas");
        }

        User user = userOpt.get();
        System.out.println("Usuário encontrado no banco! Hash da senha recuperado com sucesso.");

        if (passwordEncoder.matches(password, user.getPassword())) {
            System.out.println("SUCESSO: A senha digitada confere com o Hash do banco!");

            String roleName = user.getRole().getRole();
            System.out.println("Role do usuário vinda do banco: " + roleName);

            List<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority(roleName));

            return new UsernamePasswordAuthenticationToken(username, password, authorities);
        } else {
            System.out.println("ERRO: A senha digitada NÃO bateu com o Hash do banco!");
            throw new BadCredentialsException("Credenciais inválidas");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}