import java.util.*;
class task6 {
    static int[][] graph;
    static int[] dist;
    static int[] path;
    static boolean[] used;
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int start = sc.nextInt()-1;
        int finish = sc.nextInt()-1;
        graph = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        used = new boolean[n];
        dist = new int[n];
        path = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE/2);
        for (int i = 0; i < n; i++) {
            path[i] = -1;
        }
        dejcstra(start);
//         System.out.println(Arrays.toString(path));
        if (dist[finish] != Integer.MAX_VALUE/2) {
//            StringBuilder res = new StringBuilder();
//            for (int i = finish; i != -1; i = path[i]) {
//                res.append(i+1).append(" ");
//            }
//            System.out.println(res.reverse().toString().trim());
            ArrayList<Integer> respath = new ArrayList<>();
            for (int i = finish; i != -1; i = path[i]) {
                respath.add(i+1);
            }
            Collections.reverse(respath);
            System.out.println(Arrays.toString(respath.toArray()).replace("[", "").replace("]", "").replace(",", ""));
        }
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
                    int disttemp = dist[imin] + graph[imin][j];
                    if (disttemp < dist[j]) {
                        dist[j] = disttemp;
                        path[j] = imin;
                    }
                }
            }
        }

    }
}