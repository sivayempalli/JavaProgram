package LeetCode_75;

import Lec30.P;

public class Merge_Strings_Alternately {
    public static void main(String[] args) {

    }
}

class Merge_Strings_Alternately_Solution {
    public String mergeAlternately(String word1, String word2) {

        int i = 0;
        int j = 0;
        int currLen = 0;
        StringBuilder stringBuilder = new StringBuilder();

        int word1Len = word1.length();
        int word2Len = word2.length();


        while(i < word1Len && j < word2Len){

            if(currLen%2 == 0) {
                stringBuilder.append(word1.charAt(i));
                i++;
            }
            else{
                stringBuilder.append(word2.charAt(j));
                j++;
            }

            currLen++;
        }

        while(i < word1Len){
            stringBuilder.append(word1.charAt(i));
            i++;
            currLen++;
        }

        while(j < word2Len){
            stringBuilder.append(word2.charAt(j));
            j++;
            currLen++;
        }

        return  stringBuilder.toString();
    }
}