package com.github.sanchezih.demo.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.github.sanchezih.demo.model.MyUser;
import com.github.sanchezih.demo.repository.MyUserRepository;

/**
 * Implementacion personalizada de UserDetailsService.
 * 
 * Esta clase se encarga de recuperar los datos de un usuario desde la base de
 * datos (a traves del repositorio) y construir un objeto UserDetails que Spring
 * Security usara para la autenticacion y autorizacion.
 */
@Service
public class MyUserDetailsService implements UserDetailsService {

	private final MyUserRepository myUserRepository;

	/*----------------------------------------------------------------------------*/

	/**
	 * Inyeccion de dependencia del repositorio de usuarios.
	 * 
	 * @param myUserRepository
	 */
	public MyUserDetailsService(MyUserRepository myUserRepository) {
		this.myUserRepository = myUserRepository;
	}

	/*----------------------------------------------------------------------------*/

	/**
	 * Carga los detalles de un usuario a partir del nombre de usuario.
	 * 
	 * Este metodo es invocado automaticamente por Spring Security durante el
	 * proceso de autenticacion.
	 * 
	 * @param username El nombre de usuario.
	 * @return UserDetails con la informacion necesaria para la autenticacion.
	 * @throws UsernameNotFoundException Si no se encuentra un usuario con el nombre
	 *                                   especificado.
	 */
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Optional<MyUser> user = myUserRepository.findByUsername(username);

		if (user.isPresent()) {
			var userObj = user.get();
			return User.builder() //
					.username(userObj.getUsername()) //
					.password(userObj.getPassword()) //
					.roles(getRoles(userObj)) //
					.build();
		} else {
			// Lanza excepcion si no se encuentra el usuario
			throw new UsernameNotFoundException(username);
		}
	}

	/**
	 * Devuelve los roles del usuario como array de Strings.
	 * 
	 * Si el usuario no tiene roles asignados, se le asigna el rol por defecto
	 * "USER".
	 * 
	 * @param user Objeto MyUser con la informacion del usuario.
	 * @return Array de roles.
	 */
	private String[] getRoles(MyUser user) {

		if (user.getRole() == null) {
			return new String[] { "USER" };
		}

		// Permite multiples roles separados por coma, ej: "ADMIN,USER"
		return user.getRole().split(",");
	}
}