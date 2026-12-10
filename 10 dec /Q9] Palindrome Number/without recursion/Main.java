
class Solution {
    public boolean isPalindrome(int x) {

        if (x < 0) {
            return false;           
        }

        int ori = x;

        int temp=0;

  while(x>0){

int digit = x%10 ; // take the last digit 

temp = temp*10+digit;

 x=x/10;// remoev the last digit 
        }
 return temp == ori;    
}
}
