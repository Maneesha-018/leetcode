class Solution {

    public String reverseWords(String s) {
        String [] arr = s.split(" ");
        String result = "";
        for(int i=0; i<arr.length;i++){
            String word = arr[i];
            for(int j=word.length()-1;j>=0;j--){
                result = result + word.charAt(j);
            }
            if(arr[i] == arr[arr.length-1]){
                break;
            }
            else{
                result = result + " ";
            }
        }
        return result;
    }
}