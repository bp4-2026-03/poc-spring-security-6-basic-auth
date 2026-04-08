package com.github.sanchezih.demo.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.github.sanchezih.demo.model.MyUser;
import com.github.sanchezih.demo.repository.MyUserRepository;

@RestController
public class RegistrationController {

	private final MyUserRepository myUserRepository;
	private final PasswordEncoder passwordEncoder;

	/*----------------------------------------------------------------------------*/

	/**
	 * Inyeccion de dependencias a traves del constructor para el repositorio de
	 * usuarios y el codificador de passwords (PasswordEncoder)
	 * 
	 * @param myUserRepository
	 * @param passwordEncoder
	 */
	public RegistrationController(MyUserRepository myUserRepository, PasswordEncoder passwordEncoder) {
		this.myUserRepository = myUserRepository;
		this.passwordEncoder = passwordEncoder;
	}

	/*----------------------------------------------------------------------------*/

	/**
	 * Endpoint para registrar nuevos usuarios.
	 * 
	 * Recibe un objeto MyUser en el cuerpo del request, codifica su password usando
	 * el PasswordEncoder de Spring Security y persiste el usuario en la base de
	 * datos.
	 * 
	 * @param myUser Objeto que representa al nuevo usuario a registrar.
	 * @return El usuario guardado en la base de datos.
	 */
	@PostMapping("/register/user")
	public MyUser createUser(@RequestBody MyUser myUser) {
		myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));

		// Se guarda y retorna el usuario registrado
		return myUserRepository.save(myUser);
	}
}
