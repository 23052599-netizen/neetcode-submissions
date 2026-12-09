class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
          List<List<String>>res = new ArrayList<>();
        String[] sorted = new String[strs.length];
        for (int i = 0; i < strs.length; i++) {
              char[] ch = strs[i].toCharArray();
              Arrays.sort(ch);
              sorted[i] = new String(ch);
}

        boolean[]visited = new boolean[strs.length];
        for(int i = 0 ; i<strs.length ; i++){
            if(visited[i])continue;

            List<String>grp = new ArrayList<>();

            grp.add(strs[i]);
            visited[i] = true;
            for(int j = i+1 ; j<strs.length ; j++){
                if(!visited[j] && sorted[i].equals(sorted[j])){
                    grp.add(strs[j]);
                    visited[j] = true;
                }
            }
            res.add(grp);

        }
            return res;

     
        
    }
}
