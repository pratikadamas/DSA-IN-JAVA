package ArrayString;

public class RotationString {

    public  static boolean isRotationString(String str1,String str2){
        if(str1.length()!=str2.length()){
            return false;

        }
        if(str1.equals(str2)){
            return true;
        }
        String combine = str1+str2;

        return combine.contains(str2);


    }
    public static void main(String[] args) {
        String str = "abcdefg";
        String str1 = "abcdefg";
        System.out.println("Is Rotation String: "+isRotationString(str,str1));
    }
}
