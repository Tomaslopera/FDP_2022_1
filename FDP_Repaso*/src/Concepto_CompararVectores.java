import java.util.*;
public class Concepto_CompararVectores {

	public static void main(String[] args) {
		
//		Este método solo funciona si los datos están ubicados en la misma ubicación
		
		int arr1[] = {1, 2, 3}; 
        int arr2[] = {1, 3, 2}; 
        
        if (Arrays.equals(arr1, arr2)) 
            System.out.println("IGUALES"); 
        else
            System.out.println("NO IGUALES"); 
        
//      Este método permite identificar si todos los datos se repiten sin importar la ubicación
        
        int arreglo1 [] = {10, 15, 20}; 
        int arreglo2 [] = {15, 20, 45};
        
        
        
//      Este método permite identificar cuales son los números que se repiten en los vectores
        
        int[] a = {1, 6, 5, 8};
        int[] b = {4, 5, 15, 6, 2};
        String s = "";
         
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    if(!s.isEmpty()){ //is.Empty se usa para comprobar si una cadena está vacía
                        s += ", ";
                    }
                    s += b[j];
                    break;
                }
            }
        }
        System.out.println("Números que coinciden: " + s);
        
	}
}

