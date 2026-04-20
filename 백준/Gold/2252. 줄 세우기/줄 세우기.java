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
		List<Integer>[] list = new ArrayList[N];
		int[] indegree = new int[N];
		for(int i = 0; i < N; i++) {
			list[i] = new ArrayList<>();
		}
		
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken())-1;
			int b = Integer.parseInt(st.nextToken())-1;
			indegree[b]++;
			list[a].add(b);
		}
		Queue<Integer> q = new ArrayDeque<>();
		for(int i = 0; i < N; i++) {
			if(indegree[i] == 0)
				q.add(i);
		}
		while(!q.isEmpty()) {
			int cur = q.poll();
			System.out.print((cur+1) + " ");
			for(int next : list[cur]) {
				indegree[next]--;
				if(indegree[next] == 0){
					q.add(next);
				}
			}
		}
		
	}
}

