import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Клас Квартира, що містить список електроприладів та керує ними.
 */
class Apartment {
    private List<ElectricalAppliance> appliances;

    public Apartment() {
        this.appliances = new ArrayList<>();
    }

    /**
     * Додати прилад до квартири.
     * @param appliance Об'єкт електроприладу.
     */
    public void addAppliance(ElectricalAppliance appliance) {
        if (appliance != null) {
            appliances.add(appliance);
        }
    }

    /**
     * Увімкнути конкретний прилад за його назвою.
     * @param name Назва приладу.
     */
    public void plugInByName(String name) {
        for (ElectricalAppliance app : appliances) {
            if (app.getName().equalsIgnoreCase(name)) {
                app.plugIn();
                return;
            }
        }
        System.out.println("Прилад з назвою " + name + " не знайдено.");
    }

    /**
     * Підрахувати загальну споживану потужність увімкнених приладів.
     * @return Сумарна потужність (Вт).
     */
    public double calculateTotalPower() {
        double totalPower = 0;
        for (ElectricalAppliance app : appliances) {
            if (app.isPluggedIn()) {
                totalPower += app.getPower();
            }
        }
        return totalPower;
    }

    /**
     * Провести сортування приладів у квартирі на основі потужності.
     */
    public void sortAppliancesByPower() {
        Collections.sort(appliances);
        System.out.println("Прилади вiдсортовано за потужнiстю.");
    }

    /**
     * Знайти прилад, що відповідає заданому діапазону електромагнітного випромінювання.
     * @param min Мінімальне значення випромінювання.
     * @param max Максимальне значення випромінювання.
     * @return Список приладів, що відповідають критеріям.
     * @throws InvalidSearchParametersException Якщо min > max або значення від'ємні.
     */
    public List<ElectricalAppliance> findByRadiationRange(double min, double max) throws InvalidSearchParametersException {
        if (min < 0 || max < 0 || min > max) {
            throw new InvalidSearchParametersException("Некоректно заданий дiапазон: [" + min + " - " + max + "]");
        }

        List<ElectricalAppliance> result = new ArrayList<>();
        for (ElectricalAppliance app : appliances) {
            if (app.getEmRadiation() >= min && app.getEmRadiation() <= max) {
                result.add(app);
            }
        }
        return result;
    }

    /**
     * Вивести всі прилади на екран.
     */
    public void showAllAppliances() {
        for (ElectricalAppliance app : appliances) {
            System.out.println(app);
        }
    }
}