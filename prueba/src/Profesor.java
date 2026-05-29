import java.util.ArrayList;
import java.util.List;

class Profesor extends Persona {
    private String departamento;
    private double salario;
    private String estado;
    private List<Curso> listaCursos;

    public Profesor(String nombre, int edad, String departamento, double salario, String estado) {
        super(nombre, edad);
        this.departamento = departamento;
        this.salario = salario;
        this.estado = estado;
        this.listaCursos = new ArrayList<>();
    }

    public void agregarCurso(Curso curso) {
        if (!listaCursos.contains(curso)) {
            listaCursos.add(curso);
        }
    }

    public String getDepartamento() {
        return departamento; }

    public void setDepartamento(String departamento) {
        this.departamento = departamento; }

    public double getSalario() {
        return salario; }

    public void setSalario(double salario) {
        this.salario = salario; }

    public String getEstado() {
        return estado; }

    public void setEstado(String estado) {
        this.estado = estado; }

    public List<Curso> getListaCursos() {
        return listaCursos; }

    @Override
    public String toString() {
        StringBuilder info = new StringBuilder(super.toString() + ", Departamento: " +
                departamento + ", Salario: " + salario + ", Estado: " + estado + "\nCursos: ");
        if (listaCursos.isEmpty()) {
            info.append("Ninguno");
        } else {
            for (Curso c : listaCursos) {
                info.append(c.getNombre()).append(" ");
            }
        }
        return info.toString();
    }
}
