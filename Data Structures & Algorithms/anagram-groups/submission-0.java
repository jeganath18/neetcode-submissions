class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] arr=strs[i].toCharArray();
            Arrays.sort(arr);
            String val=new String(arr);
            if(map.containsKey(val)){
                map.get(val).add(strs[i]);
            }
            else{
                map.put(val,new ArrayList<>());
                map.get(val).add(strs[i]);
            }
        }
        return new ArrayList<>(map.values());
    }
}