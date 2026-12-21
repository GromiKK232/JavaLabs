import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("ЗАДАНИЕ 1");
            System.out.print("Введите числитель: ");
            int chisl = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Введите знаменатель: ");
            int delitel = Integer.parseInt(scanner.nextLine().trim());

            DrobOper drob = new DrobCache(new Drob(chisl, delitel));
            System.out.println("Дробь: " + drob);
            System.out.println("1-й вызов: " + drob.get_znach()); 
            System.out.println("2-й вызов: " + drob.get_znach()); 

            System.out.print("Введите новый числитель: ");
            int novyi_chisl = Integer.parseInt(scanner.nextLine().trim());
            drob.set_chisl(novyi_chisl);
            System.out.println("После смены числителя (" + drob + "): " + drob.get_znach());

            System.out.println("\nЗАДАНИЕ 2");
            KotCount kot = new KotCount(new Kot("Снежка"));
            KotikiVxod.meows_care(kot, kot, kot);
            System.out.println("Кот мяукал " + kot.get_count_meow() + " раз");

            System.out.println("\nЗАДАНИЕ 3");
            SpisokSliyanie spisok = new SpisokSliyanie(List.of(1, 4, 8), List.of(2, 4, 10));
            System.out.println("До: " + spisok);
            spisok.vstavit_v_l1();
            System.out.println("После: " + spisok.get_spisok_l1());

            System.out.println("\nЗАДАНИЕ 4");
            MnogoboryeMap sport = new MnogoboryeMap("sport.txt");
            sport.zagruzit_iz_faila();
            System.out.println("Лучшие участники: " + sport.poluchit_luchshih());

            System.out.println("\nЗАДАНИЕ 5");
            BukvySet bukvy = new BukvySet("text.txt");
            System.out.println("Количество разных букв: " + bukvy.poschitat_bukvy());

            System.out.println("\nЗАДАНИЕ 6");
            OcheredPalindrom<Integer> ochered = new OcheredPalindrom<>(List.of(1, 2, 3));
            System.out.println("Очередь: " + ochered.postroit_ochered());

        } catch (NumberFormatException e) {
            System.out.println("нужно ввести целое число.");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
