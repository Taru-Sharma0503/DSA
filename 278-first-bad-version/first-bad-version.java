/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start=1,middle,firstbad,min=n;
        boolean isbad;
        while(start<=n){
            middle=start+(n-start)/2;
            isbad=isBadVersion(middle);
            if(isbad){
               if(middle<min)
               min=middle;
               n=middle-1;
            }
            else{
                start=middle+1;
            } 
        }
        return min;
    }
}