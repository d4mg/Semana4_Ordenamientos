//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String text = "Joel se hizo popó en los pantalones";

        int largo = text.length();
        System.out.println(largo);

        String texto = text.replace("popó", "chichi");
        System.out.println(texto);

        System.out.println(texto.endsWith("chichi"));
        System.out.println(texto.startsWith("Joel"));
        System.out.println(texto.contains("pantalones"));
        System.out.println(texto.indexOf("pantalones"));
        System.out.println(texto.toUpperCase());
        System.out.println(texto.toLowerCase());

        String malo = "   Hola que tal   ";
        System.out.println(malo.trim());
    }
}