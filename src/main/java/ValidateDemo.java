/**
 * Демонстрационный класс с указанием списка типов для валидации через аннотацию @Validate.
 */
@Validate({String.class, Integer.class, Double.class})
public class ValidateDemo {
    private String title;
    private int code;
}
