class ReverseString {

    String reverse(String s) {
        int left=0;
        int right = s.length();
        String result="";
        for(int i=0;i<s.length();i++){
            result+=s.charAt(s.length()-i-1);
        }
        return result;
    }
  
}
