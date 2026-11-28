/**
 // Reverse the string by letter

 Approach: Traverse from End
 - Time Complexity: O(n)
 - Space Complexity: O(n)

 Approach: Two Pointer
 - Time Complexity: O(n)
 - Space Complexity: O(n)


 // Reverse the string by word

 Approach: Split + Traverse from End
 - Time Complexity: O(n)
 - Space Complexity: O(n)


 // Reverse only vowels in string

 Approach: Two Pointer
 - Time Complexity: O(n)
 - Space Complexity: O(n)
 **/

public class Reverse_String {

    /// Reverse the string by letter

    public static String ReverseByLetter(String s) {
        // Approach: Traversing from End

        StringBuilder res = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            res.append(s.charAt(i));
        }



        /*
        // Approach: Two Pointer

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        */
        return res.toString();
    }



    /// Reverse the string by word

    public static String ReverseByWord(String s) {
        // Approach: Split + Traverse from End

        String[] word = s.trim().split("\\s+");

        StringBuilder res = new StringBuilder();

        for(int i = word.length-1; i >= 0; i--) {
            res.append(word[i]);

            if (i > 0) {
                res.append(" ");
            }
        }
        return res.toString();
    }



    /// Reverse only vowels in string

    public static String ReverseOnlyVowel(String s) {
        // Approach: Two Pointer

        String vowels = "aeiouAEIOU";
        char[] arr = s.toCharArray();

        int left = 0, right = arr.length-1;

        while (left < right) {

            // find vowels from left
            while (left < right
                    && vowels.indexOf(arr[left]) == -1) {
                left++;
            }

            // find vowels from right
            while (left < right
                    && vowels.indexOf(arr[right]) == -1) {
                right--;
            }

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }


    public static void main(String[] args) {

        String str = "hello I am Priyanshu";
        System.out.println("\nGiven String: " + str);

        String res1 = ReverseByLetter(str);
        System.out.println("After Reverse By Letter: " + res1);

        String res2 = ReverseByWord(str);
        System.out.println("After Reverse By Word: " + res2);


        String res3 = ReverseOnlyVowel(str);
        System.out.println("After Reverse Only Vowels: " + res3);
    }
}
