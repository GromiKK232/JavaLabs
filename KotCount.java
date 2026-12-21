public class KotCount implements Maukaet {
    private final Maukaet orig_kot;
    private int count_meow;

    public KotCount(Maukaet orig_kot) {
        if (orig_kot == null) {
            throw new IllegalArgumentException("Незя null");
        }
        this.orig_kot = orig_kot;
        this.count_meow = 0;
    }

    @Override
    public void meow() {
        orig_kot.meow();
        count_meow++;
    }

    public int get_count_meow() {
        return count_meow;
    }

    @Override
    public String toString() {
        return orig_kot.toString() + " (мяукал: " + count_meow + " раз)";
    }
}
