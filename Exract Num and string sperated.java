// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {

        String str = "Amit123Kumar456";

        String alpa="";
        String num="";

      for(int i=0;i<str.length();i++)
          {
           char ch= str.charAt(i);

            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z'))
            {

                alpa=alpa+ch;
            }else if(ch>='0' && ch<='9')
            {
                num=num+ch;
            }

        }

        System.out.println(num);
        System.out.println(alpa);
    }


        
}
