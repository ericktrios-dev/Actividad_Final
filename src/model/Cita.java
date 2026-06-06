package model;

public class Cita {
    private String idCita;
    private String fecha;
    private String hora;
    private String motivo;

    public Cita(String idCita, String fecha, String hora, String motivo) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public String getIdCita() { return idCita; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getMotivo() { return motivo; }


    public String toCSV() {
        return idCita + "," + fecha + "," + hora + "," + motivo;
    }

    @Override
    public String toString() {
        return "CITA ID: " + idCita +
                "\n  -> Fecha: " + fecha + " | Hora: " + hora +
                "\n  -> Motivo: " + motivo;
    }
}

