/**
 * Абстрактний базовий клас, що описує загальний електроприлад.
 */
abstract class ElectricalAppliance implements Comparable<ElectricalAppliance> {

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
        System.out.println(name + " увiмкнено в розетку.");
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
        return String.format("%s [Потужнiсть: %.2f Вт, Випромiнювання: %.2f, Увiмкнено: %b]", 
                             name, power, emRadiation, isPluggedIn);
    }
}