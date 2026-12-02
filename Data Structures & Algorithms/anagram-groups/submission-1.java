class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList();
        HashMap<String ,List<String>> hashmap = new HashMap<>();

        for(String str:strs){
           
           char[] charArray = str.toCharArray();
           Arrays.sort(charArray);
           String key = new String(charArray);

           if(hashmap.containsKey(key)){
            hashmap.get(key).add(str);
           }
           else {
            List<String> list= new ArrayList<>();
            list.add(str);
            hashmap.put(key,list);

          }
        }
    result.addAll(hashmap.values());
    return result;
    }
}
