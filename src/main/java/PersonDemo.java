/**
 * Демонстрационный класс для проверки формирования строкового представления по аннотации @ToString.
 */
@ToString
public class PersonDemo {
    @ToString(Mode.YES)
    private String name;

    private int age;

    @ToString(Mode.NO)
    private String secretPassword;

    /**
     * Создать экземпляр демонстрационного класса с заданными полями.
     *
     * @param name имя пользователя
     * @param age возраст пользователя
     * @param secretPassword секретный пароль (исключается из вывода)
     */
    public PersonDemo(String name, int age, String secretPassword) {
        this.name = name;
        this.age = age;
        this.secretPassword = secretPassword;
    }
}
