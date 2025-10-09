package control;

import java.util.ArrayList;
import modelo.Cliente;
import vista.Application;

public class MiLista {

    // Atributos
    private ArrayList<Cliente> lista;
    private int actual;
    
    // Constructor
    public MiLista(){
        lista =  new ArrayList<Cliente>();
        actual = 0;
    }
    
    // Métodos
    public ArrayList<Cliente> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Cliente> lista) {
        this.lista = lista;
    }

    public int getActual() {
        return actual;
    }

    public void setActual(int actual) {
        this.actual = actual;
    }

    public void insertar(Cliente cliente) {
        lista.add(cliente);
    }
    
    public void avanzar() {
        actual ++;
    }
    
    public void retroceder() {
        actual --;
    }
    
    public void irPrimero() {
        actual = 0;
    }
    
    public void irUltimo() {
        actual = lista.size() - 1;
    }
        
    public Cliente getClienteActual() {
        return lista.get(actual);
    }
    
    public void borrarActual() {
        if (isVacio()) return; // Prevenir borrado en lista vacía

        lista.remove(actual);

        // Si la lista no está vacía y el índice actual excede el nuevo tamaño (borramos el último)
        if (!isVacio() && actual >= lista.size()) {
            actual = lista.size() - 1;
        }
        // Si la lista está vacía, 'actual' se mantiene en 0 o -1, pero 'isVacio()' lo controlará.
    }
    
    public void modificarActual (Cliente cliente) {
        lista.set(actual, cliente);
    }
    
    public boolean isVacio() {
        return lista.isEmpty();
    }
    
    public boolean esPrimero() {
        return actual == 0;
    }
    
    public boolean esUltimo() {
        return actual == lista.size() - 1;
    }
    
    // Método para evitar que pueda insertarse un cliente con nº ya existente
    public boolean existeNumeroCliente(int numero) {
        for (Cliente cliente : lista) {
            if (cliente.getNumero() == numero) {
                return true;
            }
        }
        return false;
    }

}
