// Nombre del Autor: LUIS SEPLVEDA
// Matrícula: 100631312
// Asignatura: Programación
// Sección: Z07
// Fecha de Entrega:27 DE NOVIEMBRE
// Hora de Entrega:14:17
// Profesor: JULIO CASTRO ORTIZ

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Client client = new Client();
        Information information = new Information(client);
        Article article = new Article(client);
        DeleteInfo deleteInfo = new DeleteInfo();

        String option = "";
        while (!option.equals("6")) {
            System.out.println();
            System.out.println("EMPRESA WORLD'S TREN");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Agregar articulo a un cliente");
            System.out.println("3. Ver clientes");
            System.out.println("4. Ver compras");
            System.out.println("5. Limpiar clientes sin compras en cinco anos");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");
            option = sc.nextLine().trim();

            if (option.equals("1")) {
                information.addClient(sc);
            } else if (option.equals("2")) {
                article.addArticle(sc);
            } else if (option.equals("3")) {
                information.showFile();
            } else if (option.equals("4")) {
                article.showFile();
            } else if (option.equals("5")) {
                deleteInfo.clean();
                client.load();
            } else if (option.equals("6")) {
                System.out.println("Hasta luego");
            } else {
                System.out.println("Opcion invalida");
            }
        }
    }
}
