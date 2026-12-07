// clang-format off
// ============================================================================
// 4003. 交替方向的最小路径代价 III - 方法一：Dijkstra
// 【算法思路】
// 将位置与下一次行动奇偶性合并为状态 (i, j, k)（k=1 表示奇数行动应向右/下，k=0 表示偶数行动应向左/上），初始状态 (0, 0, 1) 代价为 1。
// 每次行动可选择原地等待（加 penalty[i][j] 并翻转 k）或四向移动（加目标入口代价 (x+1)(y+1)，若方向违背当前奇偶性再加 penalty[i][j]，并翻转 k）。用 Dijkstra 求首次到达终点的最小代价。
// 【图示推演】
// m=2, n=2, penalty=[[5,3],[1,4]]: 起点 (0,0,k=1), d=1
// 步1(奇,k=1): 向下到 (1,0,k=0)，合规 -> d = 1 + 2*1 = 3
// 步2(偶,k=0): 向右到 (1,1,k=1)，违背偶步规则需罚 penalty[1][0]=1
//   d = 3 + 2*2 + 1 = 8，首次弹出终点 (1,1) 返回 8
// 【复杂度分析】
// 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public long minCost(int m, int n, int[][] penalty) {
        long[][][] dist = new long[m][n][2];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(dist[i][j], Long.MAX_VALUE);
            }
        }
        dist[0][0][1] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[] {1, 0, 0, 1});

        int[][] dirs = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int i = (int) cur[1];
            int j = (int) cur[2];
            int k = (int) cur[3];

            // Dijkstra 首次弹出终点即得到全局最小代价
            if (i == m - 1 && j == n - 1) {
                return d;
            }
            if (d > dist[i][j][k]) {
                continue;
            }

            int p = penalty[i][j];

            // 选择原地等待：支付当前格惩罚并翻转下次行动奇偶性
            long nd = d + p;
            if (nd < dist[i][j][k ^ 1]) {
                dist[i][j][k ^ 1] = nd;
                pq.offer(new long[] {nd, i, j, k ^ 1});
            }

            for (int idx = 0; idx < 4; idx++) {
                int x = i + dirs[idx][0];
                int y = j + dirs[idx][1];
                if (0 <= x && x < m && 0 <= y && y < n) {
                    // dirs 中偶下标为上/左、奇下标为右/下，(idx&1)^k 非零说明违背奇偶规则需加罚
                    nd = d + (long) (x + 1) * (y + 1) + ((idx & 1) ^ k) * (long) p;
                    if (nd < dist[x][y][k ^ 1]) {
                        dist[x][y][k ^ 1] = nd;
                        pq.offer(new long[] {nd, x, y, k ^ 1});
                    }
                }
            }
        }

        return -1;
    }
}