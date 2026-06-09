package leetcodequestion.arrayquestion;

import java.util.ArrayList;
import java.util.List;

public class PascalTraingle_118 {

    static  List<List<Integer>> generate(int numRows){
        List<List<Integer>> traiangle = new ArrayList<>();
        //outerloop
        for(int i=0;i<numRows;i++){
            List<Integer> row = new ArrayList<>();
            //Inner loop to fill each row
            for(int j=0;j<=i;j++){

                if(j==0 || j==i){
                    row.add(1);
                }else{

                    List<Integer> prevRow = traiangle.get(i-1);
                    int left = prevRow.get(j-1);
                    int right = prevRow.get(j);
                    int val = left + right;
                    row.add(val);
                    //sum of above two elements ---> ye shortcut hai
//                    int val = traiangle.get(i-1).get(j-1) + traiangle.get(i-1).get(j);
//                    row.add(val);
                }
            }
            traiangle.add(row);
        }
        return traiangle;
    }

    public static void main(String[] args) {
        int numRows = 5;
        List<List<Integer>> result = generate(numRows);
        System.out.println(result);

    }
}
