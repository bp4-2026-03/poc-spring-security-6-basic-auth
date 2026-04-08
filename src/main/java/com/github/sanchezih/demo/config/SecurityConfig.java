package com.github.sanchezih.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.github.sanchezih.demo.service.MyUserDetailsService;

@Configuration // Indica que esta clase contiene definiciones de beans de configuracion.
public class SecurityConfig {

	private final MyUserDetailsService userDetailsService;

	/*----------------------------------------------------------------------------*/

	/**
	 * Inyeccion del servicio personalizado que carga usuarios desde base de datos.
	 * 
	 * @param userDetailsService
	 */
	public SecurityConfig(MyUserDetailsService userDetailsService) {
		this.userDetailsService = userDetailsService;
	}

	/*----------------------------------------------------------------------------*/

	/**
	 * Define un bean que provee un codificador de passwords.
	 */
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * Configura el proveedor de autenticacion utilizando:
	 * 
	 * - El servicio que carga los usuarios (`userDetailsService`)
	 * 
	 * - El codificador de passwords (`BCryptPasswordEncoder`)
	 * 
	 * DaoAuthenticationProvider es una implementacion estandar que usa
	 * UserDetailsService.
	 */
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}

	/**
	 * Configura el filtro de seguridad principal para la aplicacion:
	 * 
	 * - Desactiva CSRF (Cross-Site Request Forgery)
	 * 
	 * - Define reglas de autorizacion para distintos endpoints
	 * 
	 * - Establece el proveedor de autenticacion
	 * 
	 * - Habilita autenticacion HTTP Basic
	 * 
	 * @param httpSecurity
	 * @return
	 * @throws Exception
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		return httpSecurity

				// Desactiva CSRF. No es necesaria en APIs REST, ya que no usamos formularios ni
				// sesiones. Cada request ya incluye autenticacion (por ejemplo, con Basic
				// Auth).
				.csrf(AbstractHttpConfigurer::disable)

				.authorizeHttpRequests(registry -> {

					// Endpoints publicos
					registry.requestMatchers("/api/v1/public/**", "/register/user").permitAll();

					// Endpoints restringidos por rol
					registry.requestMatchers("/api/v1/admin/**").hasRole("ADMIN");
					registry.requestMatchers("/api/v1/user/**").hasRole("USER");

					// Cualquier otra peticion requiere estar autenticado
					registry.anyRequest().authenticated();

				}) //

				.authenticationProvider(authenticationProvider()) // Usa el proveedor definido arriba
				.httpBasic(Customizer.withDefaults()) // Activa autenticacion HTTP Basic

				.build(); // Construye la cadena de filtros
	}
}