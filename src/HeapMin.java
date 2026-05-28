public class HeapMin implements MyHeap{
    private int[] array;
    private int tamanio;

    //constructor
    public HeapMin(int capacidad){
        array = new int[capacidad];
        tamanio = 0;
    }

    @Override
    public void agregar(int dato) {
        if (tamanio == array.length){
            System.out.println("Heap lleno!");
            return;
        }
        array[tamanio] = dato;
        tamanio++;
        subirNodo(tamanio-1);
    }

    private void subirNodo(int i){
        int padre = (i-1) / 2;
        if (i>0 && array[i] < array[padre]){
            int aux = array[i];
            array[i] = array[padre];
            array[padre] = aux;
            subirNodo(padre);
        }
    }

    @Override
    public int obtenerYEliminar() {
        int raiz = array[0];
        array[0] = array[tamanio-1];
        tamanio--;
        bajarNodo(0);
        return raiz;
    }

    private void bajarNodo(int i){
        int izq = 2*i + 1;
        int der = 2*i + 2;
        int mayor = i;

        if (izq < tamanio && array[izq] < array[mayor]){
            mayor = izq;
        }
        if (der < tamanio && array[der] < array[mayor]){
            mayor = der;
        }
        if (mayor !=i){
            int aux = array[i];
            array[i] = array[mayor];
            array[mayor] = aux;
            bajarNodo(mayor);
        }
    }
    @Override
    public int obtenerTamanio() {
        return tamanio;
    }

    @Override
    public void mostrar() {
        int indice = 0;
        int elementosNivel = 1;
        while (indice < tamanio) {
            for (int i = 0; i < elementosNivel && indice < tamanio; i++) {
                System.out.print(array[indice] + " ");
                indice++;
            }
            System.out.println();
            elementosNivel *= 2;
        }
    }
}
