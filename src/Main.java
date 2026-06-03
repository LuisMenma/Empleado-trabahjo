public class Main {
    public static void main(String[] args) {

        EmpleadoVendedor empleado2 = new EmpleadoVendedor("Menma",5000, 2000);
        EmpleadoRepartidor empleado3 = new EmpleadoRepartidor("Alata",4000,10 );

        System.out.println("Salario vendedor: " + empleado2.calcularSalario());
        System.out.println("Salario repartidor: " + empleado3.calcularSalario());
    }
}