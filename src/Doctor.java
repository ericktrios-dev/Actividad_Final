public class Doctor {
    private String id_doc;
    private String doc_nom;
    private String especialidad;

    public Doctor(String id, String nombre, String especialidad) {
        this.id_doc = id;
        this.doc_nom = nombre;
        this.especialidad = especialidad;
    }

    public String getId() {
        return this.id_doc;
    }

    public String getNombre() {
        return this.doc_nom;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public String toCSV() {
        return this.id_doc + "," + this.doc_nom + "," + this.especialidad;
    }

    public String toString() {
        return "ID: " + this.id_doc + " | Dr(a). " + this.doc_nom + " (" + this.especialidad + ")";
    }
}

