package fer.dev;

public class Loop {
    
     public int multiplicar(int a, int b) {
        return a * b;
    }

    public int[] getMultiplicationTable(int number) {
         int[] table = new int[10];

         for (int i = 1; i <= 10; i++) {
         table[i - 1] = multiplicar(number, i);
        }
       
        return table;
    }
    @Override
        public String toString() {
        return "Multiplico y sé armar tablas de multiplicar 😎";
}

}