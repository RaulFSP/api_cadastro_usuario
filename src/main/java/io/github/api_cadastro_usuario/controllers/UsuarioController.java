
package io.github.api_cadastro_usuario.controllers;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.api_cadastro_usuario.dtos.request.UsuarioRequest;
import io.github.api_cadastro_usuario.dtos.response.UsuarioResponse;
import io.github.api_cadastro_usuario.services.UsuarioService;
import org.springframework.web.client.HttpServerErrorException;


/**
 *
 * @author raul
 */
@RestController
@RequestMapping(value="/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;
    


    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    @PostMapping
    public ResponseEntity<String> cadastroUsuario(@RequestBody UsuarioRequest request) {
        boolean response = usuarioService.cadastrarUsuario(request);
        if(response){
            return ResponseEntity.status(HttpStatus.CREATED).body("%s cadastrado".formatted(request.username()));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cadastro recusado");
        }
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(HttpSession session, @RequestBody UsuarioRequest request) {
        String username = (String) session.getAttribute("username");

        if(username != null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("%s já está logado".formatted(username));
        }
        boolean isLogged = usuarioService.loginUsuario(request);
        if(isLogged){
            session.setAttribute("username",request.username());
            return   ResponseEntity.status(HttpStatus.ACCEPTED).body("O %s logado com sucesso".formatted(request.username()));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Login falhou");
        }
        
    }

    @GetMapping("/area_usuario")
    public ResponseEntity<String> areaUsuario(HttpSession session) {
        String username = (String) session.getAttribute("username");

        if (username == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuário não fez login ou sessão expirou");
        }

        return ResponseEntity.ok("Acesso garantido para " + username);
    }
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> usuarios() {
        return ResponseEntity.ok(usuarioService.findAll());
    }
    
    
    
}
