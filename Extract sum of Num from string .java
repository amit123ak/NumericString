// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
         String str = "amit25kumar3amit5";
         int digit=0;
         int sum=0;

        for(int i=0;i<str.length();i++)
            {
     
               
                while(i<str.length() &&Character.isDigit(str.charAt(i)))

                    {
                    char ch= str.charAt(i);
                     digit=digit*10+ ch-'0';
                        i++;
                        
                        
                     }
                       
                     sum=sum+ digit;
                     digit=0;
                

            }
        System.out.println(sum);
      
  

        


     
                    
            


        
            
        


    }
}
