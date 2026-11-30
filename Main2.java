import java.util.*;

public class Main2 {
    static class Pair {
        int first, second;

        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int sr = sc.nextInt();
        int scol = sc.nextInt();

        int[][] dist = new int[n][m];

        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        Queue<Pair> q = new LinkedList<>();

        int[] dx = {0, 1};
        int[] dy = {1, 0};

        q.add(new Pair(sr, scol));
        dist[sr][scol] = 0;

        while (!q.isEmpty()) {
            Pair p = q.poll();
            int i = p.first;
            int j = p.second;

            for (int k = 0; k < 2; k++) {
                int ni = i + dx[k];
                int nj = j + dy[k];

                if (ni < n && nj < m && dist[ni][nj] == -1) {
                    dist[ni][nj] = dist[i][j] + 1;
                    q.add(new Pair(ni, nj));
                }
            }
        }

        for (int[] row : dist) {
            System.out.println(Arrays.toString(row));
        }
    }
}