class Trie {
    class TrieNode{
        TrieNode children[]=new TrieNode[26];
        boolean isEndOfWord=false;
    }

    public TrieNode root;
    public Trie() {
        root=new TrieNode();
    }
    
    public void insert(String word) {
        TrieNode node=root;
        for(char ch:word.toCharArray()){
            int index=ch-'a';
            if(node.children[index]==null){
                node.children[index]=new TrieNode();
            }
            node=node.children[index];
        }
        node.isEndOfWord=true;
    }
    
    public boolean search(String word) {
        TrieNode node=traverse(word);
        return node!=null && node.isEndOfWord;
    }
    
    public boolean startsWith(String prefix) {
        return traverse(prefix)!=null;
    }

    public TrieNode traverse(String s){
        TrieNode node=root;
        for(char ch:s.toCharArray()){
            int index=ch-'a';
            if(node.children[index]==null)
                return null;
            node=node.children[index];
        }
        return node;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */