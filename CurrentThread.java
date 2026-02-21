import com.Random;
public class CurrentThread implements Runnable{
    public void run(){
        try {
            Random obj=new Random();
            double value=obj.current();
            if(value>5.0){
                new Thread(new C_Calling()).start();
                
            }else{
                System.out.println("current :"+value);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 
