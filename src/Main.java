import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Empleado> lstEmpleado = new ArrayList<>();

        while (true) {
            System.out.println("\n === SISTEMA DE NÓMINA TECHMARKET ===");
            System.out.println("1. Registrar Vendedor\n");
            System.out.println("2. Registrar gerente\n");
            System.out.println("3. Listar empleados\n");
            System.out.println("4. Calcular nómina total\n");
            System.out.println("5. Mostrar empleado con mayor salario\n");
            System.out.println("6. Calcular salario promedio\n");
            System.out.println("7. Buscar empleado por ID\n");
            System.out.println("8. Mostrar cantidad de Vendedores y Gerentes\n");
            System.out.println("9.salir\n");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();
            switch(opcion) {
                case "1":

                    System.out.println("Ingrese el ID del vendedor: ");
                    int ID = scanner.nextInt();
                    System.out.println("Ingrese el nombre del vendedor: ");
                    String nombre = scanner.next();
                    System.out.println("Ingrese el Salario Base del vendedor: ");
                    Double SalarioBase = scanner.nextDouble();
                    System.out.println("Ingrese las ventas mensuales del vendedor: ");
                    Double VentasMensuales = scanner.nextDouble();
                    System.out.println("Ingrese el porcentaje de comisión del vendedor: ");
                    Double PorcentajeComision = scanner.nextDouble();
                    Vendedor vendedor = new Vendedor(ID, nombre, SalarioBase, VentasMensuales, PorcentajeComision);

                    // Calcular datos y mostrar resultados
                    System.out.println("\n--- Resultados ---");
                    System.out.println(vendedor.calcularBonificacionPorMeta());
                    System.out.println(vendedor.CalcularSalario());
                    System.out.println(vendedor.Info());
            }
        }



    }
}