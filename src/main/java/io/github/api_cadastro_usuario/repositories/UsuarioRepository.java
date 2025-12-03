/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.api_cadastro_usuario.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import io.github.api_cadastro_usuario.dtos.request.UsuarioRequest;
import io.github.api_cadastro_usuario.dtos.response.UsuarioResponse;
import io.github.api_cadastro_usuario.exceptions.UsuarioException;
import io.github.api_cadastro_usuario.models.Usuario;

/**
 *
 * @author raul
 */
@Repository
public class UsuarioRepository {

    private final JdbcTemplate template;

    public UsuarioRepository(@Qualifier("h2Template") JdbcTemplate template) {
        this.template = template;
    }

    public List<UsuarioResponse> findAll() {
        String sql = "select * from usuarios";
        return template.query(sql, new UsuarioRowMapper()).stream().map(usuario -> new UsuarioResponse(usuario.getId(), usuario.getUsername(), usuario.getPassword())).toList();
    }

    public boolean cadastrarUsuario(UsuarioRequest request) {
        if (request.username() == null || request.username().isEmpty()) {
            throw new UsuarioException("Username inválido");
        }

        if (request.password() == null || request.password().isEmpty()) {
            throw new UsuarioException("Password inválido");
        }
        String sql = "select * from usuarios u where u.username like '%s'".formatted(request.username());
        List<Usuario> usuario = template.query(sql, new UsuarioRowMapper());
        if (!usuario.isEmpty()) {
            throw new UsuarioException("Username já foi utilizado");
        }
        String password = Base64.getEncoder().encodeToString(request.password().getBytes());
        sql = "insert into usuarios(username,password) values(?,?)";
        template.update(sql,request.username(),password);
        return true;
    }

    public boolean verifyUser(UsuarioRequest request) {
        String password = Base64.getEncoder().encodeToString(request.password().getBytes());
        String sql = "select * from usuarios u where u.username = ? and u.password = ?";
        try{
            template.queryForObject(sql ,new UsuarioRowMapper(),request.username(),password);
            return true;

        } catch(EmptyResultDataAccessException ex){
            throw new UsuarioException("Usuário não encontrado");
        }


    }

    private static class UsuarioRowMapper implements RowMapper<Usuario> {

        @Override
        public Usuario mapRow(ResultSet rs, int row) throws SQLException {
            Usuario usuario = new Usuario();
            usuario.setId(rs.getInt("id"));
            usuario.setUsername(rs.getString("username"));
            usuario.setPassword(rs.getString("password"));
            return usuario;
        }

    }
}
