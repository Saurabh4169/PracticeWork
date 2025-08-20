public class firtsLetterUpperCase {

    public static String Calculate(String str){
        StringBuilder sb=new StringBuilder("");

        char ch=Character.toUpperCase(str.charAt(0));
       // char ch=new Character.toUpperCase(str.charAt(0));

       for(int i=0; i<str.length(); i++){
        if(str.charAt(i)==' ' && i<str.length()-1){
            sb.append(str.charAt(i));
            i++;
            sb.append(Character.toUpperCase(str.charAt(i)));
        }
        else{
            sb.append(str.charAt(i));
        }
       }

        return sb.toString(); // converting to string 


    }
       public static void main(String[] args) {
           String str="hii i amm saurabh";
           String result=Calculate(str);
           System.out.print(result);
       }
    
}
