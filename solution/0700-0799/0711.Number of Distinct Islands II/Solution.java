// clang-format off
// ============================================================================
// 711. 不同岛屿的数量 II - 方法一：DFS + 八种对称变换规范化
//
// 【题目描述】
// 给定一个 m x n 二进制数组表示的网格 grid ，一个岛屿由 四连通 （上、下、左、右四个方向）的 1 组成（代表陆地）。你可以认为网格的四周被海水包围。
//
// 如果两个岛屿的形状相同，或者通过旋转（顺时针旋转 90°，180°，270°）、翻转（左右翻转、上下翻转）后形状相同，那么就认为这两个岛屿是相同的。
//
// 返回 这个网格中形状 不同 的岛屿的数量 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: grid = [[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]
// 输出: 1
// 解释: 这两个是相同的岛屿。因为我们通过 180° 旋转第一个岛屿，两个岛屿的形状相同。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: grid = [[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]
// 输出: 1
//
// 提示:
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 50
//
// - grid[i][j] 不是 0 就是 1.
//
// 【算法思路】
// 与 694 题仅支持平移不同，本题中两个岛屿只要经过「旋转（0/90/180/270 度）」或「镜像翻转（左右/上下）」后能够通过平移重合，即视为同一形状。
// 先用 DFS 找出每座岛屿的所有陆地坐标集合 shape（同时原地置 0 标记已访问）。
// 为了得到与方向、位置无关的唯一规范化签名（Canonical Form）：对每个点 (i, j) 生成二面体群 D4 的全部 8 种正交变换坐标：(±i, ±j) 与 (±j, ±i)。将这 8 组点集各自内部按坐标升序排序，并统一减去各自首个点坐标使之平移到原点 (0, 0)；最后从这 8 个标准点集中选取字典序最小的一个作为该岛屿的唯一签名存入集合去重。
//
// 【图示推演】
// 示例：grid = [[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]
// 岛 A 坐标：[(0,0), (0,1), (1,0)]
//   8 种变换平移归零后包含：[(0,0),(0,1),(1,0)]、[(0,0),(0,1),(1,1)] 等 -> 最小字典序为 [(0,0),(0,1),(1,0)]
// 岛 B 坐标：[(2,4), (3,3), (3,4)]
//   经 (-i, -j)（旋转 180 度）得 [(-2,-4), (-3,-3), (-3,-4)] -> 排序后平移归零同样得 [(0,0),(0,1),(1,0)]
// 两岛签名相同，集合去重后返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * log(m * n))，每座岛屿需对 8 组共 8 * |island| 个点排序，所有岛屿总点数不超过 m * n。
// - 空间复杂度：O(m * n)，递归栈、变换数组与哈希集合共占用 O(m * n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[][] grid;

    public int numDistinctIslands2(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        Set<List<List<Integer>>> s = new HashSet<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    List<Integer> shape = new ArrayList<>();
                    dfs(i, j, shape);
                    // 对收集到的岛屿坐标计算标准签名并加入 HashSet 去重
                    s.add(normalize(shape));
                }
            }
        }
        return s.size();
    }

    private List<List<Integer>> normalize(List<Integer> shape) {
        List<int[]>[] shapes = new List[8];
        for (int i = 0; i < 8; ++i) {
            shapes[i] = new ArrayList<>();
        }
        for (int e : shape) {
            int i = e / n;
            int j = e % n;
            // 构造 D4 对称群的 8 种旋转与反射变换坐标
            shapes[0].add(new int[] {i, j});
            shapes[1].add(new int[] {i, -j});
            shapes[2].add(new int[] {-i, j});
            shapes[3].add(new int[] {-i, -j});
            shapes[4].add(new int[] {j, i});
            shapes[5].add(new int[] {j, -i});
            shapes[6].add(new int[] {-j, i});
            shapes[7].add(new int[] {-j, -i});
        }
        for (List<int[]> e : shapes) {
            // 将每种变换下的坐标按 (x, y) 升序排列后平移到原点
            e.sort((a, b) -> {
                int i1 = a[0];
                int j1 = a[1];
                int i2 = b[0];
                int j2 = b[1];
                if (i1 == i2) {
                    return j1 - j2;
                }
                return i1 - i2;
            });
            int a = e.get(0)[0];
            int b = e.get(0)[1];
            for (int k = e.size() - 1; k >= 0; --k) {
                int i = e.get(k)[0];
                int j = e.get(k)[1];
                e.set(k, new int[] {i - a, j - b});
            }
        }
        // 在 8 个规范化坐标序列中选出字典序最小者
        Arrays.sort(shapes, (a, b) -> {
            for (int k = 0; k < a.size(); ++k) {
                int i1 = a.get(k)[0];
                int j1 = a.get(k)[1];
                int i2 = b.get(k)[0];
                int j2 = b.get(k)[1];
                if (i1 != i2) {
                    return i1 - i2;
                }
                if (j1 != j2) {
                    return j1 - j2;
                }
            }
            return 0;
        });
        List<List<Integer>> ans = new ArrayList<>();
        for (int[] e : shapes[0]) {
            ans.add(Arrays.asList(e[0], e[1]));
        }
        return ans;
    }

    private void dfs(int i, int j, List<Integer> shape) {
        // DFS 压缩二维下标收集陆地并沉没防重访
        shape.add(i * n + j);
        grid[i][j] = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k];
            int y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                dfs(x, y, shape);
            }
        }
    }
}