package pattern.factory;

public class Espresso extends Coffee{

    @Override
    void cook() {
        System.out.println("""
                Готовим эспрессо: \
                2 чайные ложки арабики мелкого помола;
                50 мл воды;
                сахар по вкусу""");
    }
}
