package com.taller1.colegioJMA2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.taller1.colegioJMA2.dto.MenusDTO;
import com.taller1.colegioJMA2.service.MenuService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.taller1.colegioJMA2.model.MenusModel;
import com.taller1.colegioJMA2.repository.MenusRepo;

@RestController
@RequestMapping("/api/menus")
public class MenusController {

	@Autowired
	public MenusRepo menusRepo;

	private final MenuService menuService;

	@Autowired
	public MenusController(MenusRepo menusRepo, MenuService menuService) {
		this.menusRepo = menusRepo;
		this.menuService = menuService;
	}

	@GetMapping("/permisos")
	public List<MenusDTO> getPermisosUsuario() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String loginUsuario = authentication.getName();

		return menuService.getMenusByLogin(loginUsuario);
	}

	// POST guardar un nuevo registro
	@PostMapping
	public void GuardarMenu(@RequestBody MenusModel menu) {
		menusRepo.save(menu);
	}

	// DELETE eliminar por clave primaria
	@DeleteMapping("/{codm}")
	public void EliminarMenu(@PathVariable Integer codm) {
		menusRepo.deleteById(codm);
	}

	// PUT actualizar un registro existente
	@PutMapping("/{codm}")
	public void ActualizarMenu(@RequestBody MenusModel menu, @PathVariable int codm) {
		menu.setCodm(codm);
		menusRepo.save(menu);
	}
}
