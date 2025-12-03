/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package io.github.api_cadastro_usuario.configs;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

/**
 *
 * @author raul
 */
@Configuration
public class ConfigDatasource {

    @Bean(name="mysqlDS")
    public DataSource datasource(){
        var ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://127.0.0.1:3306/banco_ebac");
        ds.setUsername("root");
        ds.setPassword("1234");
        var template = new JdbcTemplate(ds);
        template.execute("""
                
                create table if not exists usuarios (
                    id int auto_increment primary key,
                    username varchar(100) not null unique,
                    password varchar(100) not null
                )
                
                """);
        return ds;
    }
    @Bean(name="mysqlTemplate")
    public JdbcTemplate mysqlJdbcTemplate(@Qualifier("mysqlDS")DataSource dataSource){
        return new JdbcTemplate(dataSource);
    }

    @Bean(name = "h2DS")
    public DataSource h2DataSource() {
         var ds =DataSourceBuilder.create()
                .driverClassName("org.h2.Driver")
                .url("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE")
                .username("sa")
                .password("")
                .build();
        var template = new JdbcTemplate(ds);
        template.execute("""
                
                create table if not exists usuarios (
                    id int auto_increment primary key,
                    username varchar(100) not null unique,
                    password varchar(100) not null
                )
                
                """);

         return ds;
    }

    @Bean(name = "h2Template")
    public JdbcTemplate h2JdbcTemplate(@Qualifier("h2DS") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
