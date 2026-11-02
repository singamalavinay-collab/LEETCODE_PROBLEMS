class Solution {
    public boolean checkIfPangram(String sentence) {
        String s="abcdefghijklmnopqrstuvwxyz";
        for(int i=0;i<26;i++)
        {
            if(!sentence.contains(""+s.charAt(i)))
            {
                return false;
            }
        }
        return true;
        
    }
}