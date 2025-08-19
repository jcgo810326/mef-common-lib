package pe.gob.mef.common.api.mapper;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import pe.gob.mef.common.api.dto.PaginationResponse;

@Component
@PaginationQualifier
public class PaginationFactory {
  @PaginationConverter
  public PaginationResponse mapToPagination(Page<?> p) {
    return PaginationResponse.builder().first(p.isFirst()).last(p.isLast()).page(p.getNumber())
        .pageSize(p.getSize()).totalElements(p.getTotalElements()).totalPages(p.getTotalPages())
        .build();
  }
}

