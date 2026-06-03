public class EmpleadoRepartidor extends Empleado {

    private double zonasRepartidas;

    public EmpleadoRepartidor(String nombre, double salarioBase, double zonasRepartidas) {
        super(nombre, salarioBase);
        this.zonasRepartidas = zonasRepartidas;
    }


    @Override
    public double calcularSalario() {
        return salarioBase + (zonasRepartidas * 50);
    }
}
