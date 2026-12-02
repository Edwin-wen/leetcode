// clang-format off
// ============================================================================
// 1284. 转化为全零矩阵的最少反转次数 - 方法一：状态压缩 + BFS
// 【算法思路】
// 由于矩阵尺寸极小（m, n <= 3），总格子数不超过 9，可将整个二进制矩阵压缩为一个 9 位整数 state（第 i*n+j 位表示 mat[i][j]）。
// 求最少反转次数等价于状态图上从初始状态 state 到全零状态 0 的最短路径，使用广度优先搜索（BFS）按层扩展即可。
// 每次从队头取出状态，枚举反转每个位置 (i, j) 及其上下左右相邻格（共至多 5 格），翻转对应二进制位得到新状态 nxt，未访问则入队。
// 【图示推演】
// 示例 1：mat = [[0,0],[0,1]] -> 初始 state = 1000(2) = 8
//   第 0 层：{1000}
//   第 1 层：反转(1,0)得 0011 -> 反转(0,1)得 0101 -> ...（去重入队）
//   第 2 层：由 0011 反转(0,1)得 1110 ...
//   第 3 层：由 1110 反转(1,1)得 0000（命中目标状态 0）-> 返回 3
// 【复杂度分析】
// 时间复杂度：O(m * n * 2^(m*n))，状态总数至多 2^9 = 512；空间复杂度：O(2^(m*n))。
// ============================================================================
// clang-format on

class Solution {
    public int minFlips(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int state = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1) {
                    // 状态压缩：用第 i*n+j 位记录 mat[i][j] 的值
                    state |= 1 << (i * n + j);
                }
            }
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(state);
        Set<Integer> vis = new HashSet<>();
        vis.add(state);
        int ans = 0;
        int[] dirs = {0, -1, 0, 1, 0, 0};
        while (!q.isEmpty()) {
            for (int t = q.size(); t > 0; --t) {
                state = q.poll();
                // 到达全零矩阵状态，返回当前 BFS 扩展层数
                if (state == 0) {
                    return ans;
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int nxt = state;
                        for (int k = 0; k < 5; ++k) {
                            int x = i + dirs[k], y = j + dirs[k + 1];
                            if (x < 0 || x >= m || y < 0 || y >= n) {
                                continue;
                            }
                            // 翻转选中格子及其上下左右相邻格子的对应比特位
                            if ((nxt & (1 << (x * n + y))) != 0) {
                                nxt -= 1 << (x * n + y);
                            } else {
                                nxt |= 1 << (x * n + y);
                            }
                        }
                        if (!vis.contains(nxt)) {
                            vis.add(nxt);
                            q.offer(nxt);
                        }
                    }
                }
            }
            ++ans;
        }
        return -1;
    }
}