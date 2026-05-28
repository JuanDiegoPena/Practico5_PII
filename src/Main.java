public class Main {
    public void main (String[] args){

        Tree<Integer, String> arbol = new Tree<>();
        HeapMax hMax = new HeapMax(10);
        HeapMin hMin = new HeapMin(10);

        //PRUEBAS EJERCICIO 1
        System.out.println("PRUEBAS EJERCICIO 1:");

        arbol.insert(10, "hola0");
        arbol.insert(1, "hola1");
        arbol.insert(5, "hola2");
        arbol.insert(9, "hola3");
        arbol.insert(4, "hola4");
        arbol.insert(6, "hola5");
        arbol.insert(5, "hola6");
        arbol.insert(17, "hola7");
        System.out.println("Arbol:");
        System.out.println(arbol.toString());
        System.out.println();
        /*
        10 es la raiz con hijos 1 y 5
            1 tiene como hijos al 9 y 4
                9 tiene como hijo al 17
            5 tiene como hijos al 5 y 6
         */
        System.out.println("Arbol con eliminación del 9:");
        arbol.delete(9);
        System.out.println(arbol.toString());

        /*
        copia los datos del último (key 17) en el lugar que eliminamos, por lo que ahora
        el 9 tiene como hijo al 17
        */

        //PRUEBAS EJERCICIO 2
        System.out.println();
        System.out.println("PRUEBAS EJERCICIO 2:");

        //Heap Max
        System.out.println("Heap Max:");
        hMax.agregar(100);
        hMax.agregar(1);
        hMax.agregar(50);
        hMax.agregar(75);
        hMax.agregar(101);
        hMax.agregar(2);
        hMax.agregar(9);
        hMax.agregar(3);
        hMax.agregar(700);
        hMax.agregar(0);

        hMax.mostrar();

        System.out.println();
        System.out.println("Eliminado: " + hMax.obtenerYEliminar());
        System.out.println("Eliminado: " + hMax.obtenerYEliminar() + "\n");
        hMax.mostrar();


        //--------------------------
        System.out.println();
        System.out.println("Heap Min:");
        hMin.agregar(9);
        hMin.agregar(54);
        hMin.agregar(51);
        hMin.agregar(47);
        hMin.agregar(1010);
        hMin.agregar(22);
        hMin.agregar(93);
        hMin.agregar(13);
        hMin.agregar(17);
        hMin.agregar(0);

        hMin.mostrar();

        System.out.println();
        System.out.println("Eliminado: " + hMin.obtenerYEliminar());
        System.out.println("Eliminado: " + hMin.obtenerYEliminar() + "\n");

        hMin.mostrar();
        System.out.println();

        System.out.println("Tamaño: " + hMin.obtenerTamanio());

        System.out.println("Test de commit");
    }
}