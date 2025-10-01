package Recuperacion_Francicso_Garcia.demo.Services;

import Recuperacion_Francicso_Garcia.demo.Entities.ActorEntiy;
import Recuperacion_Francicso_Garcia.demo.Exceptions.ActorNotFoundException;
import Recuperacion_Francicso_Garcia.demo.Exceptions.vereficarExistenciaActor;
import Recuperacion_Francicso_Garcia.demo.Models.DTO.ActorDTO;
import Recuperacion_Francicso_Garcia.demo.Repositories.ActorRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ActorServices {

    @Autowired
    private ActorRepository repo;

    public Page<ActorDTO> getAllActors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ActorEntiy> pageEntity = repo.findAll(pageable);
        return pageEntity.map(this::ConvertirADTO);
    }

    public  ActorDTO createActor(@Valid ActorDTO json) {
        ActorEntiy objEntity = ConvertirAEntity(json);
        ActorEntiy savedUser = repo.save(objEntity);
        return ConvertirADTO(savedUser);
    }

    public ActorDTO updateActor(@Valid Long id, ActorDTO json) {
        //1. Verificar existencia
        ActorEntiy existencia = repo.findById(id).orElseThrow(()-> new ActorNotFoundException("Usuario no encontrado"));

        //2.Actualizar valores
        existencia.setNombre(json.getNombre());
        existencia.setNacionalidad(json.getNacionalidad());
        ActorEntiy usuarioActualizado = repo.save(existencia);
        return ConvertirADTO(usuarioActualizado);
    }
    public boolean deleteActor(Long id) {
        ActorEntiy existente = repo.findById(id).orElse(null);
        if (existente!=null){
            repo.deleteById(id);
            return true;
        }else {
            log.error("Actor no encontrado");
            return false;
        }
    }

    private ActorDTO ConvertirADTO(ActorEntiy actorEntiy) {
        ActorDTO dto = new ActorDTO();
        dto.setId(actorEntiy.getId());
        dto.setNombre(actorEntiy.getNombre());
        dto.setFechaNacimiento(actorEntiy.getFechaNacimiento());
        dto.setNacionalidad((actorEntiy.getNacionalidad()));
        dto.setPremiosOscar(actorEntiy.getPremiosOscar());
        dto.setSitioWeb(actorEntiy.getSitioWeb());

        return dto;
    }

    private ActorEntiy ConvertirAEntity(@Valid ActorDTO json){
        ActorEntiy entity = new ActorEntiy();
        entity.setNombre(json.getNombre());
        entity.setFechaNacimiento((json.getFechaNacimiento()));
        entity.setNacionalidad(json.getNacionalidad());
        entity.setPremiosOscar(json.getPremiosOscar());
        entity.setSitioWeb(json.getSitioWeb());

        return entity;
    }



}
