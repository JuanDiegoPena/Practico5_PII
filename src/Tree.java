import java.util.LinkedList;
import java.util.Queue;

public class Tree<K,T> implements MyTree<K,T>{
    Node<K,T> root;

    public Tree(){
        this.root = null;
    }

    @Override
    public void insert(K key, T data) {
        Node<K, T> nuevo = new Node<>(key, data);

        if (root == null) {
            root = nuevo;
            return;
        }

        Queue<Node<K,T>> cola = new LinkedList<>();
        cola.add(root);

        while (!cola.isEmpty()){
            Node<K,T> actual = cola.poll();

            if (actual.leftChild == null){
                actual.leftChild = nuevo;
                return;
            }
            else{
                cola.add(actual.leftChild);
            }

            if (actual.rightChild == null){
                actual.rightChild = nuevo;
                return;
            }
            else{
                cola.add(actual.rightChild);
            }
        }
    }

    /*
    En la queue se van guardando los nodos por niveles y viendo si tienen ambos hijos. Por ejemplo, se empieza
    agregando la raiz a la cola, luego se le hace poll y nos fijamos si tiene ambos hijos. Si no tiene uno de los hijos,
    el nuevo nodo se agrega ahí, pero si sí tiene ambos hijos, agregamos estos a la cola y luego con cada uno de ellos
    seguimos el mismo razonamiento que hicimos con la raiz.
     */

    @Override
    public void delete (K key){
        if (root == null){
            return;
        }

        if (root.leftChild == null && root.rightChild == null) {
            if (root.key.equals(key)) root = null;
            return;
        }

        Queue<Node<K, T>> cola = new LinkedList<>();
        cola.add(root);
        Node<K,T> aBorrar = null;
        Node<K,T> ultimo = null;
        Node<K,T> padreUltimo = null;

        while (!cola.isEmpty()) {
            ultimo = cola.poll();

            if (ultimo.key.equals(key)) {
                aBorrar = ultimo;
            }

            if (ultimo.leftChild != null) {
                padreUltimo = ultimo;
                cola.add(ultimo.leftChild);
            }
            if (ultimo.rightChild != null) {
                padreUltimo = ultimo;
                cola.add(ultimo.rightChild);
            }
        }

        if (aBorrar == null){
            return;
        }

        aBorrar.key = ultimo.key;
        aBorrar.data = ultimo.data;

        if (padreUltimo.rightChild == ultimo) {
            padreUltimo.rightChild = null;
        }
        else {
            padreUltimo.leftChild = null;
        }
    }

    @Override
    public String toString() {
        if (root == null){
            return "Árbol vacío";
        }

        String resultado = "";
        Queue<Node<K, T>> cola = new LinkedList<>();
        cola.add(root);

        while (!cola.isEmpty()) {
            Node<K, T> actual = cola.poll();
            resultado = resultado + actual.key + " ";

            if (actual.leftChild != null) cola.add(actual.leftChild);
            if (actual.rightChild != null) cola.add(actual.rightChild);
        }

        return resultado;
    }
}

