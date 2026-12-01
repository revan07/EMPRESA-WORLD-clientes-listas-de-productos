// Nombre del Autor: LUIS SEPLVEDA
// Matrícula: 100631312
// Asignatura: Programación
// Sección: Z07
// Fecha de Entrega:27 DE NOVIEMBRE
// Hora de Entrega:14:17
// Profesor: JULIO CASTRO ORTIZ

import java.nio.file.*;

public class DeleteInfo {

    public void clean() throws Exception {
        Path path = Paths.get("clientes.txt");
        if (!Files.exists(path) || Files.size(path) == 0) {
            System.out.println("Aun no hay clientes guardados");
            return;
        }

        int now = java.time.Year.now().getValue();
        String[] lines = Files.readString(path).split("\\R");
        String keep = "";
        String history = "";
        int moved = 0;

        for (int i = 0; i < lines.length; i++) {
            String[] parts = lines[i].split(";");
            int year = Integer.parseInt(parts[1]);
            if (year != 0 && now - year >= 5 && parts[2].equals("no")) {
                history += lines[i] + System.lineSeparator();
                moved++;
            } else {
                keep += lines[i] + System.lineSeparator();
            }
        }

        Files.writeString(Paths.get("historia.txt"), history, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        Files.writeString(path, keep);
        System.out.println("Clientes movidos al archivo de historia: " + moved);
    }
}
