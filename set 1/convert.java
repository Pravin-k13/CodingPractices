public class convert {
    public static void main(String[] args) {
        String s1 = "GuRuMaNoJ";
        char[] arr = s1.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (Character.isUpperCase(arr[i])) {
                arr[i] = Character.toLowerCase(arr[i]); 
            } else if (Character.isLowerCase(arr[i])) {
                arr[i] = Character.toUpperCase(arr[i]);
            }
        }
        String result = new String(arr);
        System.out.println(result);
        
    }
}
