class Solution {
    public int compress(char[] chars) {
        String result="";
        int i=0;
        while(i<chars.length){
            char current=chars[i];
            int count=0;

            while(i<chars.length && chars[i]==current){
                count++;
                i++;
            }
            result=result+current;
            if(count>1){
                result=result+count;
            }
        }
        for(int j=0;j<result.length();j++){
            chars[j]=result.charAt(j);
        }
        return result.length();
    }
}