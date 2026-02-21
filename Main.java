import com.*;
public class Main {
    public static void main(String[] args) {
         // Use the fully qualified name
        Random o=new Random();
        try{
            for(int i=0;i<500;i++){
            Vthread v=new Vthread();
            CurrentThread oc=new CurrentThread();
            Thread titu=new Thread(oc);
            v.start();
            v.join();
            Thread.sleep(6000); // Sleep for 6 seconds to allow the voltage thread to run
            titu.start();
        }        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
