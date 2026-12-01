package com.taskflow.api.controllers;

import com.taskflow.api.dto.ErrorResponseDTO;
import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
import com.taskflow.api.exception.ResourceNotFoundException;
import com.taskflow.api.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tareas", description = "Endpoints para la gestión del ciclo de vida de tareas en TaskFlow API")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(summary = "Obtener todas las tareas",
            description = "Recupera una lista de tareas registradas con opción de filtrado por estado o término de búsqueda.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de tareas recuperada exitosamente")
    })
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(
            @RequestParam(required = false) Boolean completed,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(taskService.getAllTasks(completed, search));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener tarea por ID",
            description = "Busca una tarea específica a partir de su identificador numérico único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea encontrada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva tarea",
            description = "Registra una nueva tarea en el sistema y retorna el recurso creado con la cabecera Location.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tarea creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO createdTask = taskService.createTask(requestDTO);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdTask.id())
                .toUri();
        return ResponseEntity.created(location).body(createdTask);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una tarea",
            description = "Reemplaza el título y la descripción de una tarea existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO requestDTO) {
        return taskService.updateTask(id, requestDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "Completar una tarea",
            description = "Marca una tarea existente como completada.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea marcada como completada"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TaskResponseDTO> markAsCompleted(@PathVariable Long id) {
        return taskService.markAsCompleted(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id " + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una tarea",
            description = "Elimina una tarea a partir de su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tarea eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (!taskService.deleteTask(id)) {
            throw new ResourceNotFoundException("Tarea no encontrada con id " + id);
        }
        return ResponseEntity.noContent().build();
    }
}