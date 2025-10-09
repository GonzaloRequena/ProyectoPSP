package modelo;

import java.util.GregorianCalendar;

public class Cliente implements Cloneable{
    private int numero;
    private String nombre;
    private GregorianCalendar fechaNac;
    private float saldo;
    private float saldoMax;
    
    public Cliente(int numero, String nombre, GregorianCalendar fechaNac, float saldoMax) {
        this.numero = numero;
        this.nombre = nombre;
        this.fechaNac = fechaNac;
        this.saldoMax = saldoMax;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public GregorianCalendar getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(GregorianCalendar fechaNac) {
        this.fechaNac = fechaNac;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float nuevoSaldo) {
        if (nuevoSaldo >= 0 && nuevoSaldo <= this.saldoMax) {
            this.saldo = nuevoSaldo;
        } else if (nuevoSaldo > this.saldoMax) {
            // Manejar el caso de saldo superior a saldo máximo
            throw new IllegalArgumentException(
                "El saldo introducido (" + nuevoSaldo + ") excede el límite máximo (" + this.saldoMax + ")."
            );
        } else {
            // Manejar el caso de saldo negativo
            throw new IllegalArgumentException("El saldo no puede ser negativo.");
        }
    }

    public float getSaldoMax() {
        return saldoMax;
    }

    public void setSaldoMax(float saldoMax) {
        this.saldoMax = saldoMax;
    }
    
    @Override
    public String toString() {
        return "Cliente numero " + numero + ", " + nombre + ", " + fechaNac + " , " + saldo + " euros, " + saldoMax + " euros.";
    }
    
    @Override
    public Object clone() {
        // Clonamos y luego usamos el setter para copiar el saldo, asegurando validación.
        Cliente clon = new Cliente(this.numero, this.nombre, this.fechaNac, this.saldoMax);
        clon.setFechaNac((GregorianCalendar) this.fechaNac.clone());
        clon.setSaldo(this.saldo); // Copia el saldo original usando el setter
        return clon;
    }
    
}
