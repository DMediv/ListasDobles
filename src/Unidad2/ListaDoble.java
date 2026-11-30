/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2;

/**
 *
 * @author Danie
 */
public class ListaDoble {
     private int tamanio;
    private NodoDoble cabeza;
    private NodoDoble cola;

    public ListaDoble(){
        tamanio=0;
        cabeza=null;
        cola=null;
    }

    public boolean estaVacia(){
        if(cabeza==null && cola==null){
            return true;
        }else {
            return false;
        }
    }

    /**
     * @return the tamanio
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Devuelve la lista recorrida desde la cabeza hacia la cola.
     *
     * @return representación de la lista hacia adelante
     */
    @Override
    public String toString(){
        String res="";
        NodoDoble aux=cabeza;
        while(aux!=null){
            res+="["+aux.getDato()+"]->";
            aux=aux.getSiguiente();

        }
        res=res+"null";
        return res;
    }

    /**
     * Devuelve la lista recorrida desde la cola hacia la cabeza,
     * usando las referencias anterior.
     *
     * @return representación de la lista hacia atrás
     */
    public String imprimirReversa(){
        String res="";
        NodoDoble aux=cola;
        while(aux!=null){
            res+="["+aux.getDato()+"]->";
            aux=aux.getAnterior();
        }
        res=res+"null";
        return res;
    }

    /**
     * Obtiene el nodo que está en una posición.
     * Si la posición está en la primera mitad se recorre desde la cabeza,
     * si está en la segunda mitad se recorre desde la cola.
     *
     * @param pos posición del nodo (de 0 a tamanio - 1)
     * @return nodo en esa posición
     * @throws IllegalStateException si la posición está fuera de rango
     */
    public NodoDoble ObtenerNODO(int pos){
        //validamos que la posicion exista para no provocar un NullPointerException
        if(pos<0 || pos>=tamanio){
            throw new IllegalStateException("La posicion "+pos+" esta fuera de rango");
        }
        NodoDoble aux;
        if(pos<tamanio/2){
            //recorremos hacia adelante desde la cabeza
            aux=cabeza;
            for(int i=0;i<pos;i++){
                aux=aux.getSiguiente();
            }
        }else{
            //recorremos hacia atras desde la cola
            aux=cola;
            for(int i=tamanio-1;i>pos;i--){
                aux=aux.getAnterior();
            }
        }
        return aux;
    }

    public void actualizar(int pos, int valor){
        NodoDoble val = ObtenerNODO(pos);
        val.setDato(valor);
    }

    /**
     * Inserta un elemento al inicio de la lista.
     *
     * @param valor dato que se va a insertar
     */
    public void insertarInicio (int valor){
        NodoDoble nuevo=new NodoDoble(valor);
        if(estaVacia()){
            cola=nuevo;

        }else{
            cabeza.setAnterior(nuevo);
            nuevo.setSiguiente(cabeza);
        }
        cabeza=nuevo;
        tamanio++;
    }

    /**
     * Inserta un elemento al final de la lista.
     *
     * @param valor dato que se va a insertar
     */
    public void InsertarFinal(int valor){
        NodoDoble nuevo=new NodoDoble(valor);
        if (estaVacia()){
            cabeza=nuevo;
        }else{
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
        }
        tamanio++;
        cola=nuevo;
    }

    /**
     * Elimina el primer elemento de la lista.
     *
     * @return dato que estaba en la cabeza
     * @throws IllegalStateException si la lista está vacía
     */
    public int eliminarInicio(){
        //validamos si la lista esta vacia
        if (estaVacia()){
            throw new IllegalStateException ("No se puede eliminar con la lista vacia");
        }
        //guardamos el dato antes de eliminar la cabeza
        int dato=cabeza.getDato();
        //caso: solo hay un elemento, la lista queda vacia
        if(cabeza==cola){
            cabeza=null;
            cola=null;
        }else{
            cabeza=cabeza.getSiguiente();
            //el nodo viejo deja de apuntar a la nueva cabeza
            cabeza.getAnterior().setSiguiente(null);
            //la nueva cabeza ya no tiene anterior
            cabeza.setAnterior(null);
        }
        tamanio--;
        return dato;
    }

