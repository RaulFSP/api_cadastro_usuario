
package io.github.api_cadastro_usuario.configs;

import java.time.LocalDateTime;

import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;

/**
 *
 * @author raul
 */

@Configuration
public class WebServerFactory {

    @Bean

    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> sessionTimeoutCustomizer(){
        return factory -> factory.addContextCustomizers(c->c.setSessionTimeout(1));
    }

}
