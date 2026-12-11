package LeetCode_75;

import java.util.HashMap;
import java.util.Map;

public class Equal_Row_And_Column_Pairs {
    public static void main(String[] args) {

    }
}

class Equal_Row_And_Column_Pairs_Solution {
    public int equalPairs(int[][] grid) {

        Map<Integer,String> rowMap = new HashMap<>();
        Map<Integer,String> colMap = new HashMap<>();

        int n = grid.length;

        for(int i=0; i<n; i++){
            StringBuilder strRow = new StringBuilder();
            StringBuilder strCol = new StringBuilder();
            for(int j=0; j<n; j++){
                strRow.append(grid[i][j]);
                strRow.append('#');

                strCol.append(grid[j][i]);
                strCol.append('#');
            }
            rowMap.put(i,strRow.toString());
            colMap.put(i,strCol.toString());
        }

        int count = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){

                String entireRow = rowMap.get(i);
                String entireCol = colMap.get(j);

                if(entireRow.equals(entireCol)){
                    count++;
                }

            }
        }

        return  count;

    }
}
