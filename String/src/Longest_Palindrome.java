public class Longest_Palindrome {

    public static int longestPalindrome(String s) {

        int[] freq = new int[128];

        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }

        boolean hasOdd = false;
        int len = 0;

        for(int count: freq) {

            // adding pairs to count length
            len += (count/2)*2;

            if(count%2 == 1) {
                hasOdd = true;
            }
        }
        if(hasOdd) len++;

        return len;
    }

    public static void main(String[] args) {

        String s = "aabbabcdddcca";
        System.out.println("String: " + s);

        System.out.println("Longest Palindrome Length: " + longestPalindrome(s));
    }
}
