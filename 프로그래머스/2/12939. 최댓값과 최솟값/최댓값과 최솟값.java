import java.util.*;

class Solution {
    public String solution(String s) {
        
        int min = 99_999_999;
        int max = -99_999_999;
        
        String[] arr = s.split(" ");
        for (int i=0; i<arr.length-1; i++){
            
            int compA = Integer.parseInt(arr[i]);
            int compB = Integer.parseInt(arr[i+1]);
            int compMin = Math.min(compA, compB);
            int compMax = Math.max(compA, compB);
            
            if (min > compMin) min = compMin;
            if (max < compMax) max = compMax;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(min);
        sb.append(" ");
        sb.append(max);
        
        return sb.toString();
    }
}