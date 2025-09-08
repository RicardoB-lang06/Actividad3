public class FibonnaciRecursivo {//los numeros de fibonacci es la suma de los 2 numeros anteriores
    public static int FR(int limit){
        int i;//i como reprezentacion de iteracion
        int first=0;//primer numero se inicializa con valor 0
        int second=1;//segundo numero se inicializa con valor 1
        int resultado=0;//resultado como 0
        for(i =0; i<=limit-1 ; i++){//iteracion el numero de veces que el usuario indique
            resultado = first+second;//una vez iterado el resultado se convierete en la suma del primero y el segundo
            first=second;//despues de la iteracion el primero pasa a valer lo que el segundo
            second=resultado;//y el segundo pasa a tener el valor del resultado
        }
        return resultado;//una vez deje de cumplirse la condicion o se completen las iteraciones 
    }
    static String[] soluciones = new String[100];//se inicializa un arreglo de strings para meter 100 "soluciones"
    static int contador = 0;//y un contador de soluciones

    static void encontrarSubconjuntos(int[] arr, int n, int objetivo, 
                                      int[] actual, int index, int sumaActual) {
        if (sumaActual == objetivo) {//a partir de aqui se usa un if para verificar que la suma de los numeros den el objetivo
            String subconjunto = "{ ";//se genera el string para imprimir como solucion
            for (int i = 0; i < index; i++) {//se itera en el arreglo
                subconjunto += actual[i] + " ";
            }
            subconjunto += "}";//regresan los valores
            soluciones[contador++] = subconjunto;//se agrega un numero al contador
            return;
        }

        if (n == 0 || sumaActual > objetivo) {//si la suma da mas del objetivo hace un backtracking para no explorar mas ramas que no daran el resultado buscado
            return;
        }

        encontrarSubconjuntos(arr, n - 1, objetivo, actual, index, sumaActual);
        actual[index] = arr[n - 1];
        encontrarSubconjuntos(arr, n - 1, objetivo, actual, index + 1, sumaActual + arr[n - 1]);
    }

    public static void main(String[] args) {
        System.out.println(FR(4));
        int[] arr = {3, 34, 4, 12, 5, 2};//arreglo
        int objetivo = 9;//objetivo

        int[] actual = new int[arr.length];
        encontrarSubconjuntos(arr, arr.length, objetivo, actual, 0, 0);

        if (contador == 0) {
            System.out.println("No existe ningún subconjunto con suma = " + objetivo);
        } else {
            System.out.println("Subconjuntos que suman " + objetivo + ":");
            for (int i = 0; i < contador; i++) {
                System.out.println(soluciones[i]);
            }
        }
    }
}