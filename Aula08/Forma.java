public abstract class Forma {
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " | área: " + String.format("%.2f", calcularArea())
                + " | perímetro: " + String.format("%.2f", calcularPerimetro());
    }
}
