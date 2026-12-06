class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int l=strs.length;
        HashMap<String,List<String>> mp=new HashMap<>();
        for(String s:strs){
            char ch[]=s.toCharArray();
            Arrays.sort(ch);
            String st=new String(ch);
            mp.computeIfAbsent(st,k->new ArrayList()).add(s);
            
        }
        return new ArrayList<>(mp.values());
        
    }
}