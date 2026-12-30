class Solution {
    public String kthDistinct(String[] arr, int k) {
        ArrayList<String> arr1= new ArrayList<>();
        ArrayList<String> arr2= new ArrayList<>();
        for(String str: arr)
        {
            if(arr1.contains(str))
            {
                if(!arr2.contains(str))
                  arr2.add(str);
            }
            else
            {
                arr1.add(str);
            }
        }
        for(String s: arr2)
        {
            if(arr1.contains(s))
            {
                arr1.remove(s);
            }
        }
        if(arr1.size()>=k)
           return arr1.get(k-1);
        return "";
    }
}