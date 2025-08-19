package pe.gob.mef.common.auditoria.data;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

@Embeddable
public class Auditoria implements Serializable {
  static final long serialVersionUID = -3281394734739387884L;
  @Column(name = "fecha_creacion", updatable = false)
  @CreatedDate
  protected LocalDateTime fechaCreacion;
  @Column(name = "usuario_creacion", updatable = false)
  @CreatedBy
  protected String usuarioCreacion;
  @LastModifiedDate
  @Column(name = "fecha_modificacion")
  protected LocalDateTime fechaModificacion;
  @LastModifiedBy
  @Column(name = "usuario_modificacion")
  protected String usuarioModificacion;

  public LocalDateTime getFechaCreacion() {
    return this.fechaCreacion;
  }

  public String getUsuarioCreacion() {
    return this.usuarioCreacion;
  }

  public LocalDateTime getFechaModificacion() {
    return this.fechaModificacion;
  }

  public String getUsuarioModificacion() {
    return this.usuarioModificacion;
  }
}

