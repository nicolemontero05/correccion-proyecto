package proyecto2;

public class PanelAuditorio {

    private Auditorio auditorio;

    public PanelAuditorio(Auditorio auditorio) {
        this.auditorio = auditorio;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            String lectura = JOptionPane.showInputDialog(
                    "AUDITORIO -> 1. Ver sesiones | 2. Reservar cupo | 3. Liberar cupo | "
                    + "4. Ver asistentes | 0. Volver  -  Digite una opción:");

            if (lectura == null) {
                opcion = 0;
            } else if (!auditorio.esNumero(lectura)) {
                JOptionPane.showMessageDialog(null, "Digite un número válido.");
            } else {
                opcion = Integer.parseInt(lectura);
                switch (opcion) {
                    case 1:
                        JOptionPane.showMessageDialog(null, auditorio.mostrarSesiones());
                        break;
                    case 2:
                        reservarCupo();
                        break;
                    case 3:
                        liberarCupo();
                        break;
                    case 4:
                        verAsistentes();
                        break;
                    case 0:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            }
        }
    }

    private void reservarCupo() {
        int sesion = pedirSesion();
        if (sesion == -1) {
            return;
        }
        String id = pedirId();
        if (id == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, auditorio.reservarCupo(sesion, id));
    }

    private void liberarCupo() {
        int sesion = pedirSesion();
        if (sesion == -1) {
            return;
        }
        String id = pedirId();
        if (id == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, auditorio.liberarCupo(sesion, id));
    }

    private void verAsistentes() {
        int sesion = pedirSesion();
        if (sesion == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, auditorio.listarAsistentes(sesion));
    }

    // devuelve -1 si cancelan, 0 si lo que digitaron no es un número
    private int pedirSesion() {
        String lectura = JOptionPane.showInputDialog("Digite la sesión (1. 10:00 a.m. | 2. 3:00 p.m.):");
        if (lectura == null) {
            return -1;
        }
        if (!auditorio.esNumero(lectura)) {
            return 0;
        }
        return Integer.parseInt(lectura);
    }

    private String pedirId() {
        String id = JOptionPane.showInputDialog("Digite la identificación del empleado:");
        if (id == null) {
            return null;
        }
        if (id.equals("")) {
            JOptionPane.showMessageDialog(null, "La identificación no puede estar vacía.");
            return null;
        }
        return id;
    }
}
