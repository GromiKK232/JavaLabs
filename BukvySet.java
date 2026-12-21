import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class BukvySet {
    private String put_k_failu;
    private Set<Character> unikalnye_bukvy;

    public BukvySet(String put_k_failu) {
        if (put_k_failu == null || put_k_failu.isBlank()) {
            throw new IllegalArgumentException("Путь к файлу не может быть пустым");
        }
        this.put_k_failu = put_k_failu;
        this.unikalnye_bukvy = new HashSet<>();
    }

    // Чтение файла и сбор всех уникальных букв
    public int poschitat_bukvy() {
        unikalnye_bukvy.clear();
        Path path = Path.of(put_k_failu);

        try {
            String tekst = Files.readString(path);
            if (tekst.isBlank()) {
                throw new IllegalArgumentException("Файл с текстом пустой");
            }

            for (int i = 0; i < tekst.length(); i++) {
                char simvol = Character.toLowerCase(tekst.charAt(i));
                // Проверяем, что это именно буква (игнорируем пробелы, знаки и цифры)
                if (Character.isLetter(simvol)) {
                    unikalnye_bukvy.add(simvol);
                }
            }
            return unikalnye_bukvy.size();

        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении файла: " + e.getMessage(), e);
        }
    }

    public Set<Character> get_unikalnye_bukvy() {
        return unikalnye_bukvy;
    }

    @Override
    public String toString() {
        return "Файл: '" + put_k_failu + "', найдено разных букв: " + unikalnye_bukvy.size() + " " + unikalnye_bukvy;
    }
}
