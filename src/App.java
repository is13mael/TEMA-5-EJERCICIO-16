public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca un número y le sire si es primo: ");
        int num = Integer.parseInt(System.console().readLine());
        boolean primo = true;
        if (num <= 1) {
            primo = false;
        } else {
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    primo = false;
                }
            }
        }
        if (primo) {
            System.out.println("El número introducido es primo.");
        } else {
            System.out.println("El número introducido no es primo.");
        }
    }
}
