
package io.github.api_cadastro_usuario.services;
import java.util.List;

import org.springframework.stereotype.Service;

import io.github.api_cadastro_usuario.dtos.request.UsuarioRequest;
import io.github.api_cadastro_usuario.dtos.response.UsuarioResponse;
import io.github.api_cadastro_usuario.repositories.UsuarioRepository;
/**
 *
 * @author raul
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    public List<UsuarioResponse> findAll(){
        return usuarioRepository.findAll();
    }

    public boolean cadastrarUsuario(UsuarioRequest request){
       return  usuarioRepository.cadastrarUsuario(request);}

    public boolean loginUsuario(UsuarioRequest request){
        return usuarioRepository.verifyUser(request);
    }
}
