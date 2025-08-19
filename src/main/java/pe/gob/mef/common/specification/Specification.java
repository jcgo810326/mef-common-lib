package pe.gob.mef.common.specification;

public interface Specification<T> {
  public boolean isSatisfiedBy(T var1);
}

