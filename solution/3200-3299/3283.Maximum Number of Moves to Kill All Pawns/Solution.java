// clang-format off
// ============================================================================
// 3283. 吃掉所有兵需要的最多移动次数 - 方法一：BFS + 状态压缩 + 记忆化搜索
// 【算法思路】
// 棋盘大小为 50x50，兵数 n <= 15。首先分别以每个兵和马的初始位置为起点做一次 BFS，预处理出点 i 到棋盘任意格 (x, y) 的马步最短距离 dist[i][x][y]。
// 随后用状态压缩博弈记忆化搜索 dfs(last, state, k)：last 表示马当前所在点编号（0..n-1 为兵，n 为起点），state 为剩余兵的位掩码，k 表示当前回合（1 为 Alice 取最大值，0 为 Bob 取最小值），枚举下一个要吃的兵进行转移。
// 【图示推演】
// 示例: kx=0, ky=2, positions=[[1,1],[2,2],[3,3]] (n=3)
// 1. BFS 预处理 dist[0..3][50][50]
// 2. 博弈搜索入口: dfs(last=3, state=111, k=1(Alice))
//    Alice 选兵1(2,2) 步数2 -> dfs(1, 101, 0(Bob))
//    Bob 选兵0或兵2(各2步) -> Alice 吃最后一个(4步) -> 2+2+4=8
// 【复杂度分析】
// 时间复杂度 O(n * m^2 + n^2 * 2^n)，空间复杂度 O(n * m^2 + n * 2^n)，其中 m = 50 为棋盘边长，n 为兵数。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][][] f;
    private Integer[][][] dist;
    private int[][] positions;
    private final int[] dx = {1, 1, 2, 2, -1, -1, -2, -2};
    private final int[] dy = {2, -2, 1, -1, 2, -2, 1, -1};

    public int maxMoves(int kx, int ky, int[][] positions) {
        int n = positions.length;
        final int m = 50;
        // dist[i][x][y] 记录第 i 个关键点到 (x, y) 的最短马步数
        dist = new Integer[n + 1][m][m];
        this.positions = positions;
        for (int i = 0; i <= n; ++i) {
            int x = i < n ? positions[i][0] : kx;
            int y = i < n ? positions[i][1] : ky;
            Deque<int[]> q = new ArrayDeque<>();
            q.offer(new int[] {x, y});
            // BFS 预处理马从每个兵及初始位置到全盘的最短步数
            for (int step = 1; !q.isEmpty(); ++step) {
                for (int k = q.size(); k > 0; --k) {
                    var p = q.poll();
                    int x1 = p[0], y1 = p[1];
                    for (int j = 0; j < 8; ++j) {
                        int x2 = x1 + dx[j], y2 = y1 + dy[j];
                        if (x2 >= 0 && x2 < m && y2 >= 0 && y2 < m && dist[i][x2][y2] == null) {
                            dist[i][x2][y2] = step;
                            q.offer(new int[] {x2, y2});
                        }
                    }
                }
            }
        }
        f = new Integer[n + 1][1 << n][2];
        return dfs(n, (1 << n) - 1, 1);
    }

    // 记忆化博弈搜索：last 为当前位置，state 为剩余兵掩码，k 为回合方
    private int dfs(int last, int state, int k) {
        if (state == 0) {
            return 0;
        }
        if (f[last][state][k] != null) {
            return f[last][state][k];
        }
        int res = k == 1 ? 0 : Integer.MAX_VALUE;
        for (int i = 0; i < positions.length; ++i) {
            int x = positions[i][0], y = positions[i][1];
            if ((state >> i & 1) == 1) {
                // 枚举吃掉第 i 个兵并递归求解剩余局面
                int t = dfs(i, state ^ (1 << i), k ^ 1) + dist[last][x][y];
                // Alice 回合取最大值，Bob 回合取最小值
                res = k == 1 ? Math.max(res, t) : Math.min(res, t);
            }
        }
        return f[last][state][k] = res;
    }
}
