package pattern.factory;

public class Americano extends Coffee{
    @Override
    void cook() {
        System.out.println("""
                Готовим американо: \
                2 чайные ложки арабики мелкого помола;
                50 мл воды;
                сахар по вкусу
                добавляем 100 мл горячей воды""");
    }
}
