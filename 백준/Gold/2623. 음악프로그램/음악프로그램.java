import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int[] indegree = new int[N];
		List<Integer>[] list = new ArrayList[N];
		for(int i = 0; i < N; i++) {
			list[i] = new ArrayList<>();
		}
		
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int cnt = Integer.parseInt(st.nextToken());
			int prev = -1;
			for(int j = 0; j < cnt; j++) {
				int b = Integer.parseInt(st.nextToken())-1;
				if(j != 0) {
					indegree[b]++;
					list[prev].add(b);					
				}
				prev = b;
			}
		}
		Queue<Integer> q = new ArrayDeque<>();
		for(int i = 0; i < N; i++) {
			if(indegree[i] == 0)
				q.add(i);
		}
		
		boolean[] visited = new boolean[N];
		StringBuilder sb = new StringBuilder();
		while(!q.isEmpty()) {
			int cur = q.poll();
			visited[cur] = true;
			sb.append((cur+1) + "\n");
			for(int next : list[cur]) {
				indegree[next]--;
				if(indegree[next]== 0)
					q.add(next);
			}
		}
		boolean state = false;
		for(int i = 0; i < N; i++) {
			if(!visited[i]) {
				state = true;
			}
		}
		if(state) {
			System.out.println(0);
		} else {
			System.out.println(sb);
		}
		
	}
}

