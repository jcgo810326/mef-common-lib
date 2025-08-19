package pe.gob.mef.common.data;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import java.util.function.Function;

public class QueryDslUtil {
  public static <T> BooleanExpression opcional(T valor, Function<T, BooleanExpression> expression) {
    return valor != null ? expression.apply(valor) : Expressions.TRUE;
  }

  private QueryDslUtil() {}
}

