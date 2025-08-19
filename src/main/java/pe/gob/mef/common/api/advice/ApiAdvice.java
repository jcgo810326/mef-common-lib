package pe.gob.mef.common.api.advice;

import jakarta.validation.ConstraintDefinitionException;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import pe.gob.mef.common.api.response.ApiErrorResponse;
import pe.gob.mef.common.enums.ErrorBD;
import pe.gob.mef.common.enums.ErrorValidacion;
import pe.gob.mef.common.exception.MetodoNoExisteException;

public class ApiAdvice extends ResponseEntityExceptionHandler {
  private static final Logger log = LoggerFactory.getLogger(ApiAdvice.class);

  @ExceptionHandler(value = {ConstraintViolationException.class})
  protected ResponseEntity<Object> handleConstraintViolationException(
      ConstraintViolationException ex, WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.PARAMETRO.getCodigo())
            .mensaje(ErrorValidacion.PARAMETRO.getMensaje()).build();
    ex.getConstraintViolations().stream().forEach(v -> {
      String[] f = v.getPropertyPath().toString().split("\\.");
      String nombreField = f.length > 1 ? f[1] : f[0];
      response.agregarErrorValidacion(nombreField, v.getMessage());
    });
    return this.handleExceptionInternal((Exception) ex, response, new HttpHeaders(),
        HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(value = {ConstraintDefinitionException.class})
  protected ResponseEntity<Object> handleConstraintDefinitionException(
      ConstraintDefinitionException ex, WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.PARAMETRO.getCodigo())
            .mensaje(ErrorValidacion.PARAMETRO.getMensaje()).build();
    return this.handleExceptionInternal((Exception) ex, response, new HttpHeaders(),
        HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(value = {MethodArgumentTypeMismatchException.class})
  protected ResponseEntity<Object> handleMethodArgumentTypeMismatchException(
      MethodArgumentTypeMismatchException ex, WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.TIPO_DATO_INCORRECTO.getCodigo())
            .mensaje(String.format(ErrorValidacion.TIPO_DATO_INCORRECTO.getMensaje(), ex.getName()))
            .build();
    return this.handleExceptionInternal((Exception) ex, response, new HttpHeaders(),
        HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(value = {IllegalArgumentException.class})
  protected ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException ex,
      WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.ARGUMENTO_INVALIDO.getCodigo())
            .mensaje(
                String.format(ErrorValidacion.ARGUMENTO_INVALIDO.getMensaje(), ex.getMessage()))
            .build();
    return this.handleExceptionInternal(ex, response, new HttpHeaders(),
        HttpStatus.INTERNAL_SERVER_ERROR, request);
  }

  @ExceptionHandler(value = {IllegalStateException.class})
  protected ResponseEntity<Object> handleIllegalStateException(IllegalStateException ex,
      WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.PARAMETRO.getCodigo())
            .mensaje(ErrorValidacion.PARAMETRO.getMensaje()).build();
    return this.handleExceptionInternal(ex, response, new HttpHeaders(), HttpStatus.BAD_REQUEST,
        request);
  }

  @ExceptionHandler(value = {MetodoNoExisteException.class})
  protected ResponseEntity<Object> handleMetodoNoExisteException(MetodoNoExisteException ex,
      WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.METODO_NO_EXISTE.getCodigo())
            .mensaje(ErrorValidacion.METODO_NO_EXISTE.getMensaje()).build();
    return this.handleExceptionInternal(ex, response, new HttpHeaders(), HttpStatus.BAD_REQUEST,
        request);
  }

  protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
      HttpHeaders headers, HttpStatus status, WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.PARAMETRO.getCodigo())
            .mensaje(ErrorValidacion.PARAMETRO.getMensaje()).build();
    ex.getBindingResult().getFieldErrors().stream()
        .forEach(e -> response.agregarErrorValidacion(e.getField(), e.getDefaultMessage()));
    return this.handleExceptionInternal((Exception) ex, response, new HttpHeaders(),
        HttpStatus.BAD_REQUEST, request);
  }

  protected ResponseEntity<Object> handleMissingServletRequestParameter(
      MissingServletRequestParameterException ex, HttpHeaders headers, HttpStatus status,
      WebRequest request) {
    ApiErrorResponse response =
        ApiErrorResponse.builder().codigo(ErrorValidacion.PARAMETRO.getCodigo())
            .mensaje(ErrorValidacion.PARAMETRO.getMensaje()).build();
    response.agregarErrorValidacion(ex.getParameterName(), "El par\u00e1metro es obligatorio.");
    return this.handleExceptionInternal((Exception) ex, response, new HttpHeaders(),
        HttpStatus.BAD_REQUEST, request);
  }

  protected ResponseEntity<Object> handleExceptionInternal(Exception ex, String codigo,
      String mensaje, HttpHeaders headers, HttpStatus status, WebRequest request) {
    ApiErrorResponse response = ApiErrorResponse.builder().codigo(codigo).mensaje(mensaje).build();
    return this.handleExceptionInternal(ex, response, headers, status, request);
  }

  @ExceptionHandler(value = {DataAccessResourceFailureException.class})
  protected ResponseEntity<Object> handleDataAccessResourceFailureException(
      DataAccessResourceFailureException ex, WebRequest request) {
    return this.handleExceptionInternal((Exception) ex, ErrorBD.ACCESO.getCodigo(),
        ErrorBD.INTEGRIDAD.getMensaje(), new HttpHeaders(), HttpStatus.SERVICE_UNAVAILABLE,
        request);
  }

  @ExceptionHandler(value = {DataIntegrityViolationException.class})
  protected ResponseEntity<Object> handleDataIntegrityViolationException(
      DataIntegrityViolationException ex, WebRequest request) {
    return this.handleExceptionInternal((Exception) ex, ErrorBD.INTEGRIDAD.getCodigo(),
        ErrorBD.INTEGRIDAD.getMensaje(), new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR,
        request);
  }

  protected ResponseEntity<Object> handleExceptionInternal(Exception ex, @Nullable Object body,
      HttpHeaders headers, HttpStatus status, WebRequest request) {
    log.error("Exception ::: {}", (Throwable) ex);
    if (HttpStatus.INTERNAL_SERVER_ERROR.equals((Object) status)) {
      request.setAttribute("javax.servlet.error.exception", (Object) ex, 0);
    }
    headers.setContentType(MediaType.APPLICATION_JSON);
    return new ResponseEntity(body, (MultiValueMap) headers, status);
  }
}

