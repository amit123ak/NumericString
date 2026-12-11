// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
         String str = "12345";
        int result=0;
  
         

       for(int i=0;i<str.length();i++)
           { 
                char ch= str.charAt(i);
               if(Character.isDigit(ch))
               {
                   result=result*10+ch-'0';
               }

               
           }

        System.out.println("Converted String to Integer="+ result);
       
        String st="";
        int n=result;
        while(n>0)
            {

               int r= n%10;
                st=  r+st;
                n=n/10;
                
                    
            }
        System.out.println("coverted int to String="+st);

        

        


     
                    
            


        
            
        


    }
}
