class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n1 =s.length();
        int n2 = t.length();
        if(n1>n2) return false;
        if(n1==1) return true;
        int []left = new int[n1];
        int [] right = new int[n1];
        Arrays.fill(left,-1);
        Arrays.fill(right,-1);
        int i=0,j=0;
        while(i<n1 && j<n2){
            if(s.charAt(i)==t.charAt(j)){
                left[i] = j;
                i++;
                j++;
            }
            else j++;
        }
        i=n1-1;j=n2-1;
        while(i>=0 && j>=0){
            if(s.charAt(i)==t.charAt(j)){
                right[i] = j;
                i--;
                j--;
            }
            else j--;
        }
     
        if(left[n1-1]!=-1) return true;
        for(int x=0;x<n1;x++){
            if(x==0){
                if(right[x+1]!=-1 && right[x+1]>=1) return true;
            }
            else if(x==n1-1){
                if(left[x-1]!=-1 && left[x-1]<=n2-2) return true;
            }
            else {
                if (left[x-1]!=-1 && right[x+1]!=-1 && right[x+1]- left[x-1]>=2) return true;
            }
        }
        return false;
    }
}