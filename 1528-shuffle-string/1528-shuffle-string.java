class Solution {
    public String restoreString(String s, int[] indices) {
        int n;
        char [] arr = new char[s.length()];
        for(int i=0;i<indices.length;i++){
            n = indices[i];
            arr[n] = s.charAt(i);
        }
        String sen = new String(arr);
        return sen; 
    }
}