package es.safareyes.swapcloset.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

import lombok.extern.slf4j.Slf4j;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ProblemDetail> noEncontrado(
            RecursoNoEncontradoException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.NOT_FOUND,
                "Recurso no encontrado",
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(ConflictoException.class)
    public ResponseEntity<ProblemDetail> conflicto(
            ConflictoException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.CONFLICT,
                "Conflicto",
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<ProblemDetail> reglaNegocio(
            ReglaNegocioException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatusCode.valueOf(422),
                "Regla de negocio",
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(FicheroNoValidoException.class)
    public ResponseEntity<ProblemDetail> ficheroInvalido(
            FicheroNoValidoException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.BAD_REQUEST,
                "Fichero no válido",
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> validacion(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Los datos enviados no son válidos"
        );

        problema.setTitle("Error de validación");
        problema.setInstance(URI.create(request.getRequestURI()));
        problema.setProperty("timestamp", LocalDateTime.now());

        Map<String, String> campos = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                campos.put(error.getField(), error.getDefaultMessage())
        );

        ex.getBindingResult().getGlobalErrors().forEach(error ->
                campos.put(error.getObjectName(), error.getDefaultMessage())
        );

        problema.setProperty("campos", campos);

        return ResponseEntity.badRequest().body(problema);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ProblemDetail> parametrosInvalidos(
            ConstraintViolationException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.BAD_REQUEST,
                "Error de validación",
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ProblemDetail> tipoIncorrecto(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.BAD_REQUEST,
                "Parámetro incorrecto",
                "El parámetro " + ex.getName() + " no es válido",
                request
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ProblemDetail> parametroObligatorio(
            MissingServletRequestParameterException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.BAD_REQUEST,
                "Falta un parámetro",
                "El parámetro " + ex.getParameterName()
                        + " es obligatorio",
                request
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> jsonIncorrecto(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        return respuesta(
                HttpStatus.BAD_REQUEST,
                "JSON incorrecto",
                "El cuerpo de la petición contiene datos no válidos",
                request
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> integridad(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        log.warn("Violación de integridad de datos", ex);

        return respuesta(
                HttpStatus.CONFLICT,
                "Conflicto de integridad",
                "La operación viola una restricción de la base de datos",
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> errorInesperado(
            Exception ex,
            HttpServletRequest request) {

        log.error("Error no controlado", ex);

        if (ex instanceof org.springframework.web.ErrorResponse error) {
            return respuesta(
                    error.getStatusCode(),
                    "Error en la petición",
                    error.getStatusCode().is5xxServerError()
                            ? "Ha ocurrido un error inesperado"
                            : "No se ha podido procesar la petición",
                    request
            );
        }

        return respuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Error interno",
                "Ha ocurrido un error inesperado",
                request
        );
    }

    private ResponseEntity<ProblemDetail> respuesta(
            HttpStatusCode estado,
            String titulo,
            String detalle,
            HttpServletRequest request) {

        ProblemDetail problema =
                ProblemDetail.forStatusAndDetail(estado, detalle);

        problema.setTitle(titulo);
        problema.setInstance(URI.create(request.getRequestURI()));
        problema.setProperty("timestamp", LocalDateTime.now());

        return ResponseEntity.status(estado).body(problema);
    }
}
