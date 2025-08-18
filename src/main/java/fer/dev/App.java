package fer.dev;

// /**
//  * Hello world!
//  */
// public final class App {
//     private App() {
//     }

//     /**
//      * Says hello to the world.
//      * @param args The arguments of the program.
//      */
//     public static void main(String[] args) {
//         System.out.println("Hello World!");
//     }
// }


public class App {
    public static void main(String[] args) {
        Loop loop = new Loop();

        int[] tablaDel5 = loop.getMultiplicationTable(5);

        System.out.println("Tabla del <i>5</i>:");
        for (int valor : tablaDel5) {
            System.out.println(valor);
        }
    }
}
