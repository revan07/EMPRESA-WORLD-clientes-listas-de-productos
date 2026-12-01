// Nombre del Autor: LUIS SEPLVEDA
// Matrícula: 100631312
// Asignatura: Programación
// Sección: Z07
// Fecha de Entrega:27 DE NOVIEMBRE
// Hora de Entrega:14:17
// Profesor: JULIO CASTRO ORTIZ


import java.nio.file.*;
import java.util.*;

public class Article {
    private Client client;
    private String[] clientName = new String[0];
    private String[] article = new String[0];
    private String[] price = new String[0];

    public Article(Client client) {
        this.client = client;
    }

    public void addArticle(Scanner sc) throws Exception {
        System.out.print("Nombre del cliente: ");
        String n = sc.nextLine().trim();
        if (!client.exists(n)) {
            System.out.println("El cliente no esta registrado");
            return;
        }

        System.out.print("Articulo: ");
        String a = sc.nextLine().trim().replace(";", ",");
        System.out.print("Precio: ");
        String p = sc.nextLine().trim();
        if (a.isEmpty() || !p.matches("[0-9]+(\\.[0-9]+)?")) {
            System.out.println("Articulo vacio o precio invalido");
            return;
        }

        clientName = Arrays.copyOf(clientName, clientName.length + 1);
        clientName[clientName.length - 1] = n;
        article = Arrays.copyOf(article, article.length + 1);
        article[article.length - 1] = a;
        price = Arrays.copyOf(price, price.length + 1);
        price[price.length - 1] = p;

        String line = n + ";" + a + ";" + p + System.lineSeparator();
        Files.writeString(Paths.get("compras.txt"), line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        updateLastYear(n);
        System.out.println("Articulo guardado correctamente");
    }

    private void updateLastYear(String n) throws Exception {
        Path path = Paths.get("clientes.txt");
        String[] lines = Files.readString(path).split("\\R");
        String result = "";
        for (int i = 0; i < lines.length; i++) {
            String[] parts = lines[i].split(";");
            if (parts[0].equalsIgnoreCase(n)) {
                lines[i] = parts[0] + ";" + java.time.Year.now().getValue() + ";" + parts[2];
            }
            result += lines[i] + System.lineSeparator();
        }
        Files.writeString(path, result);
    }

    public void showFile() throws Exception {
        if (Files.exists(Paths.get("compras.txt"))) {
            System.out.println("Cliente | Articulo | Precio");
            System.out.println(Files.readString(Paths.get("compras.txt")).replace(";", " | "));
        } else {
            System.out.println("Aun no hay compras guardadas");
        }
    }
}
