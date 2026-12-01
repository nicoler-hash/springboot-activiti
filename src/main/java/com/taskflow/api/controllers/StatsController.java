package com.taskflow.api.controllers;

import com.taskflow.api.dto.TaskStatsResponse;
import com.taskflow.api.services.TaskStatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Estadísticas de Nicole", description = "Métricas generales de las tareas")
@RestController
@RequestMapping("/api/v1/stats")
public class StatsController {

    private final TaskStatsService taskStatsService;

    public StatsController(TaskStatsService taskStatsService) {
        this.taskStatsService = taskStatsService;
    }

    @Operation(summary = "Obtener estadísticas",
            description = "Devuelve el total de tareas, cuántas están completadas, cuántas pendientes y el entorno actual.")
    @ApiResponse(responseCode = "200", description = "Estadísticas calculadas")
    @GetMapping
    public TaskStatsResponse getStats() {
        return taskStatsService.calculateStats();
    }
}