class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length())return false;
        int []arr = new int[26];
        for(int i = 0;i<s.length();i++){
            char a = s.charAt(i);
            char b = t.charAt(i);
            arr[a-'a']++;
            arr[b-'a']--;
        }

        for(char c : t.toCharArray()){
            if(arr[c-'a']!=0)return false;
        }
        return true;
    }
}