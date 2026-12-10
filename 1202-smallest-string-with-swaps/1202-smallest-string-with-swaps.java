class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        // focus on the text in bold. ANY NUMBER OF TIMES.
        // This means bubble sort based swapping will also work for indices that are CONNECTED to each other
        // CONNECTED -> DSU
        int n = s.length();
        DisjointSet ds = new DisjointSet(n);
        for(List<Integer> pair : pairs)
        {
            ds.union(pair.get(0), pair.get(1));
        }
        var groups = ds.getGroups();
        char[] originalString = s.toCharArray();
        for(List<Integer> group : groups)
        {
            char[] chars = new char[group.size()];
            int it = 0;
            // subsequence of indices that belong to the same group
            for(int idx : group)
            {
                chars[it] = originalString[idx];
                it++;
            }
            // smallest possible subsequence of indices that belong to the same group as we have sorted it
            Arrays.sort(chars);
            it = 0;
            // update the actual string with the smallest possible subsequence
            for(int idx : group)
            {
                originalString[idx] = chars[it];
                it++;
            }
        }
        return new String(originalString);
    }
    class DisjointSet
    {
        int[] parent;
        int[] size;
        public DisjointSet(int n)
        {
            parent = new int[n];
            size = new int[n];
            for(int i=0; i<n; i++)
            {
                parent[i] = i;
            }
            Arrays.fill(size,1);
        }
        private int findParent(int u)
        {
            return parent[u] = (parent[u] == u ? u : findParent(parent[u]));
        }
        public void union(int u, int v)
        {
            int uParent = findParent(u);
            int vParent = findParent(v);
            if(uParent == vParent)
            {
                return;
            }
            if(size[uParent] >= size[vParent])
            {
                parent[vParent] = uParent;
                size[uParent] += size[vParent];
            }
            else
            {
                parent[uParent] = vParent;
                size[vParent] += size[uParent];
            }
        }
        public List<List<Integer>> getGroups()
        {
            ArrayList<List<Integer>> groups = new ArrayList<>();
            HashMap<Integer,ArrayList<Integer>> parentToChildMap = new HashMap<>();
            for(int i=0; i<parent.length; i++)
            {
                int p = findParent(i);
                // System.out.println(p+" "+i);
                if(!parentToChildMap.containsKey(p))
                {
                    ArrayList<Integer> children = new ArrayList<>();
                    children.add(i);
                    parentToChildMap.put(p,children);
                }
                else
                {
                    parentToChildMap.get(p).add(i);
                }
            }
            groups.addAll(parentToChildMap.values());
            return groups;
        }
    }
}