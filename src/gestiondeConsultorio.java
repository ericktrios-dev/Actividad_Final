import java.util.ArrayList;
import java.io.*;

public class gestiondeConsultorio {


    // Listas dinámicas para almacenar la información en memoria
    private ArrayList<Doctor> listaDoctores = new ArrayList<>();
    private ArrayList<Paciente> listaPacientes = new ArrayList<>();
    private ArrayList<model.Cita> listaCitas = new ArrayList<>();


    public gestiondeConsultorio() {
        listaDoctores = new ArrayList<>();
        listaPacientes = new ArrayList<>();
        listaCitas = new ArrayList<>();
    }

    // Gestion de los Doctores
    public void registrarDoctor(Doctor nuevodoctor) {
        listaDoctores.add(nuevodoctor);

        guardarDoctores();

        System.out.println("¡Doctor registrado con éxito!");
    }

    public void mostrarDoctores() {
        if (listaDoctores.isEmpty()) {
            System.out.println("No hay doctores registrados.");
            return;
        }
        for (Doctor d : listaDoctores) {
            System.out.println(d);
        }
    }

    public Doctor buscarDoctorPorId(String id) {
        for (Doctor d : listaDoctores) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    // Gestion de los Pacientes

    private int contadorPacientes = 1;  // Gestion de oss Doctores

    public void registrarPaciente(String nombre, String telefono) {
        String idAutomatico = "PAC-" + contadorPacientes;
        Paciente nuevoPaciente = new Paciente(idAutomatico, nombre, telefono);
        listaPacientes.add(nuevoPaciente);
        contadorPacientes++;
        guardarPacientes();

        System.out.println("-> ID asignado automáticamente: " + idAutomatico);
        System.out.println("¡Paciente registrado con éxito!");

    }

    public void mostrarPacientes() {
        if (listaPacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        for (Paciente p : listaPacientes) {
            System.out.println(p);
        }
    }

    public Paciente buscarPacientePorId(String id) {
        for (Paciente p : listaPacientes) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // Métodos para Citas

    private int contadorCitas = 1;

    public <Cita> void agendarCita(String fecha, String hora, String motivo) {
        String idAutomatico = "CIT-" + contadorCitas;
        model.Cita nuevaCita = new model.Cita(idAutomatico, fecha, hora, motivo);
        listaCitas.add(nuevaCita);
        contadorCitas++;
        System.out.println("-> Sistema: ID generado automáticamente: " + idAutomatico);

    }

    public void mostrarCitas() {
        if (listaCitas.isEmpty()) {
            System.out.println("No hay citas programadas.");
            return;
        }
        System.out.println("\n--- LISTA DE CITAS AGENDADAS ---");
        for (model.Cita c : listaCitas) {
            System.out.println(c);
            System.out.println("--------------------------------");
        }
    }
    public void guardarDoctores() {
        String ARCHIVO_DOCTORES = "db/doctores.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_DOCTORES, true))) {

            for (Doctor d : listaDoctores) {
                pw.println(d.toCSV());
            }
            System.out.println("[INFO] Archivo de doctores actualizado en el disco duro.");

        } catch (IOException e) {
            System.out.println("Error al escribir archivo de doctores: " + e.getMessage());
        }

    }
    public void guardarPacientes() {
        String ARCHIVO_PACIENTES = "db/pacientes.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_PACIENTES, true))) {
            for (Paciente p : listaPacientes) {
                pw.println(p.toCSV());
            }
            System.out.println("[INFO] Archivo CSV de pacientes actualizado en el disco duro.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo de pacientes: " + e.getMessage());
        }
    }

}

