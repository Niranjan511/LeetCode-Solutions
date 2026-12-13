class Solution {
    public int addDigits(int num) {
        if(num<=0){
            return 0;
        }

    else{

        while(num>=10){
        int sum =0;
            while (num!=0){
            int r=num%10;
            sum+=r;
            num/=10;
          }
        num = sum;
        }
        return num;

    }
}
}
