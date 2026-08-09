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

import com.taller1.colegioJMA2.model.ProcesosModel;
import com.taller1.colegioJMA2.repository.ProcesosRepo;


 
@RestController
@RequestMapping("/api/procesos")
public class ProcesosController {

	@Autowired
    private ProcesosRepo procesosRepo;
	
	@GetMapping
    public List<ProcesosModel> ListarProcesos() {
        return procesosRepo.findAll();
    }
    
    // POST 
    @PostMapping
    public void GuardarProceso(@RequestBody ProcesosModel proceso) {
        procesosRepo.save(proceso);
    }
    
    // DELETE 
    @DeleteMapping("/{codp}")
    public void EliminarProceso(@PathVariable int codp) {
        procesosRepo.deleteById(codp);
    }
    
    // PUT
    @PutMapping("/{codp}")
    public void ActualizarProceso(@RequestBody ProcesosModel proceso, @PathVariable int codp) {
        proceso.setCodp(codp);
        procesosRepo.save(proceso);
    }
}
