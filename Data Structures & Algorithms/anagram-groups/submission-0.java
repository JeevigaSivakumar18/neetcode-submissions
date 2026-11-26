class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String str = strs[i];
            char[] strArr = str.toCharArray();
            Arrays.sort(strArr);
            String res = new String(strArr);
            if(map.containsKey(res)){
                map.get(res).add(str);
            }else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(res,list);
            }
        }
        List<List<String>> lis = new ArrayList<>();
        for(Map.Entry<String,List<String>> entry : map.entrySet()){
            lis.add(entry.getValue());
        }
        return lis;
    }
}
