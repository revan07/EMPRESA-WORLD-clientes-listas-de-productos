// Nombre del Autor: LUIS SEPLVEDA
// Matrícula: 100631312
// Asignatura: Programación
// Sección: Z07
// Fecha de Entrega:27 DE NOVIEMBRE
// Hora de Entrega:14:17
// Profesor: JULIO CASTRO ORTIZ

import java.nio.file.*;
import java.util.*;

public class Information {
    private Client client;
    private String[] lastYear = new String[0];
    private String[] catalog = new String[0];

    public Information(Client client) {
        this.client = client;
    }

    public void addClient(Scanner sc) throws Exception {
        System.out.print("Nombre del cliente: ");
        String n = sc.nextLine().trim().replace(";", ",");
        if (n.isEmpty() || client.exists(n)) {
            System.out.println("Nombre vacio o cliente ya existente");
            return;
        }

        System.out.print("Ano de ultima compra (0 si aun no ha comprado): ");
        String y = sc.nextLine().trim();
        if (!y.matches("[0-9]{1,4}")) {
            y = "0";
        }

        System.out.print("Pidio catalogo (si/no): ");
        String c = "no";
        if (sc.nextLine().trim().equalsIgnoreCase("si")) {
            c = "si";
        }

        lastYear = Arrays.copyOf(lastYear, lastYear.length + 1);
        lastYear[lastYear.length - 1] = y;
        catalog = Arrays.copyOf(catalog, catalog.length + 1);
        catalog[catalog.length - 1] = c;

        String line = n + ";" + y + ";" + c + System.lineSeparator();
        Files.writeString(Paths.get("clientes.txt"), line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        client.addName(n);
        System.out.println("Cliente guardado correctamente");
    }

    public void showFile() throws Exception {
        if (Files.exists(Paths.get("clientes.txt"))) {
            System.out.println("Nombre | Ultima compra | Catalogo");
            System.out.println(Files.readString(Paths.get("clientes.txt")).replace(";", " | "));
        } else {
            System.out.println("Aun no hay clientes guardados");
        }
    }
}
