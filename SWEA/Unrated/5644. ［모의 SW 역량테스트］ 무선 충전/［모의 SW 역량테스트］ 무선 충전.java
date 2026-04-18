import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Solution {
	static class Pos{
		int col, row, C, P;

		public Pos(int row, int col, int c, int p) {
			super();
			this.row = row;
			this.col = col;
			C = c;
			P = p;
		}
	}
	public static int[] dx = {0, -1, 0, 1, 0};
	public static int[] dy = {0, 0, 1, 0, -1};
	public static int M, A, maxSum;
	public static int[] userA, userB;
	public static List<Pos> list;
	public static int[][] map;
	// 충전소 저장할 리스트
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		for(int tc = 1; tc <= T; tc++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			M = Integer.parseInt(st.nextToken());
			A = Integer.parseInt(st.nextToken());
			userA = new int[M];
			userB = new int[M];
			maxSum = 0;
			map = new int[10][10];
			list = new ArrayList<>();
			st = new StringTokenizer(br.readLine());				
			for(int i = 0; i < M; i++) {
				userA[i] = Integer.parseInt(st.nextToken());
			}
			st = new StringTokenizer(br.readLine());				
			for(int i = 0; i < M; i++) {
				userB[i] = Integer.parseInt(st.nextToken());
			}
			for(int i = 0; i < A; i++) {
				st = new StringTokenizer(br.readLine());
				int col = Integer.parseInt(st.nextToken())-1;
				int row = Integer.parseInt(st.nextToken())-1;
				int C = Integer.parseInt(st.nextToken());
				int P = Integer.parseInt(st.nextToken());
				list.add(new Pos(row, col, C, P));
			}
			
			move();
			System.out.println("#" + tc + " " + maxSum);
		}
	}
	
	public static int combi(boolean[] visited, int row, int col) {
		int value= 0;
		for(int i = 0; i < A; i++) {
			if(visited[i]) continue;
			if(Math.abs(list.get(i).row - row) + Math.abs(list.get(i).col - col) <= list.get(i).C) {
				value = list.get(i).P;
				return value;
			}
		}
		return 0;
	}
	public static int charger(int Arow, int Acol, int Brow, int Bcol) {
		boolean[] visited = new boolean[A];
		int max = 0;
		int Avalue = 0;
		int Bvalue = 0;
		
		for(int i = 0; i < A; i++) {
			int temp = 0;
			boolean isA = Math.abs(list.get(i).row - Arow) + Math.abs(list.get(i).col - Acol) <= list.get(i).C;
			for(int j = 0; j < A; j++) {
				boolean isB = Math.abs(list.get(j).row - Brow) + Math.abs(list.get(j).col - Bcol) <= list.get(j).C;
				
				if ((isA && !isB)) {
					temp = list.get(i).P;
				}
				else if((!isA && isB)) {
					temp = list.get(j).P;
				}
				else if(((isA && isB) && i == j)) {
					temp = list.get(i).P;
				}
				else if (isA && isB) {
					temp = list.get(i).P + list.get(j).P;
				}
				max = Math.max(max, temp);
				
			}
		}
		return max;
	}
	
	public static void move() {
		int Anr = 0;
		int Anc = 0;
		int Bnr = 9;
		int Bnc = 9;
		int sum = charger(Anr, Anc, Bnr, Bnc);
		for(int i = 0; i < M; i++) {
			Anr += dx[userA[i]];
			Anc += dy[userA[i]];
			Bnr += dx[userB[i]];
			Bnc += dy[userB[i]];
			sum += charger(Anr, Anc, Bnr, Bnc);
		}
		maxSum = sum;
	}
}
