class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        print(0, s, ans, list);
        return ans;
    }

    void print(int idx, String s, List<List<String>> ans, List<String> list){
        if(idx == s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i < s.length(); i++){
            if(isPalindrome(s, idx, i)){
                list.add(s.substring(idx, i+1));
                print(i+1, s, ans, list);
                list.remove(list.size()-1);
            }
        }
    }

    boolean isPalindrome(String s, int start, int end){
        while(start <= end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}