package pe.gob.mef.common.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import pe.gob.mef.common.security.enums.Claim;

public class SecurityUtil {
  
  
  public static Integer getUserId() {
    
    Jwt token = (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext()
        .getAuthentication()).getToken();
    return token.hasClaim(Claim.USERID.getNombre())
        ? Integer.valueOf(token.getClaimAsString(Claim.USERID.getNombre()))
        : null;

  }
  
  public static String getUserName() {
    
    Jwt token = (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext()
        .getAuthentication()).getToken();
    return token.hasClaim(Claim.USERNAME.getNombre())
        ? token.getClaimAsString(Claim.USERNAME.getNombre())
        : null;

  }
  
  public static String getEmail() {
    
    Jwt token = (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext()
        .getAuthentication()).getToken();
    return token.hasClaim(Claim.EMAIL.getNombre())
        ? token.getClaimAsString(Claim.EMAIL.getNombre())
        : null;

  }
  
  public static Integer getUnidadEjecutora() {
    return Integer.valueOf((String) ((Jwt) ((JwtAuthenticationToken) SecurityContextHolder
        .getContext().getAuthentication()).getToken()).getClaim(Claim.UNIDADEJECUTORA.getNombre()));
  }

  public static String getUsuario() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.USUARIO.getNombre())
        ? token.getClaimAsString(Claim.USUARIO.getNombre())
        : null;
  }

  public static Integer getFuncionEntidad() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.FUNCION_ENTIDAD.getNombre())
        ? Integer.valueOf(token.getClaimAsString(Claim.FUNCION_ENTIDAD.getNombre()))
        : null;
  }

  public static Integer getRol() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.ROL.getNombre())
        ? Integer.valueOf(token.getClaimAsString(Claim.ROL.getNombre()))
        : null;
  }

  public static String getRolNombre() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.ROL_NOMBRE.getNombre())
        ? token.getClaimAsString(Claim.ROL_NOMBRE.getNombre())
        : null;
  }

  public static String getRolDescripcion() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.ROL_DESCRIPCION.getNombre())
        ? token.getClaimAsString(Claim.ROL_DESCRIPCION.getNombre())
        : null;
  }

  public static Integer getTipoEntidad() {
    Jwt token =
        (Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication())
            .getToken();
    return token.hasClaim(Claim.TIPO_ENTIDAD.getNombre())
        ? Integer.valueOf(token.getClaimAsString(Claim.TIPO_ENTIDAD.getNombre()))
        : null;
  }

  private SecurityUtil() {}
}

