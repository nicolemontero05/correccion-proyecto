package proyecto2;

public class Auditorio {

    private int capacidad = 50;                                   // máximo de personas por sesión
    private String[][] asistentes = new String[2][capacidad];     // IDs de los empleados de cada sesión
    private int[] cantidad = new int[2];                          // cuántos hay en cada sesión
    private String[] horarios = {"10:00 a.m.", "3:00 p.m."};
    private RegistroReservas registro;
    private GestorEmpleados gestorEmpleados;

    public Auditorio(RegistroReservas registro, GestorEmpleados gestorEmpleados) {
        this.registro = registro;
        this.gestorEmpleados = gestorEmpleados;
    }

    public boolean esNumero(String texto) {
        if (texto == null || texto.length() == 0 || texto.length() > 3) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private boolean sesionValida(int sesion) {
        return sesion >= 1 && sesion <= horarios.length;
    }

    // devuelve la posición del ID dentro de la sesión, o -1 si no está
    private int buscarAsistente(int sesion, String id) {
        for (int i = 0; i < cantidad[sesion - 1]; i++) {
            if (asistentes[sesion - 1][i].equals(id)) {
                return i;
            }
        }
        return -1;
    }

    public String reservarCupo(int sesion, String id) {
        if (!sesionValida(sesion)) {
            return "La sesión " + sesion + " no existe. Hay sesiones de la 1 a la " + horarios.length + ".";
        }
        String nombre = gestorEmpleados.buscarNombre(id);
        if (nombre == null) {
            return "No existe un empleado con la identificación " + id + ".";
        }
        if (cantidad[sesion - 1] >= capacidad) {
            return "La sesión de las " + horarios[sesion - 1] + " está llena (máximo " + capacidad + " personas).";
        }
        if (buscarAsistente(sesion, id) != -1) {
            return nombre + " ya tiene un cupo en la sesión de las " + horarios[sesion - 1] + ".";
        }
        asistentes[sesion - 1][cantidad[sesion - 1]] = id;
        cantidad[sesion - 1]++;
        registro.agregarReserva(new Reserva(nombre, "Auditorio sesión", sesion));
        return "Cupo reservado para " + nombre + " en la sesión de las " + horarios[sesion - 1] + ".";
    }

    public String liberarCupo(int sesion, String id) {
        if (!sesionValida(sesion)) {
            return "La sesión " + sesion + " no existe. Hay sesiones de la 1 a la " + horarios.length + ".";
        }
        int pos = buscarAsistente(sesion, id);
        if (pos == -1) {
            return "Ese empleado no tiene cupo en la sesión de las " + horarios[sesion - 1] + ".";
        }
        // se corren los demás una posición a la izquierda para no dejar un hueco
        for (int i = pos; i < cantidad[sesion - 1] - 1; i++) {
            asistentes[sesion - 1][i] = asistentes[sesion - 1][i + 1];
        }
        cantidad[sesion - 1]--;
        asistentes[sesion - 1][cantidad[sesion - 1]] = null;
        return "Cupo liberado en la sesión de las " + horarios[sesion - 1] + ".";
    }

    public String mostrarSesiones() {
        String texto = "AUDITORIO (capacidad " + capacidad + " personas por sesión)\n";
        for (int i = 0; i < horarios.length; i++) {
            texto += (i + 1) + ". Sesión de las " + horarios[i] + ": " + cantidad[i] + " ocupados, "
                    + (capacidad - cantidad[i]) + " disponibles\n";
        }
        return texto;
    }

    public String listarAsistentes(int sesion) {
        if (!sesionValida(sesion)) {
            return "La sesión " + sesion + " no existe. Hay sesiones de la 1 a la " + horarios.length + ".";
        }
        if (cantidad[sesion - 1] == 0) {
            return "La sesión de las " + horarios[sesion - 1] + " no tiene asistentes.";
        }
        String texto = "ASISTENTES - sesión de las " + horarios[sesion - 1] + "\n";
        for (int i = 0; i < cantidad[sesion - 1]; i++) {
            texto += (i + 1) + ". " + gestorEmpleados.buscarNombre(asistentes[sesion - 1][i]) + "\n";
        }
        return texto;
    }
}
