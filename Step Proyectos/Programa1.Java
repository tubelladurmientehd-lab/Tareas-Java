public class SegundoPrograma {

    
    public static void main(String[] args) {
        // 1. Declaración de variables

        int a;

        int x, y;

        double x2, y2;

        int k = 10;

        int a1 = 5, b = 6, c = 7;

        Boolean sw = false;

        String cad = null;
        
        final double PI = 3.14;

        // 2. Convertir cadena a int

        String cadena = "200";
        int E = Integer.parseInt(cadena);

        // 3. Convertir cadena a int

        String cadena2 = "200";
        int E1 = Integer.parseInt(cadena2.trim());

        // 4. Convertir cadena a float

        String cadena3 = "200.5";
        float f1 = Float.parseFloat(cadena3);

        // 5. Convertir float a cadena
        float  myfloat = 23.84f;
        String nomb = String.valueOf(myfloat);

        // 6. Defina que es un dato tipo referencia, de tres ejemplos

        String mensaje = "Felicidades";

        int[] numeros = {1, 2, 3, 4, 5};

        Persona usuario = new Persona("Isabel"); 
       

    } 
} 
