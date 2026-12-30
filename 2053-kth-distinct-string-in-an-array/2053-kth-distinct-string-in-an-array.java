class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String,Integer>map=new HashMap<>();
        ArrayList<String>res=new ArrayList<>();
        for(String i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(String a:arr){
            if(map.get(a)==1){
               k--;
            }
            if(k==0){
                return a;
            }

        }
        return "";
        
    }
}