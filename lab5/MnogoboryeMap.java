import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class MnogoboryeMap {
    private String put_k_failu;
    private Map<Integer, List<String>> tablitsa_ballov;

    public MnogoboryeMap(String put_k_failu) {
        if (put_k_failu == null || put_k_failu.isBlank()) {
            throw new IllegalArgumentException("Путь не пустой надо");
        }
        this.put_k_failu = put_k_failu;
        this.tablitsa_ballov = new TreeMap<>(Collections.reverseOrder());
    }

    public void zagruzit_iz_faila() {
        Path path = Path.of(put_k_failu);

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String pervaya_stroka = reader.readLine();
            if (pervaya_stroka == null || pervaya_stroka.isBlank()) {
                throw new IllegalArgumentException("Файл пустой, шо ты меня тут разводишь");
            }

            int kol_uchastnikov = Integer.parseInt(pervaya_stroka.trim());
            if (kol_uchastnikov <= 0 || kol_uchastnikov > 100) {
                throw new IllegalArgumentException("Количество участников должно быть от 1 до 100");
            }

            for (int i = 0; i < kol_uchastnikov; i++) {
                String stroka = reader.readLine();
                if (stroka == null) {
                    throw new IllegalArgumentException("В файле меньше строк, чем указано в первой строке");
                }

                String[] chasti = stroka.trim().split("\\s+");
                if (chasti.length != 6) {
                    throw new IllegalArgumentException("Неверный формат строки: " + stroka);
                }

                String familiya_imya = chasti[0] + " " + chasti[1];
                int summa = 0;

                for (int j = 2; j < 6; j++) {
                    int ball = Integer.parseInt(chasti[j]);
                    if (ball < 0 || ball > 10) {
                        throw new IllegalArgumentException("Балл должен быть от 0 до 10: " + ball);
                    }
                    summa += ball;
                }

                if (!tablitsa_ballov.containsKey(summa)) {
                    tablitsa_ballov.put(summa, new ArrayList<>());
                }
                tablitsa_ballov.get(summa).add(familiya_imya);
            }
        } 
        catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении файла: " + e.getMessage(), e);
        } 
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ошибка формата числа в файле: " + e.getMessage(), e);
        }
    }

    public List<String> poluchit_luchshih() {
        List<String> pobediteli = new ArrayList<>();

        for (Map.Entry<Integer, List<String>> zapis : tablitsa_ballov.entrySet()) {
            if (pobediteli.size() < 3) {
                pobediteli.addAll(zapis.getValue());
            } else {
                break;
            }
        }
        return pobediteli;
    }

    public Map<Integer, List<String>> get_tablitsa_ballov() {
        return tablitsa_ballov;
    }

    @Override
    public String toString() {
        return "Результаты из файла '" + put_k_failu + "': " + tablitsa_ballov;
    }
}
