/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2;

/**
 *
 * @author Danie
 */
public class listaligada {
     private NODO cabeza;
    private int tamanio;
    
    public listaligada(){
        cabeza= null;
        tamanio =0;
    }
    
    public boolean estaVacia(){
        if(cabeza== null){
            return true;
        }
        else{
            return false;
        }
    }//el metodo para obtener el tamaño es el gestor de atributo de tamanio
    public int gettamanio(){
        return tamanio;
    }
    //Metodo para insertar un elemento al inicio de la lista
    public void insertaAlInicio(int x){
        //creamos el nodo 
        //crea el nuevo nodo y lo apunta a null
        NODO nuevo =new NODO(x, cabeza);
      
        cabeza=nuevo;
        tamanio ++;
    }
    //Metodo para insertar al final de la lista
    public void insertarAlFinal (int x){
        NODO nuevo =new NODO (x);
        //validamos si la lista esta vacia 
        
        if(estaVacia()){
            cabeza=nuevo;
            
        }else {
            NODO aux=cabeza;
            while(aux.getSiguiente()!=null){
                aux=aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        tamanio++;
    }
    //Eliminar el inicio de la lista
    public int eliminarInicio(){
        //validamos si la lista esta vacia
        if (estaVacia()){
            throw new IllegalStateException ("No se puede eliminar con la lista vacia");
        }
        //guardamos el dato antes de eliminar la cabeza
        int datoEliminado =cabeza.getDato();
        cabeza= cabeza.getSiguiente();
        tamanio--;
        return datoEliminado;
    }
    //Eliminar un nodo de auerdo al valor de la lista 
    public boolean eliminarPorValor(int valor){
        //validamos si la lista esta vacia
        if(estaVacia()){
            return false;
        }
        
        //caso 2 el dato esta justo en el inicio de la lista 
        if(cabeza.getDato()==valor){
            cabeza=cabeza.getSiguiente();
            tamanio--;
            return true;
        }
        NODO aux=cabeza;
        while(aux.getSiguiente()!=null){
            if(aux.getSiguiente().getDato()==valor){
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                tamanio--;
                return true;
                
            }
            aux=aux.getSiguiente();
        }
        return false;
        
    }
    
    @Override
    public String toString(){
        String res="";
        NODO aux=cabeza;
        while(aux!=null){
            res+="["+aux.getDato()+"]->";
            aux=aux.getSiguiente();
            
        }
        res=res+"null";
        return res;
    }
    public NODO ObtenerNODO(int pos){
        //El primer caso seria que buscaran un nodo que este fuera del rango}if8
        if(pos<=0|| pos>tamanio){
            //Deberia de marcar un error tacnicamente.Ahora lo arreglamos 
            throw new IllegalStateException("El valor que estas inseratando esta fuera de rango");
        }
        NODO aux=cabeza;
        for(int i=1;i<pos;i++){
            aux=aux.getSiguiente();
        }
        return aux;
    }
    public void actualizar(int pos, int valor){
        NODO val = ObtenerNODO(pos);
        val.setDato(valor);
    }
    public void InsertarPosicion(int pos, int valor){
        if( pos<=0|| pos>tamanio+1){
            throw new IllegalStateException("El valor que estas inseratando esta fuera de rango");
        }
        //En caso de que se quiera insera en la primera posicion,es deir en cabeza de la lista 
        if(pos==1){
            insertaAlInicio(valor);
            return ;
        }
        NODO aux =ObtenerNODO(pos-1);
        NODO nuevo =new NODO(valor);
        nuevo.setSiguiente( aux.getSiguiente());
        aux.setSiguiente(nuevo);
        tamanio++;
    }
    public int EliminarEnPosicion(int pos){
        if( pos<=0|| pos>tamanio){
            throw new IllegalStateException("El valor que estas inseratando esta fuera de rango");
        }
        //caso 2 eliminar el primer nodo 
        if(pos ==1){
            return eliminarInicio();
        }
        //el resto del metodo
        NODO aux=ObtenerNODO(pos -1);
        NODO Objetivo = aux.getSiguiente();
        int dato= Objetivo.getDato();
        
        aux.setSiguiente(Objetivo.getSiguiente());
        tamanio--;
        return dato;
    }    
}
