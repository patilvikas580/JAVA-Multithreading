import com.*;
public class Vthread extends Thread{
    // Calling objjc=new Calling();
    public void run(){
        try {   
            
                Random obj=new Random();
                double value=obj.voltage();
                if(value>230.1){
                   new Calling().start();
                }else{
                    System.out.println("voltage :"+value);
                }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 
