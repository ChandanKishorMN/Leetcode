class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];

        for(int i=0;i<bulbs.size();i++){
            int bulb=bulbs.get(i);
            isOn[bulb]=!isOn[bulb];
        }
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(isOn[i]){
                result.add(i);
            }
            }
        return result;

    }
}