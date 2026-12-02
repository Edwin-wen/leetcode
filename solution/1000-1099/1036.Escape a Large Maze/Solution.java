// clang-format off
// ============================================================================
// 1036. 逃离大迷宫 - 方法一：DFS
//
// 【算法思路】
// 网格规模达 10^6 x 10^6，但障碍数 k = |blocked| <= 200。k 个障碍贴着网格角落斜向排列时，最多能围住 k*(k-1)/2 <= k^2/2 个方格。
// 因此分别从 source 和 target 出发做深度优先搜索：若中途遇到对方，或访问的方格数超过 m = k^2 / 2（说明已突破最大可能包围圈），则该端未被围死；两端均未被围死时必然可达。
//
// 【图示推演】
// 假设 |blocked| = k，最大包围面积出现在角落直角三角形：
//   (0,0) . . X
//   . . X
//   . X          面积 <= k*(k-1)/2 < k^2/2
// 双向 DFS：source 能访问 > m 格（或直达 target）且 target 能访问 > m 格（或直达 source）=> true
//
// 【复杂度分析】
// - 时间复杂度：O(k^2)，其中 k 为 blocked 的长度，每次 DFS 最多访问 k^2 / 2 + 1 个格子。
// - 空间复杂度：O(k^2)，哈希集合与递归栈最多存储 O(k^2) 个坐标状态。
// ============================================================================
// clang-format on

class Solution {
    private final int n = (int) 1e6;
    private int m;
    private Set<Long> s = new HashSet<>();
    private final int[] dirs = {-1, 0, 1, 0, -1};

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        for (var b : blocked) {
            s.add(f(b[0], b[1]));
        }
        // k 个障碍最多能围住的格子数上界为 k^2 / 2
        m = blocked.length * blocked.length / 2;
        int sx = source[0], sy = source[1];
        int tx = target[0], ty = target[1];
        // 必须同时验证 source 与 target 双方均未被围死
        return dfs(sx, sy, tx, ty, new HashSet<>()) && dfs(tx, ty, sx, sy, new HashSet<>());
    }

    private boolean dfs(int sx, int sy, int tx, int ty, Set<Long> vis) {
        // 已访问格子数超过最大包围面积，说明未被围死
        if (vis.size() > m) {
            return true;
        }
        for (int k = 0; k < 4; ++k) {
            int x = sx + dirs[k], y = sy + dirs[k + 1];
            if (x >= 0 && x < n && y >= 0 && y < n) {
                if (x == tx && y == ty) {
                    return true;
                }
                long key = f(x, y);
                if (!s.contains(key) && vis.add(key) && dfs(x, y, tx, ty, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    private long f(int i, int j) {
        return (long) i * n + j;
    }
}