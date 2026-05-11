

package  com.gateway.api_gateway.config;
import org.springframework.context.annotation.Bean;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;

@Configuration
public class SecurityWebConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http){
        http.csrf(n-> n.disable())
                .httpBasic(n-> n.disable())
                .formLogin(n-> n.disable())
                .authorizeExchange(exchange-> exchange.pathMatchers("/auth/**").permitAll().anyExchange().permitAll());
        return http.build();
    }

}