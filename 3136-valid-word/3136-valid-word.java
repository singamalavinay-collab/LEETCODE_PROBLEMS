class Solution {
    public boolean isValid(String word) {
        int n=word.length();
        if(n<3)
        {
            return false;
        }
        String vowels = "aeiouAEIOU";
    String consonants = "bcdfghjklmnpqrstvwxyzBCDFGHJKLMNPQRSTVWXYZ";
    String numbers = "0123456789";
    String characters = vowels + consonants + numbers;
      boolean vowel = false;
    boolean consonant = false;
    for(int i=0;i<n;i++)
    {
        String ch=String.valueOf(word.charAt(i));
        if(!characters.contains(ch))
        {
            return false;
        }
        if(vowels.contains(ch))
        {
            vowel=true;
        }
        if(consonants.contains(ch))
        {
            consonant=true;
        }
    }
    return vowel&&consonant;
        
    }
}