package LLD.Head_First_Design_Patterns.Chapter_3;

public abstract class Beverage {
    String description = "Unknown Beverage";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}
