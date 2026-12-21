public class Kot implements Maukaet {
    private String name;

    public Kot(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("надо назвать котика");
        }
        this.name = name;
    }

    public String get_name() {
        return name;
    }

    @Override
    public void meow() {
        System.out.println(name + ": мяу!");
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
