class Solution {
    public void reverseString(char[] s) {
        int j = 0;
        char [] arr = new char[s.length];
        for(int i=s.length-1;i>=0;i--){
            arr[j] = s[i];
            j++;
        }    
        for(int i=s.length-1;i>=0;i--){
            s[i] = arr[i];
        }
    }
}