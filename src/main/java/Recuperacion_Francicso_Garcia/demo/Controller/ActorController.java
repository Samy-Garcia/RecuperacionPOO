package Recuperacion_Francicso_Garcia.demo.Controller;

import Recuperacion_Francicso_Garcia.demo.Exceptions.ExceptionActorDontInsert;
import Recuperacion_Francicso_Garcia.demo.Models.ApiResponse.ApiResponse;
import Recuperacion_Francicso_Garcia.demo.Models.DTO.ActorDTO;
import Recuperacion_Francicso_Garcia.demo.Services.ActorServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/Actores")
public class ActorController {
    @Autowired
    private ActorServices service;

    @GetMapping("/getActores")
    public ResponseEntity<ApiResponse<Page<ActorDTO>>>ObtenerActores(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "La paginación de datos debe estar entre 1 y 50"
            ));
            return ResponseEntity.ok(null);
        }
        Page<ActorDTO> users = service.getAllActors(page, size);
        if (users == null) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "Error al obtener los datos"
            ));
        }
        return ResponseEntity.ok(ApiResponse.success("Datos consultados correctamente", users));

    }

    @PostMapping("/newUser")
    public ResponseEntity<ApiResponse<ActorDTO>> insertarActor(@Valid @RequestBody ActorDTO json){
        if (json == null){
            throw new ExceptionActorDontInsert("Error al recibir y procesar la información del usuario");
        }
        ActorDTO usuarioGuardado = service.createActor(json);
        if (usuarioGuardado == null){
            throw new ExceptionActorDontInsert("El usuario no pudo ser registrado debido a algun inconveniente con los datos");
        }
        return ResponseEntity.ok(ApiResponse.success("Usuario registrado exitosamente", usuarioGuardado));
    }

    @PutMapping("/updateActor/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @Valid
            @PathVariable Long id,
            @RequestBody ActorDTO json,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try{
            ActorDTO usuarioActualizado = service.updateActor(id, json);
            return ResponseEntity.ok(usuarioActualizado);
        }catch (Exception e){
            return ResponseEntity.badRequest().body("Error al modificar el usuario");
        }
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<Map<String, Object>> eliminarUsuario(
            @PathVariable Long id
    ){
        try{
            if (!service.deleteActor(id)){
                //La eliminacion no se pudo realizar
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("Error", "El usuario no encontrado")
                        .body(Map.of(
                                "Error", "NOT FOUND",
                                "Mensjae", "El usuario no fue encontrado",
                                "Fecha y hora", Instant.now().toString()
                        ));
            }
            //La eliminacion si se ejecuto correctamente
            return ResponseEntity.ok().body(Map.of(
                    "status", "Proceso completado",
                    "mensaje", "Usuario eliminado exitosamente"
            ));
        }catch (Exception e){
            // Si ocurre cualquier error inesperado, retorna 500 (Internal Server Error)
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",  // Indicador de error
                    "message", "Error al eliminar el usuario",  // Mensaje general
                    "detail", e.getMessage()  // Detalles técnicos del error (para debugging)
            ));
        }
    }

}
