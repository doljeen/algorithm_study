import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Solution {
	public static char[][] map;
	public static boolean[][] visited;
	public static int[] dx = {1, -1, 0, 0};
	public static int[] dy = {0, 0, 1, -1};
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		for(int tc = 1; tc <= 10; tc++) {
			int T = Integer.parseInt(br.readLine());
			map = new char[16][16];
			visited = new boolean[16][16];
			int startR = 0;
			int startC = 0;
			for(int i = 0; i < 16; i++) {
				String str = br.readLine();
				map[i] = str.toCharArray();
				for(int j = 0; j < 16; j++) {
					if(map[i][j] == '1') {
						visited[i][j] = true;
					}
					if(map[i][j] == '2') {
						startR = i;
						startC = j;
					}
				}
			}
			
			System.out.println("#" + tc + " " + bfs(startR, startC));
			
		}
	}
	private static int bfs(int row, int col) {
		Queue<int[]> q = new ArrayDeque<>();
		q.add(new int[] {row, col});
		visited[row][col] = true;
		while(!q.isEmpty()) {
			int[] cur = q.poll();
			int curR = cur[0];
			int curC = cur[1];
			for(int i = 0; i < 4; i++) {
				int nr = curR + dx[i];
				int nc = curC + dy[i];
				if(map[nr][nc] == '3') return 1;
				if(nr < 0 || nr >= 16 || nc < 0 || nc >= 16 || visited[nr][nc]) continue;
				visited[nr][nc] = true;
				q.add(new int[] {nr, nc});
			}
		}
		return 0;
	}
	

}
