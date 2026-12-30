import java.util.Scanner; 

public class Miroslavov_Simeonov_Paolin_1Tarea { 

    public static void main(String[] args) { 

        Scanner sc = new Scanner(System.in); 

        System.out.println("Bienvenido al parque de atracciones Universal Studios Japan, ¿Cómo te llamas?"); 
        
        String nombre = sc.nextLine(); 

        System.out.println("Encantado, " + nombre + " ¿Cuántos años tienes?"); 
        
        int edad = sc.nextInt(); 

        System.out.println("Gracias, " + nombre + " ¿Cuál es tu altura?"); 
        
        double altura = sc.nextDouble(); 

        System.out.println("Perfecto, " + nombre + ", ¿Qué tipo de entrada deseas, general o VIP?"); 
        
        String entrada = sc.next(); 

        double precioBase = 0.0; 

        if (entrada.equals("general")) { 
            
            precioBase = 25.0; 
        
        } else if (entrada.equals("VIP")) { 
           
            precioBase = 50.0; 
        
        }
        
        double porcentajeDescuento = 0.0; 
        
        String tipoUsuario = ""; 

        if (edad <= 26) { 
           
            porcentajeDescuento = 0.30; 
            
            tipoUsuario = "joven"; 
        
        } else if (edad >= 60) { 
            
            porcentajeDescuento = 0.10; 
            
            tipoUsuario = "jubilado"; 
        
        } else {
            
            porcentajeDescuento = 0.0; 
            
            tipoUsuario = "adulto"; 
        
        }

        double descuento = precioBase * porcentajeDescuento; 
        
        double precioFinal = precioBase - descuento; 

        System.out.println("Excelente " + nombre + ", por ser " + tipoUsuario + ", el precio base de tu entrada es " + precioBase + " euros."); 
        
        System.out.println("Pero se te aplica un descuento de " + descuento + " euros, por lo que el precio final es de " + precioFinal + " euros."); 
        
        System.out.println("Deseas entonces comprar la entrada, ¿Si o no " + nombre + "?");

        String confirmacionCliente = sc.next(); 

        
        if (confirmacionCliente.equals("Si")) { 

            System.out.println("Perfecto, " + nombre + " ¡Disfruta de Universal Studios Japan!"); 

            System.out.println("¿A qué atracción te gustaría subirte?"); 
            
            System.out.println("[1] Noria"); 
            
            System.out.println("[2] Tiovivo"); 
            
            System.out.println("[3] Montaña rusa"); 
            
            System.out.println("[4] Coches de choque"); 

            int atraccion1 = sc.nextInt(); 

        if (atraccion1 == 3 && altura < 1.50) { 
                
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para la montaña rusa. Has perdido el tiempo en la cola."); 
            
        } else if (atraccion1 == 4 && altura < 1.20) { 
                
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para los coches de choque. Has perdido el tiempo en la cola."); 
            
        } else {
                
            System.out.println("¡Esperamos que te haya gustado esta atracción!"); 
        
        }

            System.out.println("¿A qué atracción te quieres subir ahora, " + nombre + "?"); 
            
            System.out.println("[1] Noria"); 
            
            System.out.println("[2] Tiovivo"); 
            
            System.out.println("[3] Montaña rusa"); 
            
            System.out.println("[4] Coches de choque"); 

            int atraccion2 = sc.nextInt(); 

        if (atraccion2 == atraccion1) { 
                
            System.out.println("¡Guau! Se nota que te ha gustado esa atraccion eh " + nombre + "? ¡Nos alegra mucho saber eso!"); 
        
        }

        if (atraccion2 == 3 && altura < 1.50) { 
                
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para la montaña rusa. Has perdido el tiempo en la cola."); 
        
        } else if (atraccion2 == 4 && altura < 1.20) { 
                
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para los coches de choque. Has perdido el tiempo en la cola."); 
            
        } else {
                
            System.out.println("¡Nos encanta que hayas disfrutado de la atracción!"); 
           
        }

        if (entrada.equals("VIP")) { 

            System.out.println("¡Como tienes entrada VIP, dispones de una 3ª atracción, " + nombre + "!");
                
            System.out.println("[1] Noria"); 
                
            System.out.println("[2] Tiovivo"); 
                
            System.out.println("[3] Montaña rusa"); 
                
            System.out.println("[4] Coches de choque"); 

            int atraccion3 = sc.nextInt(); 

        if (atraccion3 == atraccion1 || atraccion3 == atraccion2) { 
                
            System.out.println("¡Pues si que te ha gustado, " + nombre + "! ¿Otra vez en la misma atracción?"); 
            
        }

        if (atraccion3 == 3 && altura < 1.50) { 
                
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para la montaña rusa."); 
            
        } else if (atraccion3 == 4 && altura < 1.20) { 
               
            System.out.println("Lo sentimos " + nombre + ", no alcanzas la altura mínima para los coches de choque."); 
               
        } else {
                   
            System.out.println("¡Esperamos que hayas disfrutado mucho de tu última atracción como cliente VIP!"); 
               
        }
            
        } 

            System.out.println("Se te ha acabado el tiempo. Esperamos que hayas disfrutado de Universal Studios Japan, " + nombre + "."); 

        } else if (confirmacionCliente.equals("no")) { 
           
            System.out.println("¡Siguiente!"); 
       
        } 

        sc.close(); 
    
    
    
    }



}
    
    
  

