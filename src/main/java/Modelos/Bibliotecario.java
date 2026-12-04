/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author User
 */
public class Bibliotecario extends Persona {
    private int codigoBibliotecario;
    

    public Bibliotecario(int codigoBibliotecario,String cedula, String nombre, String correo, String telefono) {
        super(cedula, nombre, correo, telefono);
        this.codigoBibliotecario = codigoBibliotecario;
    }

    public int getCodigoBibliotecario() {
        return codigoBibliotecario;
    }

    public void setCodigoBibliotecario(int codigoBibliotecario) {
        this.codigoBibliotecario = codigoBibliotecario;
    }

    
    
    
}
