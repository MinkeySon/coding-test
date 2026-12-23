function solution(n){
    
    let answer = 0;
    let size = String(n).length;
    
    for (let i=size-1; i>=0; i--){
        answer += Math.floor(n / 10**i);
        n = n % 10**i;
    }
    
    return answer;
}