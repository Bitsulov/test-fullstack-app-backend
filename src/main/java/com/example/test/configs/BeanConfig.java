package com.example.test.configs;

import com.example.test.dtos.user.UserDetailResponse;
import com.example.test.models.entities.Role;
import com.example.test.models.entities.User;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.spi.MappingContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Configuration
public class BeanConfig {
	@Bean
	public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        Converter<Role, String> roleToStringConverter = new Converter<>() {
            @Override
            public String convert(MappingContext<Role, String> context) {
                if (context.getSource() == null) return null;
                Role role = context.getSource();
                return role.getName() != null ? role.getName().getName() : null;
            }
        };

        modelMapper.typeMap(User.class, UserDetailResponse.class)
                .addMappings(mapper -> mapper.using(roleToStringConverter)
                        .map(User::getRole, UserDetailResponse::setRole));

        return modelMapper;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Collections.singletonList("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
