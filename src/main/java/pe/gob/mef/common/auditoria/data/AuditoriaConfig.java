package pe.gob.mef.common.auditoria.data;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import pe.gob.mef.common.auditoria.data.AuditoriaAwareImpl;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider", modifyOnCreate = false)
public class AuditoriaConfig {
  @Bean
  AuditorAware<String> auditorProvider() {
    return new AuditoriaAwareImpl();
  }
}

