/**
 * Демонстрационный класс с указанием типа по умолчанию через аннотацию @Default.
 */
@Default(String.class)
public class DefaultDemo {
    @Default(Integer.class)
    private Object countField;

    private String plainField;
}
