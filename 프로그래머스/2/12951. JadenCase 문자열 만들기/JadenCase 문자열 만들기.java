import java.util.*;

class Solution {
    public String solution(String s) {
        
        String[] arr = s.split(" ", -1);
        String answer = "";
        
        for (int j=0; j<arr.length; j++){
            
            String[] tmpArr = arr[j].split("");
            
            for (int i=0; i<tmpArr.length; i++){
                if (i==0){
                    tmpArr[i] = tmpArr[i].toUpperCase();
                }else{
                    tmpArr[i] = tmpArr[i].toLowerCase();
                }
            }
            
            
            for (String ans : tmpArr){
                answer += ans;
            }
            
            if (j<arr.length-1){
                answer += " ";   
            }
        }
        
        return answer;
    }
}