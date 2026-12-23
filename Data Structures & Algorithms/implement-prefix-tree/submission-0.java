class PrefixTree {
    PrefixTree[] arr;
    boolean isEnd;
    public PrefixTree() {
        arr = new PrefixTree[26];
    }

    public void insert(String word) {
        PrefixTree temp = this;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(temp.arr[idx] == null){
                temp.arr[idx] = new PrefixTree();
            }
            temp = temp.arr[idx];
        }
        temp.isEnd = true;
    }

    public boolean search(String word) {
        PrefixTree temp = this;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(temp.arr[idx] == null) return false;
            temp = temp.arr[idx];
        }
        return temp.isEnd;
    }

    public boolean startsWith(String prefix) {
        PrefixTree temp = this;
        for(int i = 0; i<prefix.length(); i++){
            int idx = prefix.charAt(i) - 'a';
            if(temp.arr[idx] == null) return false;
            temp = temp.arr[idx];
        }
        return true;
    }
}
