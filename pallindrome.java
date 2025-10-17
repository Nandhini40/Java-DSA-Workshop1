class palindrome {
    public static boolean isPalindrome(String str, int start,int end) {
        //base case
        if(start >= end)return true;
        if(str.charAt(start) !=str.charAt(end)){
            return false;
        }
        return isPalindrome(str, start+1, end-1);   
    }
    public static void main(String[] args) {
        String str = "racecar";
        System.out.println(is Pallindrome(str, start:0, str.length()-1));
    }
}