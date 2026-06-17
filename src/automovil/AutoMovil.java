
package automovil;


public class AutoMovil {

    private String Marca;
    private String Modelo;
    private int Año;
    private String Color;
    
    public AutoMovil() {
   
        System.out.println("Contrucor de Automoviles");
    
       }
    
    
    //getter y Setters
    
    public String getMarca(){
    
        return Marca;
    
    }
    
    
    public void setMarca(String marca) {
        this.Marca = marca;
      
    
    }
 
    public String getModelo() {
        return Modelo;
    
    }
    
    public void setModelo(String modelo) {
        this.Modelo = modelo;
        
    
    }
     
    public int  getAño(){
        
        return Año;
     
    }
    
    public void  setAño( int Año){
        this.Año = Año;
        
       
  }
    
    public String getColor(){
    
    return Color;
    }
    
    
    public void setColor(String Color) {
        this.Color = Color;
    }
    
    // Metodos
    public void encender(){
    
    System.out.println("El automovil esta encendiendo");
    }
         
    public void apagar(){
    
    System.out.print( " El carro esta apagando");
   
    }
    
    public void acelerar(){
    
    System.out.println(" El carro esta acelerando");
    
    }
    
    public void frenar(){
    
    System.out.println("  EL carro esta frenando");
    }
            
            
}
