import java.util.List;

public class Main {
    public static void main(String[] args) {
        Apartment myApartment = new Apartment();

        // Ініціалізація та додавання приладів
        myApartment.addAppliance(new KitchenAppliance("Мiкрохвильова пiч", 1200.0, 4.5));
        myApartment.addAppliance(new KitchenAppliance("Холодильник", 300.0, 1.2));
        myApartment.addAppliance(new EntertainmentAppliance("Телевiзор", 150.0, 2.5));
        myApartment.addAppliance(new CleaningAppliance("Пилосос", 2000.0, 3.8));

        System.out.println("Список приладiв у квартирi");
        myApartment.showAllAppliances();

        System.out.println("\nУвiмкнення приладiв");
        // Увімкнути деякі електроприлади в розетку
        myApartment.plugInByName("Холодильник");
        myApartment.plugInByName("Телевiзор");

        // Підрахувати споживану потужність
        System.out.println("\nСумарна споживана потужнiсть увiмкнених приладiв: " 
                           + myApartment.calculateTotalPower() + " Вт");

        System.out.println("\nСортування приладiв за потужнiстю");
        myApartment.sortAppliancesByPower();
        myApartment.showAllAppliances();

        System.out.println("\nПошук за електромагнiтним випромiнюванням");
        try {
            double searchMin = 2.0;
            double searchMax = 4.0;
            System.out.println("Шукаємо прилади в дiапазонi випромiнювання [" + searchMin + " - " + searchMax + "]");
            
            List<ElectricalAppliance> found = myApartment.findByRadiationRange(searchMin, searchMax);
            if (found.isEmpty()) {
                System.out.println("Приладiв у цьому дiапазонi не знайдено.");
            } else {
                for (ElectricalAppliance app : found) {
                    System.out.println("Знайдено: " + app);
                }
            }

        } catch (InvalidSearchParametersException e) {
            System.err.println("Помилка пошуку: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачена помилка: " + e.getMessage());
        }
    }
}
