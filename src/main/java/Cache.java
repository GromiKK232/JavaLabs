import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для указания списка кешируемых областей класса.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Cache {

    /**
     * Получить массив названий кешируемых областей.
     *
     * @return массив строк (по умолчанию пустой массив)
     */
    String[] value() default {};
}
