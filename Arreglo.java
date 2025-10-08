
public class Arreglo {
    public static void main(String[] args) {
        int [][] arrExample={
                {2,5,0,1},
                {5,1,9,5},
                {9,5,2,8},
                {4,0,0,4},
                {7,5,1,2}
        
        };

        System.out.println("***********************************");
        int suma = 0;
        for (int i = 0; i < arrExample.length; i++) { 
            for (int j = 0; j < arrExample[i].length; j++) { 
            suma = suma + arrExample[i][j]; 
        
            }
        }System.out.println("La suma es "+ suma);
    }
}
