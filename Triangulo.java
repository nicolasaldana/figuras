public class Triangulo extends Figura {
    public double lado1;
    public double lado2;
    public double lado3;

    public Triangulo(String nombre, String color, double lado1, double lado2, double lado3) {
        super(nombre, color);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }
}
