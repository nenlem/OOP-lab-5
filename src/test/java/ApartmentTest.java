import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApartmentTest {

    private Apartment apartment;
    private ElectricalAppliance tv;
    private ElectricalAppliance fridge;
    private ElectricalAppliance vacuum;

    /**
     * Цей метод виконується перед кожним тестом.
     * Він ініціалізує початковий стан квартири та приладів.
     */
    @BeforeEach
    void setUp() {
        apartment = new Apartment();
        
        tv = new EntertainmentAppliance("Телевізор", 150.0, 2.5);
        fridge = new KitchenAppliance("Холодильник", 300.0, 1.2);
        vacuum = new CleaningAppliance("Пилосос", 2000.0, 3.8);

        apartment.addAppliance(tv);
        apartment.addAppliance(fridge);
        apartment.addAppliance(vacuum);
    }

    @Test
    void testApplianceInitialState() {
        assertFalse(tv.isPluggedIn(), "Прилад не повинен бути увімкненим за замовчуванням");
        assertEquals("Телевізор", tv.getName());
        assertEquals(150.0, tv.getPower());
        assertEquals(2.5, tv.getEmRadiation());
    }

    @Test
    void testPlugInAndUnplugAppliance() {
        tv.plugIn();
        assertTrue(tv.isPluggedIn(), "Прилад повинен бути увімкненим після виклику plugIn()");
        
        tv.unplug();
        assertFalse(tv.isPluggedIn(), "Прилад повинен бути вимкненим після виклику unplug()");
    }

    @Test
    void testPlugInByName() {
        apartment.plugInByName("Холодильник");
        
        assertTrue(fridge.isPluggedIn(), "Холодильник має бути увімкнений");
        assertFalse(tv.isPluggedIn(), "Телевізор має залишитись вимкненим");
    }

    @Test
    void testCalculateTotalPower() {
        // Увімкнемо два прилади
        apartment.plugInByName("Холодильник"); // 300 Вт
        apartment.plugInByName("Телевізор");   // 150 Вт
        
        double expectedPower = 450.0;
        double actualPower = apartment.calculateTotalPower();
        
        assertEquals(expectedPower, actualPower, "Сумарна потужність розрахована неправильно");
    }

    @Test
    void testCalculateTotalPowerWhenAllUnplugged() {
        double actualPower = apartment.calculateTotalPower();
        assertEquals(0.0, actualPower, "Якщо нічого не увімкнено, потужність має бути 0");
    }

    @Test
    void testSortAppliancesByPower() throws InvalidSearchParametersException {
        // Сортуємо прилади
        apartment.sortAppliancesByPower();
        
        // Щоб перевірити порядок, знайдемо всі прилади (від 0 до 100 випромінювання)
        List<ElectricalAppliance> sortedList = apartment.findByRadiationRange(0, 100);
        
        assertEquals("Телевізор", sortedList.get(0).getName(), "Першим має бути найменш потужний прилад (150 Вт)");
        assertEquals("Холодильник", sortedList.get(1).getName(), "Другим має бути Холодильник (300 Вт)");
        assertEquals("Пилосос", sortedList.get(2).getName(), "Останнім має бути Пилосос (2000 Вт)");
    }

    @Test
    void testFindByRadiationRangeValid() throws InvalidSearchParametersException {
        // Шукаємо прилади з випромінюванням від 2.0 до 3.0 (тут тільки Телевізор - 2.5)
        List<ElectricalAppliance> found = apartment.findByRadiationRange(2.0, 3.0);
        
        assertEquals(1, found.size(), "Повинен знайтися лише 1 прилад");
        assertEquals("Телевізор", found.get(0).getName());
    }

    @Test
    void testFindByRadiationRangeNotFound() throws InvalidSearchParametersException {
        // Шукаємо діапазон, де немає приладів
        List<ElectricalAppliance> found = apartment.findByRadiationRange(10.0, 20.0);
        
        assertTrue(found.isEmpty(), "Список має бути порожнім, якщо приладів не знайдено");
    }

    @Test
    void testFindByRadiationRangeThrowsException() {
        // Перевірка того, що метод генерує виключення, якщо min > max
        InvalidSearchParametersException exception = assertThrows(
                InvalidSearchParametersException.class, 
                () -> apartment.findByRadiationRange(5.0, 1.0)
        );
        
        assertTrue(exception.getMessage().contains("Некоректно заданий діапазон"));
        
        // Перевірка на від'ємні значення
        assertThrows(
                InvalidSearchParametersException.class, 
                () -> apartment.findByRadiationRange(-1.0, 5.0)
        );
    }
} {
    
}
