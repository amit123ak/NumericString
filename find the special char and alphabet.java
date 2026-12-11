// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
       int al=0;
       int sp=0;
       int  di=0;
    
        String str = "Amit123@#$Kumar45";
        for(int i=0;i<str.length();i++)
            {
                char ch=str.charAt(i);
             if((ch>='A' && ch <='Z') || (ch>='a'&& ch<='z'))
             {
                al++;
                 
             }else if(ch>='0'&& ch<='9')
             {

                  di++;
             }else{

                 sp++;
             }
                
            }

    

        System.out.println("alpa= "+al + "  special= "+ sp + "  digit= "+di);
      

        
    }
}
