public class Empleado {
    protected int ID;
    protected String nombre;
    protected Double SalarioBase;

    public Empleado() {
    }

    public Empleado(int ID, String nombre, Double salarioBase) {
        this.ID = ID;
        this.nombre = nombre;
        SalarioBase = salarioBase;
    }

    public int getID() {
        return ID;
    }

    public void setID(int   ID) {
        this.ID = ID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getSalarioBase() {
        return SalarioBase;
    }

    public void setSalarioBase(Double salarioBase) {
        SalarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "ID='" + ID + '\'' +
                ", nombre='" + nombre + '\'' +
                ", SalarioBase=" + SalarioBase +
                '}';
    }

    public String CalcularSalario (){
        return "Salario: " + SalarioBase;
    }
    public String Info () {
        return "Empleado: " + nombre + "Con id: " + ID + "\n Salario: " + SalarioBase;
    }
}
