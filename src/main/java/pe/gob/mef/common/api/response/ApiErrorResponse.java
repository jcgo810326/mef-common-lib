package pe.gob.mef.common.api.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ApiErrorResponse {
  private final String codigo;
  private final String mensaje;
  private List<ErrorValidacion> errores;

  public void agregarErrorValidacion(String campo, String mensaje) {
    if (Objects.isNull(this.errores)) {
      this.errores = new ArrayList<ErrorValidacion>();
    }
    this.errores.add(new ErrorValidacion(campo, mensaje));
  }

  ApiErrorResponse(String codigo, String mensaje, List<ErrorValidacion> errores) {
    this.codigo = codigo;
    this.mensaje = mensaje;
    this.errores = errores;
  }

  public static ApiErrorResponseBuilder builder() {
    return new ApiErrorResponseBuilder();
  }

  public String getCodigo() {
    return this.codigo;
  }

  public String getMensaje() {
    return this.mensaje;
  }

  public List<ErrorValidacion> getErrores() {
    return this.errores;
  }

  public void setErrores(List<ErrorValidacion> errores) {
    this.errores = errores;
  }

  public boolean equals(Object o) {
    if (o == this) {
      return true;
    }
    if (!(o instanceof ApiErrorResponse)) {
      return false;
    }
    ApiErrorResponse other = (ApiErrorResponse) o;
    if (!other.canEqual(this)) {
      return false;
    }
    String this$codigo = this.getCodigo();
    String other$codigo = other.getCodigo();
    if (this$codigo == null ? other$codigo != null : !this$codigo.equals(other$codigo)) {
      return false;
    }
    String this$mensaje = this.getMensaje();
    String other$mensaje = other.getMensaje();
    if (this$mensaje == null ? other$mensaje != null : !this$mensaje.equals(other$mensaje)) {
      return false;
    }
    List<ErrorValidacion> this$errores = this.getErrores();
    List<ErrorValidacion> other$errores = other.getErrores();
    return !(this$errores == null ? other$errores != null
        : !((Object) this$errores).equals(other$errores));
  }

  protected boolean canEqual(Object other) {
    return other instanceof ApiErrorResponse;
  }

  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    String $codigo = this.getCodigo();
    result = result * 59 + ($codigo == null ? 43 : $codigo.hashCode());
    String $mensaje = this.getMensaje();
    result = result * 59 + ($mensaje == null ? 43 : $mensaje.hashCode());
    List<ErrorValidacion> $errores = this.getErrores();
    result = result * 59 + ($errores == null ? 43 : ((Object) $errores).hashCode());
    return result;
  }

  public String toString() {
    return "ApiErrorResponse(codigo=" + this.getCodigo() + ", mensaje=" + this.getMensaje()
        + ", errores=" + this.getErrores() + ")";
  }

  private static class ErrorValidacion {
    private final String campo;
    private final String mensaje;

    public ErrorValidacion(String campo, String mensaje) {
      this.campo = campo;
      this.mensaje = mensaje;
    }

    public String getCampo() {
      return this.campo;
    }

    public String getMensaje() {
      return this.mensaje;
    }

    public boolean equals(Object o) {
      if (o == this) {
        return true;
      }
      if (!(o instanceof ErrorValidacion)) {
        return false;
      }
      ErrorValidacion other = (ErrorValidacion) o;
      if (!other.canEqual(this)) {
        return false;
      }
      String this$campo = this.getCampo();
      String other$campo = other.getCampo();
      if (this$campo == null ? other$campo != null : !this$campo.equals(other$campo)) {
        return false;
      }
      String this$mensaje = this.getMensaje();
      String other$mensaje = other.getMensaje();
      return !(this$mensaje == null ? other$mensaje != null : !this$mensaje.equals(other$mensaje));
    }

    protected boolean canEqual(Object other) {
      return other instanceof ErrorValidacion;
    }

    public int hashCode() {
      int PRIME = 59;
      int result = 1;
      String $campo = this.getCampo();
      result = result * 59 + ($campo == null ? 43 : $campo.hashCode());
      String $mensaje = this.getMensaje();
      result = result * 59 + ($mensaje == null ? 43 : $mensaje.hashCode());
      return result;
    }

    public String toString() {
      return "ApiErrorResponse.ErrorValidacion(campo=" + this.getCampo() + ", mensaje="
          + this.getMensaje() + ")";
    }
  }

  public static class ApiErrorResponseBuilder {
    private String codigo;
    private String mensaje;
    private List<ErrorValidacion> errores;

    ApiErrorResponseBuilder() {}

    public ApiErrorResponseBuilder codigo(String codigo) {
      this.codigo = codigo;
      return this;
    }

    public ApiErrorResponseBuilder mensaje(String mensaje) {
      this.mensaje = mensaje;
      return this;
    }

    public ApiErrorResponseBuilder errores(List<ErrorValidacion> errores) {
      this.errores = errores;
      return this;
    }

    public ApiErrorResponse build() {
      return new ApiErrorResponse(this.codigo, this.mensaje, this.errores);
    }

    public String toString() {
      return "ApiErrorResponse.ApiErrorResponseBuilder(codigo=" + this.codigo + ", mensaje="
          + this.mensaje + ", errores=" + this.errores + ")";
    }
  }
}

