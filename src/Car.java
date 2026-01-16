/**
 * Clase Car que representa un coche con información básica como marca, modelo, año de fabricación y precio.
 *
 * Esta clase se utiliza como un modelo de datos y proporciona métodos de acceso para sus atributos, así como una descripción textual del coche.
 *
 * @author Jorge Caballero
 */
public class Car {
    /**
     * Marca del coche (Seat, Porsche, BMW).
     */
    private String make;

    /**
     * Modelo del coche (Ibiza, Cayenne, X5).
     */
    private String model;

    /**
     * Año de fabricación del coche.
     */
    private int year;

    /**
     * Precio del coche en euros.
     */
    private double price;

    /**
     * Constructor de la clase Car.
     *
     * @param make  Marca del coche
     * @param model Modelo del coche
     * @param year  Año de fabricación
     * @param price Precio del coche en dólares
     */

    public Car(String make, String model, int year, double price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Devuelve una descripción completa del coche.
     *
     * @return una cadena con la descripción del coche
     *
     * @example "The car is a 2025 Toyota Corolla priced at $26800.0"
     */
    public String carDescription() {
        return "The car is a " + year + " " + make + " " + model + " priced at $" + price;
    }

     /**
     * Cambia el método toString para devolver la descripción del coche.
     *
     * @return descripción del coche
     */
    @Override
    public String toString() {
        return carDescription();
    }

    /**
     * Método principal que crea un objeto Car y lo muestra por pantalla.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2025, 26800);
        System.out.println(car);
    }
}