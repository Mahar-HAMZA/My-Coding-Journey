public class Main{
    public static int compress(char[] chars) {
        int index=0, count=1, i=1;
        for(i=1; i < chars.length; i++){
            if(chars[i] == chars[i-1]){
                count++;
            }
            else if(chars[i] != chars[i-1] && count != 1){
                chars[index]=chars[i-1];
                index++;
                if(count >= 10){
                    String number1=String.valueOf(count);
                    for(int j=0; j < number1.length(); j++){
                        chars[index]=number1.charAt(j);
                        index++;
                    }
                    count=1;
                }
                else{
                    chars[index]=(char) (count + '0');
                    index++;
                    count=1;
                }
            }
            else if(count == 1){
                chars[index]=chars[i-1];
                index++;
            }
        }
        if(count > 1){
            String number = String.valueOf(count);
            chars[index]=chars[i-1];
            for(int j=0; j < number.length(); j++){
                index++;
                chars[index]=number.charAt(j);
            }
        }
        else{
            chars[index]=chars[i-1];
        }
        return index+1;
    }
    public static void main(String[] args) {
        char chars[] = {'a','a','a','b','c','d'};
        //char chars[]={'a','a','b','a','a','a','a','a','a','a','a'};
                //{'a','a','b','b','b','c','c','c','c'};
        int index=0;
        System.out.println(compress(chars));
        for(int i=0; i < chars.length; i++){
            System.out.print(chars[i]+"   ");
        }
    }
}