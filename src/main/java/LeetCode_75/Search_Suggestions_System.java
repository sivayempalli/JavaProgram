package LeetCode_75;

import java.util.*;

public class Search_Suggestions_System {
    public static void main(String[] args) {

    }
}

class Search_Suggestions_System_Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {

        List<List<String>> results = new ArrayList<>();
        Arrays.sort(products);

//        HashSet<String> visited = new HashSet<>(Arrays.asList(products));
//
//        for (int i = 0; i < searchWord.length(); i++) {
//            List<String> currWords = new ArrayList<>();
//            for (int j = 0; j < products.length; j++) {
//                if (visited.contains(products[j]) && i < products[j].length() && searchWord.charAt(i) == products[j].charAt(i)) {
//                    if (currWords.size() + 1 <= 3) {
//                        currWords.add(products[j]);
//                    }
//                }else  {
//                    visited.remove(products[j]);
//                }
//            }
//            results.add(currWords);
//
//        }
//        return results;

        int left = 0;
        int right = products.length-1;


        for(int i=0; i<searchWord.length(); i++){
            List<String> currWords = new ArrayList<>();
            while (left <= right && products[left].charAt(i) != searchWord.charAt(i)){
                left++;
            }

            while (left <= right && products[right].charAt(i) != searchWord.charAt(i)){
                right--;
            }

            for(int j=left; j<=right; j++){
                currWords.add(products[j]);
            }

            results.add(currWords);
        }



        return  results;

    }
}
