
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N;
    static int[][] map;
    static int[][] dp;
    static int INF = 987654321;
    public static void main(String[] args) throws NumberFormatException, IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       N = Integer.parseInt(br.readLine());
       map = new int[N][N];
       for(int i = 0; i < N; i++) {
    	   StringTokenizer st = new StringTokenizer(br.readLine());
    	   for(int j = 0; j < N; j++) {
    		   map[i][j] = Integer.parseInt(st.nextToken());
    	   }
       }
       
       dp = new int[N][1<<N];
       for(int i = 0; i < N; i++) {
    	   Arrays.fill(dp[i], -1);    	   
       }
       System.out.println(dfs(0, 1));
       
    }
    
    private static int dfs(int node, int visited) {
    	if(dp[node][visited] != -1) return dp[node][visited];
    	if(visited == (1 << N)-1) return dp[node][visited] = map[node][0] != 0? map[node][0] : INF;
    	
    	dp[node][visited] = INF;
    	for(int i = 0; i < N; i++) {
    		if(map[node][i] == 0) continue;
    		
    		if((visited & (1 << i)) != 0) continue;
    		
    		dp[node][visited] = Math.min(dp[node][visited], dfs(i, visited | 1 << i) + map[node][i]);
    		
    	}
    	
    	
    	
    	return dp[node][visited];
    }
}