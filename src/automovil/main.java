
package automovil;

public class main {
    
  
    public static void main(String[] args) {
        // Crear instancia de automovil
        AutoMovil auto = new AutoMovil();
        auto.setMarca("Toyota");
        auto.setModelo("Corolla");
        auto.setAño(2023);
        auto.setColor("Blanco");

        System.out.println("Marca: " + auto.getMarca());
        auto.encender();
        auto.acelerar();
        auto.frenar();
        auto.apagar();

        
        System.out.println("\n--- Honda Civic ---");
        // Crear instancia de HondaCivic
        HondaCivic honda = new HondaCivic();
        honda.setMarca("Honda");
        honda.setModelo("Civic");
        honda.setAño(2024);
        honda.setColor("Azul");
        
     

        System.out.println("Marca: " + honda.getMarca());
        honda.encender(); // Método sobrescrito
        honda.acelerar(); // Método sobrescrito
        honda.frenar();
        honda.apagar();
    }
}
    

