public class Paciente {
    private String id_paciente;
    private String nombre_paciente;

    public Paciente(String id, String nombre, String telPac) {
        this.id_paciente = id;
        this.nombre_paciente = nombre;

    }

    public String getId() {
        return id_paciente;
    }

    public String getNombre() {
        return nombre_paciente;
    }


    public String toCSV(){
        return "ID: " + id_paciente + " | Paciente: " + nombre_paciente;
    }

}
