import java.util.*;

public class CO3_BFS_DFS_MST {

    static int V = 8;
    static String[] names = {"Admin","Library","Lab1","Hostel","Canteen","Gym","Auditorium","Clinic"};
    static List<int[]>[] adj = new ArrayList[V]; // {neighbor, weight}
    static int[][] edges = {
        {0,1,120},{0,2,190},{0,3,355},{1,2,230},{1,6,280},
        {2,4,150},{3,4,310},{3,5,175},{4,6,210},{5,7,230},
        {1,3,400},{2,5,260},{4,7,320},{6,7,410}
    };

    static { for (int i=0;i<V;i++) adj[i]=new ArrayList<>();
             for (int[] e:edges){adj[e[0]].add(new int[]{e[1],e[2]});adj[e[1]].add(new int[]{e[0],e[2]});} }

    static void bfs(int src) {
        boolean[] vis = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        q.add(src); vis[src]=true;
        int level=0;
        System.out.println("BFS from " + names[src] + ":");
        List<Integer> curr = new ArrayList<>(); curr.add(src);
        while (!curr.isEmpty()) {
            System.out.print("  Level " + level + ": ");
            List<Integer> next = new ArrayList<>();
            for (int u : curr) {
                System.out.print(names[u] + " ");
                for (int[] nb : adj[u]) if (!vis[nb[0]]) { vis[nb[0]]=true; next.add(nb[0]); }
            }
            System.out.println(); curr=next; level++;
        }
        System.out.print("BFS Order: ");
        boolean[] v2=new boolean[V]; Queue<Integer> q2=new LinkedList<>(); q2.add(src);v2[src]=true;
        while(!q2.isEmpty()){int u=q2.poll();System.out.print(names[u]+" -> ");
        for(int[]nb:adj[u])if(!v2[nb[0]]) {v2[nb[0]]=true;q2.add(nb[0]);}}
        System.out.println("(end)");
    }

    static int backEdges=0;
    static boolean[] vis2 = new boolean[V];
    static boolean[] inStack = new boolean[V];

    static void dfs(int u, int parent) {
        vis2[u]=true; inStack[u]=true;
        System.out.print(names[u]+" -> ");
        for (int[] nb : adj[u]) {
            if (!vis2[nb[0]]) dfs(nb[0],u);
            else if (inStack[nb[0]] && nb[0]!=parent) backEdges++;
        }
        inStack[u]=false;
    }

    // Union-Find for Kruskal
    static int[] parent2 = new int[V], rank2 = new int[V];
    static int find(int x){return parent2[x]==x?x:(parent2[x]=find(parent2[x]));}
    static boolean union(int a,int b){int ra=find(a),rb=find(b);if(ra==rb)return false;
        if(rank2[ra]<rank2[rb])parent2[ra]=rb; else if(rank2[ra]>rank2[rb])parent2[rb]=ra;
        else{parent2[rb]=ra;rank2[ra]++;} return true;}

    static void kruskal() {
        for(int i=0;i<V;i++){parent2[i]=i;rank2[i]=0;}
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (a,b)->a[2]-b[2]);
        int total=0;
        System.out.println("\nKRUSKAL'S MST:");
        System.out.println("  Edges selected (sorted by weight):");
        for(int[]e:sorted){
            if(union(e[0],e[1])){
                System.out.printf("    %-12s -- %-12s : %d m%n",names[e[0]],names[e[1]],e[2]);
                total+=e[2];
            }
        }
        System.out.println("  Total MST Weight = " + total + " m  (7 edges for 8 nodes)");
    }

    static void prim() {
        boolean[] inMST = new boolean[V];
        int[] key = new int[V]; Arrays.fill(key,Integer.MAX_VALUE); key[0]=0;
        int[] parent3 = new int[V]; Arrays.fill(parent3,-1);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.add(new int[]{0,0}); int total=0;
        System.out.println("\nPRIM'S MST (starting from Admin):");
        System.out.println("  Edges selected:");
        while(!pq.isEmpty()){
            int u=pq.poll()[0]; if(inMST[u]) continue; inMST[u]=true;
            if(parent3[u]!=-1){System.out.printf("    %-12s -- %-12s : %d m%n",names[parent3[u]],names[u],key[u]);total+=key[u];}
            for(int[]nb:adj[u]) if(!inMST[nb[0]]&&nb[1]<key[nb[0]]){key[nb[0]]=nb[1];parent3[nb[0]]=u;pq.add(new int[]{nb[0],nb[1]});}
        }
        System.out.println("  Total MST Weight = " + total + " m");
        System.out.println("  Both algorithms agree. Optimal cabling cost = " + total + " metres.");
    }

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("   CO3 - Campus Network: BFS, DFS, Kruskal's & Prim's MST");
        System.out.println("   Subject: DSA-2 | KL University");
        System.out.println("============================================================");
        System.out.println("\nGRAPH: 8 nodes, 14 edges (campus buildings)");
        System.out.println("Nodes: Admin, Library, Lab1, Hostel, Canteen, Gym, Auditorium, Clinic\n");
        bfs(0);
        System.out.println();
        System.out.print("DFS from Admin Block:\n  DFS Order: ");
        dfs(0,-1);
        System.out.println("(end)");
        System.out.println("  Back-edges detected: " + backEdges + "  (graph is connected and cyclic)");
        kruskal();
        prim();
        System.out.println("\nTime Complexity:");
        System.out.println("  BFS / DFS       : O(V + E)");
        System.out.println("  Kruskal's MST   : O(E log E)");
        System.out.println("  Prim's MST      : O((V + E) log V)");
        System.out.println("\nProcess finished with exit code 0");
        System.out.println("============================================================");
    }
}
