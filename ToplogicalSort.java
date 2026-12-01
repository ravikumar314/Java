import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.lang.reflect.Array;
import java.util.*;

public class ToplogicalSort {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int e = scanner.nextInt();

        int[][] edges = new int[e][2];

        for(int[] edge : edges){
            edge[0] = scanner.nextInt();
            edge[1] = scanner.nextInt();
        }

        Solution solution = new Solution();

        System.out.println(solution.topoSort(n, edges));
    }
}


class Solution {
    public ArrayList<Integer> topoSort(int V, int[][] edges) {
        // code here
        
        // declare graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        
        // intialize
        for(int i = 0; i < V; i++){
            graph.put(i, new ArrayList<>());
        }
        
        
        // Build graph
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            
            graph.get(u).add(v);
        }
        
        Deque<Integer> stk = new ArrayDeque<>();
        boolean[] visited = new boolean[V];
        
        for(int i = 0; i < V; i++){
            
            if(!visited[i])
                dfs(graph, i, visited, stk);
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        
        while(!stk.isEmpty()){
            result.add(stk.pop());
        }
        
        
        return result;
        
    }
    
    public void dfs(Map<Integer, List<Integer>> graph, int src, boolean[] visited, Deque<Integer> stk){
        
        if(visited[src]) return;
        
        visited[src] = true;
        
        for(int nbr : graph.get(src)){
            
            if(!visited[nbr])
                dfs(graph, nbr, visited, stk);
        }
        
        stk.push(src);
    }
}
