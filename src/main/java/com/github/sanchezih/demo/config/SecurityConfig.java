package com.github.sanchezih.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Value("${app.security.username1}")
	private String userName1;

	@Value("${app.security.password1}")
	private String password1;

	@Value("${app.security.roluser}")
	private String rolUser;

	@Value("${app.security.username2}")
	private String userName2;

	@Value("${app.security.password2}")
	private String password2;

	@Value("${app.security.roladmin}")
	private String rolAdmin;

	/**
	 * Configura la cadena de filtros de seguridad (SecurityFilterChain) que define
	 * las reglas de autorizacion para los endpoints expuestos.
	 *
	 * - /api/v1/public: Acceso libre sin autenticacion.
	 * 
	 * - /api/v1/user: Requiere autenticacion con rol "USER".
	 * 
	 * - /api/v1/admin: Requiere autenticacion con rol "ADMIN".
	 * 
	 * - Cualquier otro endpoint requiere que el usuario este autenticado.
	 *
	 * @param http instancia de HttpSecurity provista por Spring
	 * @return una instancia de SecurityFilterChain con la configuracion aplicada
	 * @throws Exception en caso de error en la configuracion de seguridad
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http

				.authorizeHttpRequests(authorizeRequest -> authorizeRequest //
						.requestMatchers("/api/v1/public").permitAll() //
						.requestMatchers("/api/v1/user").hasRole(rolUser) //
						.requestMatchers("/api/v1/admin").hasRole(rolAdmin) //
						.anyRequest().authenticated()) //

				// Habilita la autenticacion HTTP Basic utilizando la configuracion
				// predeterminada de Spring Security. Este tipo de autenticacion solicita
				// usuario y password con cada request.
				.httpBasic(Customizer.withDefaults());

		// Paso final en la configuracion de seguridad de Spring. Devuelve la instancia
		// de SecurityFilterChain que define las reglas de seguridad para las rutas
		// expuestas.
		return http.build();
	}

	/**
	 * Define un servicio de autenticacion en memoria con dos usuarios. Los usuarios
	 * y roles son configurados a traves del archivo application.propiedades.
	 * 
	 * @return
	 */
	@Bean
	public UserDetailsService userDetailsService() {

		PasswordEncoder encoder = passwordEncoder();

		UserDetails user1 = User.builder() //
				.username(userName1) //
				.password(encoder.encode(password1)) //
				.roles(rolUser) //
				.build();

		UserDetails user2 = User.builder() //
				.username(userName2) //
				.password(encoder.encode(password2)) //
				.roles(rolAdmin) //
				.build();

		return new InMemoryUserDetailsManager(user1, user2);

	}

	/**
	 * Devuelve un PasswordEncoder que utiliza BCrypt, un algoritmo de hashing
	 * seguro para passwords.
	 * 
	 * @return
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}