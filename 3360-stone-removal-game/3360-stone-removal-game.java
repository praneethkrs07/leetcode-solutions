class Solution {
    public boolean canAliceWin(int n) {
       int take=10;
       boolean val = true;
       while(n>=take){
        n-=take;
        take--;
         val=!val;
       }
       return !val;
    }
}