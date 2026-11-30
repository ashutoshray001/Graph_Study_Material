import java.io.*;
import java.util.*;

public class Main3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[n + 1];
        int parent[] = new int[n + 1];

        q.add(1);
        vis[1] = true;
        parent[1] = -1;

        while(!q.isEmpty()) {
            int front = q.remove();

            for(int u : adj.get(front)) {
                if(!vis[u]) {
                    vis[u] = true;
                    parent[u] = front;
                    q.add(u);
                }
            }
        }

        if(!vis[n]) {
            System.out.println("IMPOSSIBLE");
        }
        else {
            ArrayList<Integer> path = new ArrayList<>();
            int curr = n;

            while(curr != -1) {
                path.add(curr);
                curr = parent[curr];
            }

            Collections.reverse(path);

            System.out.println(path.size());

            StringBuilder sb = new StringBuilder();
            for(int node : path) {
                sb.append(node).append(" ");
            }

            System.out.println(sb);
        }
    }
}