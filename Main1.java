import java.util.*;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        bfs(graph, n);
        System.out.println();
        levelOrder(graph,n);
        System.out.println();
        DallNode(graph,n);
    }

    public static void levelOrder(ArrayList<ArrayList<Integer>> graph, int n) {
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[n];

        q.add(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int u = q.remove();
                System.out.print(u + " ");

                for (int v : graph.get(u)) {
                    if (visited[v] == false) {
                        visited[v] = true;
                        q.add(v);
                    }
                }
            }
            System.out.println();
        }
    }

    public static void bfs(ArrayList<ArrayList<Integer>> graph, int n) {
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[n];

        q.add(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int u = q.remove();
            System.out.println(u);

            for (int v : graph.get(u)) {
                if (visited[v] == false) {
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
    }

    public static void DallNode(ArrayList<ArrayList<Integer>> graph, int n) {
        Queue<Integer> q = new LinkedList<>();
        int dist[] = new int[n];

        Arrays.fill(dist, -1);

        q.add(0);
        dist[0] = 0;

        while (!q.isEmpty()) {
            int u = q.remove();

            for (int v : graph.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }

        for(int i=0; i<dist.length; i++){
            System.out.print(dist[i]+" ");
        }
    }
}