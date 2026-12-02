package com.taskflow.api.config;

public final class ErrorExamples {

    private ErrorExamples() {
    }

    public static final String BAD_REQUEST_TASK = """
            {
              "status": 400,
              "error": "Error de Validación",
              "message": "Uno o más campos enviados en la solicitud contienen valores inválidos.",
              "path": "/api/v1/tasks",
              "timestamp": "2026-12-03T00:56:46",
              "validationErrors": {
                "title": "El título de la tarea no puede estar vacío"
              }
            }
            """;

    public static final String BAD_REQUEST_CATEGORY = """
            {
              "status": 400,
              "error": "Error de Validación",
              "message": "Uno o más campos enviados en la solicitud contienen valores inválidos.",
              "path": "/api/v1/categories",
              "timestamp": "2026-12-03T00:56:46",
              "validationErrors": {
                "name": "El nombre de la categoría no puede estar vacío"
              }
            }
            """;

    public static final String BAD_REQUEST_REGISTER = """
            {
              "status": 400,
              "error": "Error de Validación",
              "message": "Uno o más campos enviados en la solicitud contienen valores inválidos.",
              "path": "/api/v1/auth/register",
              "timestamp": "2026-12-03T00:56:46",
              "validationErrors": {
                "password": "La contraseña debe tener entre 6 y 72 caracteres"
              }
            }
            """;

    public static final String NOT_FOUND_TASK = """
            {
              "status": 404,
              "error": "Recurso No Encontrado",
              "message": "Tarea no encontrada con id 9999",
              "path": "/api/v1/tasks/9999",
              "timestamp": "2026-12-03T00:56:46"
            }
            """;

    public static final String NOT_FOUND_CATEGORY = """
            {
              "status": 404,
              "error": "Recurso No Encontrado",
              "message": "Categoría no encontrada con id 9999",
              "path": "/api/v1/categories/9999",
              "timestamp": "2026-12-03T00:56:46"
            }
            """;

    public static final String CONFLICT_CATEGORY = """
            {
              "status": 409,
              "error": "Recurso Duplicado",
              "message": "Ya existe una categoría con el nombre: Trabajo",
              "path": "/api/v1/categories",
              "timestamp": "2026-12-03T00:56:46"
            }
            """;

    public static final String CONFLICT_USER = """
            {
              "status": 409,
              "error": "Recurso Duplicado",
              "message": "El nombre de usuario ya está en uso: nicole",
              "path": "/api/v1/auth/register",
              "timestamp": "2026-12-03T00:56:46"
            }
            """;

    public static final String INTERNAL_ERROR = """
            {
              "status": 500,
              "error": "Error Interno del Servidor",
              "message": "Ocurrió un error inesperado en el sistema. Por favor contacte al administrador.",
              "path": "/api/v1/tasks",
              "timestamp": "2026-12-03T00:56:46"
            }
            """;
}