public class PalindromeNumber {
    public boolean isPalindrome(int x) {

        //String numer = String.valueOf(x);
        //String Invertido = new StringBuilder(numer).reverse().toString();
        //return numer.equals(Invertido);


        int original = x;
        int invertido = 0;

        while (x > 0) {
            int digito = x % 10;

            invertido = invertido * 10 + digito;

            x = x / 10;
        }

        return original == invertido;
    }
}
