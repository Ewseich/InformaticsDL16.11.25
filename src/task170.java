import java.util.*;
class task170 {
    static int[][] graph;
    static int[] dist;
    static boolean[] used;
    static int n;
    static ArrayList<int[]>[] buses;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int start = sc.nextInt()-1;
        int finish = sc.nextInt()-1;
        graph = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                graph[i][j] = -1;
            }
        int m = sc.nextInt();
        buses = new ArrayList[m];
        for (int i = 0; i < m; i++) {
            buses[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt()-1;
            int st =  sc.nextInt();
            int y = sc.nextInt()-1;
            int ft = sc.nextInt();
            int [] bus = {x, st, y, ft};
            buses[x].add(bus);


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

        dejcstra(start);
//         System.out.println(Arrays.toString(dist));
        if (dist[finish] != Integer.MAX_VALUE/2) System.out.println(dist[finish]);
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
            for (int j = 0; j < buses[imin].size(); j++) {
                if (dist[imin] <= buses[imin].get(j)[1]) {
                    if(buses[imin].get(j)[3] < dist[buses[imin].get(j)[2]]){
                        dist[buses[imin].get(j)[2]] = buses[imin].get(j)[3];
                    }
                }
            }
        }

    }
}