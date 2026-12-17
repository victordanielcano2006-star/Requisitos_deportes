/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sandra
 */
public class modelo {
    private String nombre;
    private int edad;
    private String sexo;
    private float estatura;
    private float peso;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public float getEstatura() {
        return estatura;
    }

    public void setEstatura(float estatura) {
        this.estatura = estatura;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }
    
    public String reqmtsFutbol(){
    if(sexo.equals("Masculino") &&edad>18 &&estatura>1.80 &&peso>=70)
    {return "La persona puede practicar futbol";}
    else
    {return "La persona no puede practicar futbol";} 
    
    } 
    
    public String reqmtsBaloncesto(){
    if((sexo.equals("Masculino")||sexo.equals("Femenino")) &&edad>0 &&estatura>=2.00 &&peso<70)
    {return "La persona puede practicar Baloncesto";}
    else
    {return "La persona no puede practicar Baloncesto";}
    
    }

    public String reqmtsSoftbol(){
    if((sexo.equals("Masculino")||sexo.equals("Femenino")) &&edad>0 &&estatura<1.60 &&peso<70)
    {return "La persona puede practicar Softbol";}
    else
    {return "La persona no puede practicar Softbol";}
    
     
    
    
    
    
     }



}