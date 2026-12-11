package LeetCode_75;

public class Minimum_Flips_To_Make_A_OR_B_Equal_To_C {
    public static void main(String[] args) {

    }
}

class Minimum_Flips_To_Make_A_OR_B_Equal_To_C_Solution {
    public int minFlips(int a, int b, int c) {

        int flipCount = 0;

        while(c > 0 || a > 0 || b > 0){
            System.out.println(a+"  "+b+"  "+c);
            int aByte = a&1;
            int bByte = b&1;

            int cByte = c&1;

            if(cByte == 1){
                if(aByte == 0 && bByte == 0){
                    flipCount++;
                }
            }else{
                if(aByte == 1){
                    flipCount++;
                }

                if(bByte == 1){
                    flipCount++;
                }
            }

            a = a>>1;
            b = b>>1;
            c = c>>1;

        }


        return  flipCount;

    }
}
