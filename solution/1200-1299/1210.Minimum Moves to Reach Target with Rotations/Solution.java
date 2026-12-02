// clang-format off
// ============================================================================
// 1210. 穿过迷宫的最少移动次数 - 方法一：BFS
// 【算法思路】
// 1. 长度为 2 的蛇可用尾部一维下标 a = i1*n + j1 与朝向 status（0 水平 / 1 垂直）唯一标识，状态总数最多 2*n^2。将 (a, b) 放入队列做按层 BFS，首次到达目标 (n^2-2, n^2-1) 的层数即为最少步数。
// 2. 每步尝试 4 种合法转移：整体右移、整体下移、水平时顺时针旋转（需下方两格均为空）、垂直时逆时针旋转（需右方两格均为空），通过 vis[a][status] 去重。
// 【图示推演】
// 起点: 尾(0,0) 头(0,1), status=0(水平)
// 每层枚举: 右移(j+1), 下移(i+1), 水平顺旋(需 grid[i1+1][j2]==0), 垂直逆旋(需 grid[i2][j1+1]==0)
// 首次出队 (n^2-2, n^2-1) 时返回当前层数 ans；队列耗尽则返回 -1
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个状态至多入队一次；空间复杂度：O(n^2)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[][] grid;
    private boolean[][] vis;
    private Deque<int[]> q = new ArrayDeque<>();

    public int minimumMoves(int[][] grid) {
        this.grid = grid;
        n = grid.length;
        vis = new boolean[n * n][2];
        int[] target = {n * n - 2, n * n - 1};
        q.offer(new int[] {0, 1});
        vis[0][0] = true;
        int ans = 0;
        while (!q.isEmpty()) {
            for (int k = q.size(); k > 0; --k) {
                var p = q.poll();
                if (p[0] == target[0] && p[1] == target[1]) {
                    return ans;
                }
                int i1 = p[0] / n, j1 = p[0] % n;
                int i2 = p[1] / n, j2 = p[1] % n;
                // 分别尝试整体右移与整体下移
                move(i1, j1 + 1, i2, j2 + 1);
                move(i1 + 1, j1, i2 + 1, j2);
                // 水平状态下满足右下格为空时尝试顺时针旋转
                if (i1 == i2 && i1 + 1 < n && grid[i1 + 1][j2] == 0) {
                    move(i1, j1, i1 + 1, j1);
                }
                if (j1 == j2 && j1 + 1 < n && grid[i2][j1 + 1] == 0) {
                    move(i1, j1, i1, j1 + 1);
                }
            }
            ++ans;
        }
        return -1;
    }

    private void move(int i1, int j1, int i2, int j2) {
        if (i1 >= 0 && i1 < n && j1 >= 0 && j1 < n && i2 >= 0 && i2 < n && j2 >= 0 && j2 < n) {
            int a = i1 * n + j1, b = i2 * n + j2;
            int status = i1 == i2 ? 0 : 1;
            // 校验未访问且头尾两格均无障碍后入队
            if (!vis[a][status] && grid[i1][j1] == 0 && grid[i2][j2] == 0) {
                q.offer(new int[] {a, b});
                vis[a][status] = true;
            }
        }
    }
}