import java.util.*;

public class HashMapCode {
    static class HashMap<K,V>{
        private class Node{
            K key;
            V value;

            public Node(K key, V value){
                this.key = key;
                this.value = value;
            }

        }

        private int n; //nodes
        private int N; // buckets
        private LinkedList<Node> buckets[];

        @SuppressWarnings ("unchecked")
        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0; i<4; i++){
                this.buckets[i] = new LinkedList<>();
            }
        }


        private int hashFunction(K key){ // 0 to N-1
            int  bi = key.hashCode();
            return Math.abs(bi) % N;
        }

        private int searchInLL(K key, int bi){
            LinkedList<Node> ll = buckets[bi];
            for(int i=0; i<ll.size(); i++){
                if(ll.get(i) == key){
                    return i; //di
                }
            }
            return -1;
        }

        private void rehash(){
            LinkedList<Node> oldBucket[] = buckets;
            buckets = new LinkedList[N*2];
            
            for(int i=0; i<N*2; i++){
                buckets[i] = new LinkedList();
            }
            for(int i=0; i<oldBucket.length; i++){
                LinkedList<Node> ll = oldBucket[i];
                for(int j=0; j<ll.size(); j++){
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        //Put function
        public void put(K key, V value){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                //key doesnt exist
                buckets[bi].add(new Node(key, value));
                n++;
            }
            else{
                //key exist
                Node node = buckets[bi].get(di);
                node.value = value;
            }

            double lambda = (double)n/N;
            if(lambda > 2.0) {
              rehash();
            }
        }

        //Get Function
        public V get(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                //key doesnt exist
                return null;
            }
            else{
                //key exist
                Node node = buckets[bi].get(di);
                return node.value;
            }
        }

        // Contains Key 
        public boolean containsKey(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                //key doesnt exist
                return false;
            }
            else{
                //key exist
                return true;
            }
        }

        // Remove V 
        public V remove(K key){
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if(di == -1){
                //key doesnt exist
                return null;
            }
            else{
                //key exist
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }

        // IsEmpty
        public boolean isEmpty(){
            return n == 0;
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();
            for(int i=0; i<buckets.length; i++){
                LinkedList<Node> ll = buckets[i];
                for(int j=0; j<ll.size(); j++){
                    Node node = ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }
    }

    public static void main(String args[]){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("China", 56);
        map.put("Mexico", 89);
       ArrayList<String> keys = map.keySet();
       for(int i=0; i<keys.size(); i++){
        System.out.println(keys.get(i)+" " + map.get(keys.get(i)));
       }
    }
}
