package MetodosRetorno;

public class Main {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Luis", 500);

        emp.mostrarSalario();

        double bono = emp.calcularBono();
        System.out.println("Bono: " + bono);

        System.out.println("Salario total: " + emp.calcularSalarioTotal());

        if (emp.aplicaDescuento()) {
            System.out.println("Aplica descuento");
        } else {
            System.out.println("No aplica descuento");
        }
    }
}