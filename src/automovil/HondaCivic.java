
package automovil;
    
    
    
   public class HondaCivic extends AutoMovil {

    public HondaCivic() {
        super(); // Llama al constructor del padre
        System.out.println("Constructor de HondaCivic");
    }
    
    
    @Override 
    public void encender() {
    
    System.out.println("El HondaCivic esta encendiendo con arranque deportivo...");
    
    }
    
    @Override
    public void apagar() {
        System.out.println("El Honda Civic apagando rápidamente...");
    }

   @Override
   public void acelerar(){
       System.out.println(" El Honda se esta acelerando.....");
       
  }
   
   @Override
   public void frenar(){
       System.out.println(" El Honda se esta  frenando....");
   }
   
   
   
   
   }


