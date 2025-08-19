package pe.gob.mef.common.specification;

public class AndSpecification<T> extends CompositeSpecification<T> {
  private final Specification<T> left;
  private final Specification<T> right;

  public AndSpecification(Specification<T> pLeft, Specification<T> pRight) {
    this.left = pLeft;
    this.right = pRight;
  }

  @Override
  public boolean isSatisfiedBy(T t) {
    return this.left.isSatisfiedBy(t) && this.right.isSatisfiedBy(t);
  }
}

