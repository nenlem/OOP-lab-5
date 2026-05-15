/**
 * Абстрактний базовий клас, що описує загальний електроприлад.
 */
abstract class ElectricalAppliance implements Comparable<ElectricalAppliance> {
    
    // --- Вкладені класи виключень ---

    /**
     * Базовий вкладений клас для виключень, пов'язаних з приладами.
     */
    public static class ApplianceException extends Exception {
        public ApplianceException(String message) {
            super(message);
        }
    }

    /**
     * Вкладене виключення для некоректних параметрів пошуку.
     */
    public static class InvalidSearchParametersException extends ApplianceException {
        public InvalidSearchParametersException(String message) {
            super(message);
        }
    }

    // --- Основні поля та методи приладу ---

    private String name;
    private double power; 
    private double emRadiation; 
    private boolean isPluggedIn;

    public ElectricalAppliance(String name, double power, double emRadiation) {
        this.name = name;
        this.power = power;
        this.emRadiation = emRadiation;
        this.isPluggedIn = false;
    }

    public String getName() { return name; }
    public double getPower() { return power; }
    public double getEmRadiation() { return emRadiation; }
    public boolean isPluggedIn() { return isPluggedIn; }

    public void plugIn() {
        this.isPluggedIn = true;
        System.out.println(name + " увімкнено в розетку.");
    }

    public void unplug() {
        this.isPluggedIn = false;
        System.out.println(name + " вимкнено з розетки.");
    }

    @Override
    public int compareTo(ElectricalAppliance other) {
        return Double.compare(this.power, other.power);
    }

    @Override
    public String toString() {
        return String.format("%s [Потужність: %.2f Вт, Випромінювання: %.2f, Увімкнено: %b]", 
                             name, power, emRadiation, isPluggedIn);
    }
}