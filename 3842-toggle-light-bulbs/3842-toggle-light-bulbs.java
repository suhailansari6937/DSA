class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li = new ArrayList<>();
        int[]freq = new int[101];
        for(int i =0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        for(int i=0;i<101;i++){
            if(freq[i]%2==1) li.add(i);
        }
        Collections.sort(li);
        return li;
    }
}