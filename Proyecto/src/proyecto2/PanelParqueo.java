package proyecto2;

import javax.swing.JOptionPane;


public class PanelParqueo {

    private Parqueo parqueo;

    public PanelParqueo(Parqueo parqueo) {
        this.parqueo = parqueo;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            String lectura = JOptionPane.showInputDialog(
                    "PARQUEO -> 1. Ver parqueo | 2. Ocupar espacio | 3. Liberar espacio | "
                    + "4. Consultar espacio | 0. Volver  -  Digite una opción:");

            if (lectura == null) {
                opcion = 0;
            } else if (!parqueo.esNumero(lectura)) {
                JOptionPane.showMessageDialog(null, "Digite un número válido.");
            } else {
                opcion = Integer.parseInt(lectura);
                switch (opcion) {
                    case 1:
                        JOptionPane.showMessageDialog(null, parqueo.mostrarParqueo());
                        break;
                    case 2:
                        ocuparEspacio();
                        break;
                    case 3:
                        liberarEspacio();
                        break;
                    case 4:
                        consultarEspacio();
                        break;
                    case 0:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            }
        }
    }

    private void ocuparEspacio() {
        int nivel = pedirNumero("Digite el nivel (1, 2 o 3):");
        if (nivel == -1) {
            return;
        }
        String fila = pedirFila();
        if (fila == null) {
            return;
        }
        int columna = pedirNumero("Digite la columna (número):");
        if (columna == -1) {
            return;
        }
        String id = pedirId();
        if (id == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, parqueo.ocuparEspacio(nivel, fila, columna, id));
    }

    private void liberarEspacio() {
        int nivel = pedirNumero("Digite el nivel (1, 2 o 3):");
        if (nivel == -1) {
            return;
        }
        String fila = pedirFila();
        if (fila == null) {
            return;
        }
        int columna = pedirNumero("Digite la columna (número):");
        if (columna == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, parqueo.liberarEspacio(nivel, fila, columna));
    }

    private void consultarEspacio() {
        int nivel = pedirNumero("Digite el nivel (1, 2 o 3):");
        if (nivel == -1) {
            return;
        }
        String fila = pedirFila();
        if (fila == null) {
            return;
        }
        int columna = pedirNumero("Digite la columna (número):");
        if (columna == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, parqueo.consultarEspacio(nivel, fila, columna));
    }

    // devuelve -1 si cancelan, 0 si lo que digitaron no es un número
    private int pedirNumero(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return -1;
        }
        if (!parqueo.esNumero(lectura)) {
            return 0;
        }
        return Integer.parseInt(lectura);
    }

    // devuelve la fila que digitó el usuario, o null si cancela
    private String pedirFila() {
        return JOptionPane.showInputDialog("Digite la fila (una letra mayúscula, por ejemplo A):");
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
