public import java.util.List;

public class Main {
    public static void main(String[] args) {
        Apartment myApartment = new Apartment();

        // Ініціалізація та додавання приладів (п.2)
        myApartment.addAppliance(new KitchenAppliance("Мікрохвильова піч", 1200.0, 4.5));
        myApartment.addAppliance(new KitchenAppliance("Холодильник", 300.0, 1.2));
        myApartment.addAppliance(new EntertainmentAppliance("Телевізор", 150.0, 2.5));
        myApartment.addAppliance(new CleaningAppliance("Пилосос", 2000.0, 3.8));

        System.out.println("--- Список приладів у квартирі ---");
        myApartment.showAllAppliances();

        System.out.println("\n--- Увімкнення приладів ---");
        // Увімкнути деякі електроприлади в розетку
        myApartment.plugInByName("Холодильник");
        myApartment.plugInByName("Телевізор");

        // Підрахувати споживану потужність
        System.out.println("\nСумарна споживана потужність увімкнених приладів: " 
                           + myApartment.calculateTotalPower() + " Вт");

        System.out.println("\n--- Сортування приладів за потужністю ---");
        myApartment.sortAppliancesByPower();
        myApartment.showAllAppliances();

        System.out.println("\n--- Пошук за електромагнітним випромінюванням ---");
        // Обробка виключних ситуацій
        try {
            double searchMin = 2.0;
            double searchMax = 4.0;
            System.out.println("Шукаємо прилади в діапазоні випромінювання [" + searchMin + " - " + searchMax + "]");
            
            List<ElectricalAppliance> found = myApartment.findByRadiationRange(searchMin, searchMax);
            if (found.isEmpty()) {
                System.out.println("Приладів у цьому діапазоні не знайдено.");
            } else {
                for (ElectricalAppliance app : found) {
                    System.out.println("Знайдено: " + app);
                }
            }

            // Штучний виклик помилки для демонстрації обробки виключень
            System.out.println("\nСпроба пошуку з некоректними даними:");
            myApartment.findByRadiationRange(5.0, 1.0); 

        } catch (InvalidSearchParametersException e) {
            System.err.println("Помилка пошуку: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачена помилка: " + e.getMessage());
        }
    }
} {
    
}
