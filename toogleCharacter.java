public class toogleCharacter {
    //String will change as upper to lower and lower to upper
    public static void ToggleCharacters(String str)     {
        StringBuilder sb = new StringBuilder(str);
        
        for (int i = 0; i<str.length(); i++)  {
            boolean flag = true;
            char ch = str.charAt(i );
            int ascii = (int) ch;
            if(ascii >= 97)  { 
                flag = false;   //we got small lettr
               }
            if(flag==true) {
                ascii += 32;
                char newch = (char)ascii;
                sb.setCharAt(i, newch);
            }else{
                ascii -= 32;
                char newch=(char)ascii;
                sb.setCharAt(i, newch);
            }
            }
        System.out.println(sb);
    }
    public static void main(String[] args) {
        String str ="phYsIcs";
        ToggleCharacters(str);
    }
         
      }