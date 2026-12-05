/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author User
 */
public class Revista extends Recurso{
    private String numPublicacion;
    private String Volumen;

    public Revista(String numPublicacion, String Volumen, String codigo, String titulo, String autor) {
        super(codigo, titulo, autor);
        this.numPublicacion = numPublicacion;
        this.Volumen = Volumen;
    }

    public String getNumPublicacion() {
        return numPublicacion;
    }

    public void setNumPublicacion(String numPublicacion) {
        this.numPublicacion = numPublicacion;
    }

    public String getVolumen() {
        return Volumen;
    }

    public void setVolumen(String Volumen) {
        this.Volumen = Volumen;
    }
    
    
}
