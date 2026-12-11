// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
      String  input= "abc12xyz5pqr10";
         int digit=0;
         int sum =0;
        for(int i=0;i<input.length();i++)

            {

             char ch= input.charAt(i);
                 if(Character.isDigit(ch))
                 {      
                  digit=digit*10+ (ch-'0');
                     
                     
                 }else{

                     sum=sum +digit     ;
                     digit=0;
                 }
            } 

        System.out.println(sum+ digit);

     
                    
            


        
            
        


    }
}
