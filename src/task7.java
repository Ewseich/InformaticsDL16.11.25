import java.util.*;
class task5 {
    static int[][] graph;
    static int[] dist;
    static boolean[] used;
    static int[] prices;
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        graph = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                graph[i][j] = -1;
            }
        prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt()-1;
            int y = sc.nextInt()-1;
            graph[x][y] = prices[x];
            graph[y][x] = prices[y];
        }
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                System.out.print(graph[i][j] + " ");
//            }
//            System.out.println();
//        }
        used = new boolean[n];
        dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE/2);
        dejcstra(0);
//         System.out.println(Arrays.toString(dist));
        if (dist[n-1] != Integer.MAX_VALUE/2) System.out.println(dist[n-1]);
        else System.out.println(-1);

    }
    public static void dejcstra (int start) {
        dist[start] = 0;
        for (int i = 0; i < n; i++) {
            int imin = -1;
            for (int j = 0; j < n; j++) {
                if (!used[j] && (imin == -1 || dist[j] < dist[imin]))
                    imin = j;
            }
            used[imin] = true;
            for (int j = 0; j < n; j++) {
                if (!used[j] && graph[imin][j] != -1) {
                    dist[j] = Math.min(dist[j], (dist[imin] + graph[imin][j]));
                }
            }
        }

    }
}