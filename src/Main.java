import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 1;
        Perro P = new Perro("Matias" , 23 , "Salchicha");
        Gato G = new Gato("holi" , 12 , true);


        while (opcion != 0){

            System.out.println("---------------menu-------------");
            System.out.println("Escribe (1) para mostrar al gato");
            System.out.println("Escribe (2) para mostrar al perro");
            System.out.println("Escribe (0) para Finalizar");
            System.out.print("opcion:");
            opcion = sc.nextInt();

            if (opcion == 1){
                G.hacersonido();
                G.MostrarInfo();
            } else if (opcion == 2) {
                P.hacersonido();
                P.MostrarInfo();
            }

        }




    }
}