public class Gerente extends Empleado{
    private Double BonoFijo;
    private int EmpleadosCargo;
    private Double SalarioTotal;
    private Double Bono2;
    //constructor vacío


    public Gerente() {
    }
    //constructor


    public Gerente(int ID, String nombre, Double salarioBase, Double bonoFijo, int empleadosCargo, Double salarioTotal, Double bono2) {
        super(ID, nombre, salarioBase);
        BonoFijo = bonoFijo;
        EmpleadosCargo = empleadosCargo;
        SalarioTotal = salarioTotal;
        Bono2 = bono2;
    }

    public Double getBonoFijo() {
        return BonoFijo;
    }

    public void setBonoFijo(Double bonoFijo) {
        BonoFijo = bonoFijo;
    }

    public int getEmpleadosCargo() {
        return EmpleadosCargo;
    }

    public void setEmpleadosCargo(int empleadosCargo) {
        EmpleadosCargo = empleadosCargo;
    }

    public Double getSalarioTotal() {
        return SalarioTotal;
    }

    public void setSalarioTotal(Double salarioTotal) {
        SalarioTotal = salarioTotal;
    }

    public Double getBono2() {
        return Bono2;
    }

    public void setBono2(Double bono2) {
        Bono2 = bono2;
    }
    public String calcularincentivoliderazgo(){
        if (EmpleadosCargo>10 ){
            Bono2 = SalarioBase * 0.5;
            return "5% del salario base: " + Bono2 ;
        } else {
            return "0";
        }
    }
    @Override
public String CalcularSalario () {
        SalarioTotal = SalarioBase + BonoFijo + Bono2;
        return "Su salario total es de: "+ SalarioTotal ;
}
    public  String Info () {
        return "Gerente: \n " + "\nNombre: "+ nombre + "\nID: " + ID + "\nSalarioBase: " +SalarioBase
                + "Empleados a cargo: " + EmpleadosCargo + "\nBono fijo: " + BonoFijo+ "\nBono: " + Bono2 + "\nSalario Final: " +SalarioTotal ;
    }

}
