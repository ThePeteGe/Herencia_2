

public class Vendedor extends Empleado {
    private double ventasMensuales;
    private double porcentajeComision;
    private double bono;
    private double salarioTotal;

    // Constructor completo
    public Vendedor(int ID, String nombre, double salarioBase,
                    double ventasMensuales, double porcentajeComision,
                    double bono, double salarioTotal) {
        super(ID, nombre, salarioBase);
        this.ventasMensuales = ventasMensuales;
        this.porcentajeComision = porcentajeComision;
        this.bono = bono;
        this.salarioTotal = salarioTotal;
    }

    // Constructor conveniente
    public Vendedor(int ID, String nombre, double salarioBase,
                    double ventasMensuales, double porcentajeComision) {
        this(ID, nombre, salarioBase, ventasMensuales, porcentajeComision, 0.0, 0.0);
    }

    public double getVentasMensuales() { return ventasMensuales; }
    public void setVentasMensuales(double ventasMensuales) { this.ventasMensuales = ventasMensuales; }
    public double getPorcentajeComision() { return porcentajeComision; }
    public void setPorcentajeComision(double porcentajeComision) { this.porcentajeComision = porcentajeComision; }

    public String calcularBonificacionPorMeta() {
        if (ventasMensuales >= 5000000) {
            bono = ventasMensuales * 0.10;
            return "Haz obtenido un bono adicional del 10% de las ventas mensuales " + bono;
        }
        return "0";
    }

    @Override
    public String CalcularSalario() {
        salarioTotal = SalarioBase + (ventasMensuales * porcentajeComision) + bono;
        return "Su salario total es de: " + salarioTotal;
    }

    @Override
    public String Info() {
        return "Vendedor: \n " + "\nNombre: " + nombre + "\nID: " + ID + "\nSalarioBase: " + SalarioBase
                + "\nVentas: " + ventasMensuales + "\nComisión: " + porcentajeComision
                + "\nBono: " + bono + "\nSalario Final: " + salarioTotal;
    }
}
