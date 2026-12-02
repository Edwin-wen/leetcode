// clang-format off
// ============================================================================
// 778. 水位上升的泳池中游泳 - 方法一：并查集
//
// 【算法思路】
// 由于矩阵高度是 [0, n^2 - 1] 的排列，随着水位 t 从 0 逐一上升到 n^2 - 1，每个时刻恰好新淹没一个平台。
// 先预处理数组 hi，记录高度 h 对应的扁平化格点编号 i * n + j；然后用并查集维护所有已淹没平台之间的连通性。
// 按时间 t = 0..n^2 - 1 从低到高依次将格子 hi[t] 加入，并将其与四邻中高度 <= t（即已被淹没）的格子合并；一旦起点 0 与终点 n^2 - 1 连通，当前的 t 即为最早可到达时刻。
//
// 【图示推演】
// 示例：grid = [[0, 2], [1, 3]]，n = 2，起点 0，终点 3
// hi = [0:(0,0), 1:(1,0), 2:(0,1), 3:(1,1)]
// t=0: 淹没 (0,0)，四邻高度均 > 0
// t=1: 淹没 (1,0)，与上方 (0,0)<=1 合并 -> {0, 2}
// t=2: 淹没 (0,1)，与左方 (0,0)<=2 合并 -> {0, 1, 2}
// t=3: 淹没 (1,1)，与邻居合并 -> find(0)==find(3) 成立 -> 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * alpha(n^2))，其中 n 为网格边长，每个格子与至多 4 个邻居合并，并查集近似常数操作。
// - 空间复杂度：O(n^2)，用于高度映射数组 hi 与并查集数组 p。
// ============================================================================
// clang-format on

class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int m = n * n;
        int[] p = new int[m];
        Arrays.setAll(p, i -> i);
        // 定义带路径压缩的并查集查找操作
        IntUnaryOperator find = new IntUnaryOperator() {
            @Override
            public int applyAsInt(int x) {
                if (p[x] != x) p[x] = applyAsInt(p[x]);
                return p[x];
            }
        };

        // 预处理高度到格点编号的逆映射 hi
        int[] hi = new int[m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hi[grid[i][j]] = i * n + j;
            }
        }

        int[] dirs = {-1, 0, 1, 0, -1};

        // 按时间 t 顺序淹没平台，并与周围高度不超过 t 的相邻平台合并
        for (int t = 0; t < m; t++) {
            int id = hi[t];
            int x = id / n, y = id % n;
            for (int k = 0; k < 4; k++) {
                int nx = x + dirs[k], ny = y + dirs[k + 1];
                if (nx >= 0 && nx < n && ny >= 0 && ny < n && grid[nx][ny] <= t) {
                    int a = find.applyAsInt(x * n + y);
                    int b = find.applyAsInt(nx * n + ny);
                    p[a] = b;
                }
            }
            // 当 (0, 0) 与 (n-1, n-1) 连通时返回最早时刻 t
            if (find.applyAsInt(0) == find.applyAsInt(m - 1)) {
                return t;
            }
        }
        return 0;
    }
}