    /**
     * Elimina el último elemento de la lista.
     *
     * @return true si se eliminó, false si la lista estaba vacía
     */
    public boolean eliminarUltimo(){
        //caso 1: lista vacia
        if(estaVacia()){
            return false;
        }
        //caso 2: solo hay un elemento, la lista queda vacia
        if(cabeza==cola){
            cabeza=null;
            cola=null;
        }else{
            //caso 3: el penultimo nodo pasa a ser la cola
            cola=cola.getAnterior();
            //el nodo viejo deja de apuntar hacia atras
            cola.getSiguiente().setAnterior(null);
            //la nueva cola ya no tiene siguiente
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }

    /**
     * Inserta un elemento en una posición de la lista.
     *
     * @param pos  posición donde quedará el nuevo dato (de 0 a tamanio)
     * @param dato dato que se va a insertar
     * @throws IllegalStateException si la posición está fuera de rango
     */
    public void insertarEnPosicion(int pos, int dato){
        //se permite pos==tamanio porque equivale a insertar al final
        if(pos<0 || pos>tamanio){
            throw new IllegalStateException("La posicion "+pos+" esta fuera de rango");
        }
        //caso 1: insertar al inicio
        if(pos==0){
            insertarInicio(dato);
            return;
        }
        //caso 2: insertar al final
        if(pos==tamanio){
            InsertarFinal(dato);
            return;
        }
        //caso 3: insertar en medio, antes del nodo que ocupa esa posicion
        NodoDoble actual=ObtenerNODO(pos);
        NodoDoble previo=actual.getAnterior();
        NodoDoble nuevo=new NodoDoble(dato);
        //enlaces del nuevo nodo
        nuevo.setAnterior(previo);
        nuevo.setSiguiente(actual);
        //los vecinos ahora apuntan al nuevo nodo
        previo.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    /**
     * Desconecta un nodo de la lista, actualizando cabeza, cola,
     * los enlaces de sus vecinos y el tamaño.
     *
     * @param objetivo nodo que se va a quitar
     */
    private void desconectar(NodoDoble objetivo){
        NodoDoble previo=objetivo.getAnterior();
        NodoDoble sig=objetivo.getSiguiente();

        //enlace hacia adelante
        if(previo==null){
            //el objetivo era la cabeza
            cabeza=sig;
        }else{
            previo.setSiguiente(sig);
        }

        //enlace hacia atras
        if(sig==null){
            //el objetivo era la cola
            cola=previo;
        }else{
            sig.setAnterior(previo);
        }

        //limpiamos los enlaces del nodo eliminado
        objetivo.setAnterior(null);
        objetivo.setSiguiente(null);
        tamanio--;
    }

    /**
     * Elimina el elemento que está en una posición.
     *
     * @param pos posición del elemento (de 0 a tamanio - 1)
     * @return dato eliminado
     * @throws IllegalStateException si la posición está fuera de rango
     */
    public int eliminarEnPosicion(int pos){
        if(pos<0 || pos>=tamanio){
            throw new IllegalStateException("La posicion "+pos+" esta fuera de rango");
        }
        NodoDoble objetivo=ObtenerNODO(pos);
        int dato=objetivo.getDato();
        desconectar(objetivo);
        return dato;
    }

    /**
     * Elimina la primera aparición de un valor en la lista.
     *
     * @param x valor que se quiere eliminar
     * @return true si se encontró y eliminó, false si no existe
     */
    public boolean eliminarPorValor(int x){
        //validamos si la lista esta vacia
        if(estaVacia()){
            return false;
        }
        //buscamos el nodo con ese valor
        NodoDoble aux=cabeza;
        while(aux!=null){
            if(aux.getDato()==x){
                desconectar(aux);
                return true;
            }
            aux=aux.getSiguiente();
        }
        return false;
    }

    /**
     * Inserta un elemento manteniendo la lista ordenada de menor a mayor.
     * Supone que la lista ya está ordenada antes de insertar.
     *
     * @param dato dato que se va a insertar
     */
    public void insertarOrdenado(int dato){
        //caso 1: lista vacia o el dato va antes de la cabeza
        if(estaVacia() || dato<=cabeza.getDato()){
            insertarInicio(dato);
            return;
        }
        //caso 2: el dato va despues de la cola
        if(dato>=cola.getDato()){
            InsertarFinal(dato);
            return;
        }
        //caso 3: buscamos el primer nodo mayor que el dato
        NodoDoble aux=cabeza;
        while(aux.getDato()<=dato){
            aux=aux.getSiguiente();
        }
        //el nuevo nodo queda entre el anterior de aux y aux
        NodoDoble previo=aux.getAnterior();
        NodoDoble nuevo=new NodoDoble(dato);
        nuevo.setAnterior(previo);
        nuevo.setSiguiente(aux);
        previo.setSiguiente(nuevo);
        aux.setAnterior(nuevo);
        tamanio++;
    }
}
