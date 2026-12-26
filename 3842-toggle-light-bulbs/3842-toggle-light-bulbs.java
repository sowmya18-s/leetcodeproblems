class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        Arrays.fill(arr,0);
        List<Integer> list=new ArrayList<>();
        boolean flag=false;
        for(int a:bulbs){
            if(arr[a]==0){
                arr[a]=1;
            }
            else{
                arr[a]=0;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                list.add(i);
            }
        }
        return list;
    }
}