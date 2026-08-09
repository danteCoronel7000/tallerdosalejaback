package com.taller1.colegioJMA2.service;


import com.taller1.colegioJMA2.dto.MenusDTO;
import com.taller1.colegioJMA2.dto.ProcesoDTO;
import com.taller1.colegioJMA2.model.MenusModel;
import com.taller1.colegioJMA2.model.UsuariosModel;
import com.taller1.colegioJMA2.repository.UsuariosRepo;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MenuService {

    private final UsuariosRepo usuariosRepo;

    public MenuService(UsuariosRepo usuariosRepo) {
        this.usuariosRepo = usuariosRepo;
    }

    public List<MenusDTO> getMenusByLogin(String login) {
        UsuariosModel usuario = usuariosRepo.findById(login)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + login));

        
        Set<MenusModel> menusUnicos = new HashSet<>();

        usuario.getRoles().forEach(rol -> {
            rol.getMenus().forEach(menu -> {
                if (menu.getEstado() == 1) { 
                    menusUnicos.add(menu);
                }
            });
        });

        return menusUnicos.stream()
            .map(menu -> {
            	MenusDTO dto = new MenusDTO();
                dto.setCodm(menu.getCodm());
                dto.setNombre(menu.getNombre());
                dto.setEstado(menu.getEstado());

                // Mapear los Procesos del Menú
                List<ProcesoDTO> procesosDTO = menu.getProcesos().stream()
                    .filter(p -> p.getEstado() == 1) 
                    .map(p -> {
                        ProcesoDTO pDto = new ProcesoDTO();
                        pDto.setCodp(p.getCodp());
                        pDto.setNombre(p.getNombre());
                        pDto.setEnlace(p.getEnlace());
                        pDto.setAyuda(p.getAyuda());
                        pDto.setEstado(p.getEstado());
                        return pDto;
                    })
                    .collect(Collectors.toList());
                    
                dto.setProcesos(procesosDTO);
                return dto;
            })
            .sorted(Comparator.comparing(MenusDTO::getCodm))
            .collect(Collectors.toList());
    }
}