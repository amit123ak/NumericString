// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
     // covert  number to number 
     int num=1994;

     //String st="MM";
     int values[]={1000,900,500,400,100,90,50,40,10,9,5,4,1};
     String str[]={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
     StringBuilder sb = new StringBuilder();

     for(int i=0;i<values.length;i++)
         {

             while(num>=values[i])
                 {

                     sb.append(str[i]);
                     num=num-values[i];
                 }
         }

        System.out.println(sb);
        

        


     
                    
            


        
            
        


    }
}
