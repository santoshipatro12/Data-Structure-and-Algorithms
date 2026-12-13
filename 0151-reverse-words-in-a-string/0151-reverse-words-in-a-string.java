class Solution {
    public String reverseWords(String s) {

       char []arr = s.toCharArray();

       int n = s.length();
       int i=0;

       int index =0;

       while(i < n){
        while(i<n && arr[i]==' '){
            i++;
        }
        while(i<n && arr[i]!=' '){
            arr[index++] = arr[i++];
        }
        while(i<n && arr[i]==' '){
            i++;
        }
        if(i<n){
            arr[index++] =' ';
        }
       } 
       reverse(arr,0, index-1);

       int start =0;
       for(int end =0; end<= index; end++){
        if(end==index || arr[end]==' '){
            reverse(arr, start, end-1);
            start = end+1;
        }
       }
       
       return new String(arr, 0, index);

    }
    public void reverse ( char []arr, int left, int right){
        while(left < right){
            char temp = arr[left];
            arr[left]= arr[right];
            arr[right]= temp;

            left++; right--;
        }
    }
}