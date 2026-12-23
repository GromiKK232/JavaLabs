/**
 * Демонстрационный класс с методами, часть из которых отмечена аннотацией @Invoke.
 */
public class InvokeDemo {
    private boolean invokedFlag = false;

    /**
     * Первый метод для автоматического вызова.
     */
    @Invoke
    public void autoMethodOne() {
        invokedFlag = true;
        System.out.println("  Выполнен метод autoMethodOne() с аннотацией @Invoke.");
    }

    /**
     * Обычный метод без аннотации.
     */
    public void regularMethod() {
        System.out.println("  Обычный метод (не должен вызываться).");
    }

    /**
     * Второй метод с аннотацией @Invoke, возвращающий строку.
     *
     * @return строка подтверждения выполнения
     */
    @Invoke
    public String autoMethodTwo() {
        System.out.println("  Выполнен метод autoMethodTwo() с аннотацией @Invoke.");
        return "Результат работы autoMethodTwo";
    }

    /**
     * Проверить, был ли вызван метод с аннотацией @Invoke.
     *
     * @return true, если метод был выполнен
     */
    public boolean isInvokedFlag() {
        return invokedFlag;
    }
}
