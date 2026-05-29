import java.util.ArrayList;
import java.util.List;

class Curso {
    private int codigo;
    private String nombre;
    private int creditos;
    private Profesor profesor;
    private List<Estudiante> listaEstudiantes;

    public Curso(int codigo, String nombre, int creditos, Profesor profesor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.profesor = profesor;
        this.listaEstudiantes = new ArrayList<>();


        if (profesor != null) {
            profesor.agregarCurso(this);
        }
    }

    public void agregarEstudiante(Estudiante estudiante) {
        if (!listaEstudiantes.contains(estudiante)) {
            listaEstudiantes.add(estudiante);
        }
    }

    public int getCodigo() {
        return codigo; }
    public void setCodigo(int codigo) {
        this.codigo = codigo; }

    public String getNombre() {
        return nombre; }
    public void setNombre(String nombre) {
        this.nombre = nombre; }

    public int getCreditos() {
        return creditos; }
    public void setCreditos(int creditos) {
        this.creditos = creditos; }

    public Profesor getProfesor() {
        return profesor; }
    public void setProfesor(Profesor profesor) {
        this.profesor = profesor; }

    public List<Estudiante> getListaEstudiantes() {
        return listaEstudiantes; }

    @Override
    public String toString() {
        String profNombre = (profesor != null) ? profesor.getNombre() : "Sin asignar";
        return "Curso: " + nombre + " (Cód: " + codigo + "), Créditos: " + creditos +
                ", Profesor: " + profNombre + ", Estudiantes inscritos: " + listaEstudiantes.size();
    }
}
