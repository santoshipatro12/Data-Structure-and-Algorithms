class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        
        List <String> result = new ArrayList <>();

        int n =words.length;
        int i=0;

        while(i < n){
           int j=i;
           int lineLength =0;

           while(j < n  && lineLength + words[j].length() + (j-i) <= maxWidth ) {

            lineLength += words[j].length();
            j++;
           }
            int numberOfWords = j-i;
            int gaps = numberOfWords -1;
            int totalSpaces = maxWidth - lineLength;

            StringBuilder sb = new StringBuilder();


            if(j==n || numberOfWords ==1 ){
                for(int k=i ; k<j ; k++){
                    sb.append(words[k]);

                    if(k < j-1){
                        sb.append(" ");
                    }

                }
                while(sb.length() < maxWidth){
                    sb.append(" ");
                }
            }else{
                int spacesPerGap = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for(int k= i; k<j; k++){
                    sb.append(words[k]);

                    if(k< j-1){
                        int spaces = spacesPerGap;

                        if(extraSpaces > 0){
                            spaces++;
                            extraSpaces--;
                        }
                        for(int s=0; s< spaces; s++){
                            sb.append(" ");
                        }
                    }
                }
            }
            result.add(sb.toString());

            i=j;
           
        }


        return result;
    }
}