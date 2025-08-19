package pe.gob.mef.common.auditoria.data;

import java.util.Optional;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import pe.gob.mef.common.security.enums.Claim;

public class AuditoriaAwareImpl implements AuditorAware<String> {
  public Optional<String> getCurrentAuditor() {
    if (SecurityContextHolder.getContext().getAuthentication() == null || SecurityContextHolder
        .getContext().getAuthentication().getPrincipal() instanceof String) {
      return Optional.of("");
    }
    return Optional.of((String) ((Jwt) ((JwtAuthenticationToken) SecurityContextHolder.getContext()
        .getAuthentication()).getToken()).getClaim(Claim.USUARIO.getNombre()));
  }
}

