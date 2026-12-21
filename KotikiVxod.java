public class KotikiVxod {
    private String opisanie;

    public KotikiVxod() {
        this.opisanie = "прием мяукающих";
    }

    public static void meows_care(Maukaet... m_list) {
        for (Maukaet m : m_list) {
            if (m != null) {
                m.meow();
            }
        }
    }

    @Override
    public String toString() {
        return opisanie;
    }
}
