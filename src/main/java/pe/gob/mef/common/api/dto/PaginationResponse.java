package pe.gob.mef.common.api.dto;

public class PaginationResponse {
  private boolean first;
  private boolean last;
  private Integer totalPages;
  private Long totalElements;
  private Integer pageSize;
  private Integer page;

  public static PaginationResponseBuilder builder() {
    return new PaginationResponseBuilder();
  }

  public PaginationResponse(boolean first, boolean last, Integer totalPages, Long totalElements,
      Integer pageSize, Integer page) {
    this.first = first;
    this.last = last;
    this.totalPages = totalPages;
    this.totalElements = totalElements;
    this.pageSize = pageSize;
    this.page = page;
  }

  public boolean isFirst() {
    return this.first;
  }

  public boolean isLast() {
    return this.last;
  }

  public Integer getTotalPages() {
    return this.totalPages;
  }

  public Long getTotalElements() {
    return this.totalElements;
  }

  public Integer getPageSize() {
    return this.pageSize;
  }

  public Integer getPage() {
    return this.page;
  }

  public void setFirst(boolean first) {
    this.first = first;
  }

  public void setLast(boolean last) {
    this.last = last;
  }

  public void setTotalPages(Integer totalPages) {
    this.totalPages = totalPages;
  }

  public void setTotalElements(Long totalElements) {
    this.totalElements = totalElements;
  }

  public void setPageSize(Integer pageSize) {
    this.pageSize = pageSize;
  }

  public void setPage(Integer page) {
    this.page = page;
  }

  public static class PaginationResponseBuilder {
    private boolean first;
    private boolean last;
    private Integer totalPages;
    private Long totalElements;
    private Integer pageSize;
    private Integer page;

    PaginationResponseBuilder() {}

    public PaginationResponseBuilder first(boolean first) {
      this.first = first;
      return this;
    }

    public PaginationResponseBuilder last(boolean last) {
      this.last = last;
      return this;
    }

    public PaginationResponseBuilder totalPages(Integer totalPages) {
      this.totalPages = totalPages;
      return this;
    }

    public PaginationResponseBuilder totalElements(Long totalElements) {
      this.totalElements = totalElements;
      return this;
    }

    public PaginationResponseBuilder pageSize(Integer pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    public PaginationResponseBuilder page(Integer page) {
      this.page = page;
      return this;
    }

    public PaginationResponse build() {
      return new PaginationResponse(this.first, this.last, this.totalPages, this.totalElements,
          this.pageSize, this.page);
    }

    public String toString() {
      return "PaginationResponse.PaginationResponseBuilder(first=" + this.first + ", last="
          + this.last + ", totalPages=" + this.totalPages + ", totalElements=" + this.totalElements
          + ", pageSize=" + this.pageSize + ", page=" + this.page + ")";
    }
  }
}

