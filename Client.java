// Nombre del Autor: LUIS SEPLVEDA
// Matrícula: 100631312
// Asignatura: Programación
// Sección: Z07
// Fecha de Entrega:27 DE NOVIEMBRE
// Hora de Entrega:14:17
// Profesor: JULIO CASTRO ORTIZ

import java.nio.file.*;
import java.util.*;

public class Client {
    private String[] name = new String[0];

    public Client() throws Exception {
        load();
    }

    public void load() throws Exception {
        name = new String[0];
        Path path = Paths.get("clientes.txt");
        if (Files.exists(path) && Files.size(path) > 0) {
            String[] lines = Files.readString(path).split("\\R");
            for (int i = 0; i < lines.length; i++) {
                addName(lines[i].split(";")[0]);
            }
        }
    }

    public void addName(String newName) {
        name = Arrays.copyOf(name, name.length + 1);
        name[name.length - 1] = newName;
    }

    public boolean exists(String search) {
        for (int i = 0; i < name.length; i++) {
            if (name[i].equalsIgnoreCase(search)) {
                return true;
            }
        }
        return false;
    }
}
