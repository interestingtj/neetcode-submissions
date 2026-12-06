class PrefixTree {

    Map<Character, Map> map;
    public PrefixTree() {
        map=new HashMap<>();
    }

    public void insert(String word) {
        Map<Character, Map> mapCurrent = map;
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(!mapCurrent.containsKey(c)){
                Map<Character, Map> mapNext = new HashMap<>();
                mapCurrent.put(c,mapNext);
            }
            //move to next letter
            mapCurrent = mapCurrent.get(c);

        }
        //last letter
        mapCurrent.put('0',null);
    }

    public boolean search(String word) {
        Map<Character, Map> mapCurrent = map;
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(!mapCurrent.containsKey(c)){
                return false;
            }
            else{
                mapCurrent = mapCurrent.get(c);
            }
        }
        //last letter
        if(!mapCurrent.containsKey('0')){
            return false;
        }

        return true;

    }

    public boolean startsWith(String prefix) {
        Map<Character, Map> mapCurrent = map;
        for(int i=0;i<prefix.length();i++){
            char c=prefix.charAt(i);
            if(!mapCurrent.containsKey(c)){
                return false;
            }
            else{
                mapCurrent = mapCurrent.get(c);
            }
        }
        return true;
    }
}
