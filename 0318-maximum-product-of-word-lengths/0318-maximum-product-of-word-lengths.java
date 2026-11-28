class Solution {
    public int maxProduct(String[] words) {
        
        int product = 0;

        for(int i = 0 ; i<words.length -1 ; i++){
           HashSet<Character> list = new HashSet<>();
            int length = words[i].length();

            for(int o = 0 ; o<words[i].length() ; o++){
                list.add(words[i].charAt(o));
            }
            for(int j = i+1 ; j<words.length ; j++){
                boolean isfound = false ;
                for(int k = 0 ; k<words[j].length();k++){
                    if(list.contains(words[j].charAt(k))){
                        isfound = true;
                        break;
                    }
                }
                if(!isfound){
                    int pro = length * words[j].length();
                    product = Math.max(product,pro);

                }
               
                
            }
        }

        return product;
        
    }
}