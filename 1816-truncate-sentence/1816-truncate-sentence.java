class Solution {
    public String truncateSentence(String s, int k) {
        int b = 0;
        int j=0;
        String [] arr = new String [k];
        for(int i=0; i<s.length();i++){
            if(s.charAt(i)==' '){
                arr[j] = s.substring(b,i);
                b = i+1;
                j++;
                if(j==k){
                break;
                }
            }
        }
        if(j<k){
            arr[j] = s.substring(b);
        }
        return String.join(" ",arr);
    }
}