import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        gestiondeConsultorio gestor = new gestiondeConsultorio();
        Usuario adminUnico = new Usuario("admin", "1234");
        System.out.println("=== BIENVENIDO AL SISTEMA DEL CONSULTORIO ===");
        boolean accesoConcedido = false;
        int intentos = 3;

        while(!accesoConcedido && intentos > 0) {
            System.out.print("Usuario: ");
            String user = teclado.nextLine();
            System.out.print("Contraseña: ");
            String pass = teclado.nextLine();
            if (user.equals(adminUnico.getUsername()) && pass.equals(adminUnico.getContrasena())) {
                accesoConcedido = true;
                System.out.println("\n¡Acceso correcto! Bienvenido, " + user + ".");
            } else {
                --intentos;
                System.out.println("Credenciales incorrectas. Intentos restantes: " + intentos);
            }
        }

        if (!accesoConcedido) {
            System.out.println("Sistema bloqueado por seguridad.");
        } else {
            int opcion = 0;

            do {
                System.out.println("\n====== MENÚ DE OPCIONES ======");
                System.out.println("1. Registrar Doctor");
                System.out.println("2. Registrar Paciente");
                System.out.println("3. Agendar Cita");
                System.out.println("4. Ver Citas Agendadas");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                try {
                    opcion = Integer.parseInt(teclado.nextLine());
                } catch (NumberFormatException var15) {
                    opcion = 0;
                }

                switch (opcion) {
                    case 1:
                        System.out.print("\nIngrese ID del doctor: ");
                        String idDoc = teclado.nextLine();
                        System.out.print("Ingrese Nombre del doctor: ");
                        String nomDoc = teclado.nextLine();
                        System.out.print("Ingrese Especialidad: ");
                        String espDoc = teclado.nextLine();
                        gestor.registrarDoctor(new Doctor(idDoc, nomDoc, espDoc));
                        break;
                    case 2:
                        System.out.print("\n--- Registrar Neuvo Paciente --- ");
                        System.out.print("Ingrese Nombre del paciente: ");
                        String nomPac = teclado.nextLine().trim();
                        System.out.print("Ingrese Teléfono: ");
                        String telPac = teclado.nextLine().trim();
                        gestor.registrarPaciente(nomPac, telPac);
                        break;
                    case 3:
                        System.out.println("\n--- Agendar Nueva Cita ---");
                        System.out.print("Ingrese la Fecha de la cita (ej. 15/Oct/2026): ");
                        String fecha = teclado.nextLine().trim();
                        System.out.print("Ingrese la Hora de la cita (ej. 04:00 PM): ");
                        String hora = teclado.nextLine().trim();
                        System.out.print("Ingrese el Motivo de la cita (ej. Consulta general): ");
                        String motivo = teclado.nextLine().trim();
                        gestor.agendarCita(fecha, hora, motivo);
                        System.out.println("¡Cita agendada con éxito!");
                        break;
                    case 4:
                        gestor.mostrarCitas();
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema... ¡Buen día!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } while(opcion != 5);

            teclado.close();
        }
    }
}

