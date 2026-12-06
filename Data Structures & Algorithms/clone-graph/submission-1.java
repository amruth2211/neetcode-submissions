/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    private Node cloneUtil(Node node, Map<Node, Node> mp) {
        //In the DFS we use stack with recursive first we check and add in the 
        //visited array or the visited map for the graphs and post then we iterate 
        //the neighbours and check then we check if it is not visited. we iterate 
        //with that neighbour along with 
        Node newNode = new Node(node.val);
        mp.put(node, newNode);

        for(Node n: node.neighbors){
            if(!mp.containsKey(n)){
                newNode.neighbors.add(cloneUtil(n, mp));
            } else {
                newNode.neighbors.add(mp.get(n));
            }
        }
        return newNode;
    }



    public Node cloneGraph(Node node) {
        //we will be trying to solve this problem by using traversing checking 
        //through all the nodes recursively and again which is DFS we can have 
        //tracked of what is visited and then add it to the new clone graph, but one 
        //limitation if we just have a single boolean visited array, wwhen we want to 
        //get the clones element it is difficult to get that. so, we use hashmap
        if(node == null){
            return null;
        }
        HashMap<Node, Node> mp = new HashMap<>();

        //DFS
        // return cloneUtil(node, mp);    

        //BFS
        Queue<Node> q = new LinkedList<>();
        mp.put(node, new Node(node.val));
        q.add(node);

        while(!q.isEmpty()){
            Node curr = q.poll();
            for(Node ne: curr.neighbors){
                if(!mp.containsKey(ne)){
                    mp.put(ne, new Node(ne.val));
                    q.add(ne);
                }
                mp.get(curr).neighbors.add(mp.get(ne));
            }
        }
        return mp.get(node);
    }
}