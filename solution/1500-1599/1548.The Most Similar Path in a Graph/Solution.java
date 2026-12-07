// clang-format off
// ============================================================================
// 1548. 图中最相似的路径 - 方法一：动态规划
//
// 【题目描述】
// 我们有 n 座城市和 m 条双向道路 roads ，其中 roads[i] = [a_i, b_i] 连接城市 a_i 和城市 b_i。每个城市的名称由字符串数组 names 中给出的三个大写英文字母组成。从任意城市 x 出发，你可以到达任意城市 y ，其中 y != x （即：城市和道路形成一张无向连通图）。
//
// 给定一个字符串数组 targetPath，你需要找出图中与 targetPath 的 长度相同 且 编辑距离最小 的路径。
//
// 你需要返回 编辑距离最小的路径中节点的顺序 。该路径应当与 targetPath 的长度相等，且路径需有效（即： ans[i] 和 ans[i + 1] 间应存在直接连通的道路）。如果有多个答案，返回任意一个。
//
// 编辑距离 的定义如下：
//
// [图示见题面]
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, roads = [[0,2],[0,3],[1,2],[1,3],[1,4],[2,4]], names = ["ATL","PEK","LAX","DXB","HND"], targetPath = ["ATL","DXB","HND","LAX"]
// 输出：[0,2,4,2]
// 解释：[0,2,4,2], [0,3,0,2] 和 [0,3,1,2] 都是正确答案。
// [0,2,4,2] 等价于 ["ATL","LAX","HND","LAX"] ，与 targetPath 的编辑距离 = 1。
// [0,3,0,2] 等价于 ["ATL","DXB","ATL","LAX"] ，与 targetPath 的编辑距离 = 1。
// [0,3,1,2] 等价于 ["ATL","DXB","PEK","LAX"] ，与 targetPath 的编辑距离 = 1。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, roads = [[1,0],[2,0],[3,0],[2,1],[3,1],[3,2]], names = ["ATL","PEK","LAX","DXB"], targetPath = ["ABC","DEF","GHI","JKL","MNO","PQR","STU","VWX"]
// 输出：[0,1,0,1,0,1,0,1]
// 解释：任意路径与 targetPath 的编辑距离都等于 8。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 6, roads = [[0,1],[1,2],[2,3],[3,4],[4,5]], names = ["ATL","PEK","LAX","ATL","DXB","HND"], targetPath = ["ATL","DXB","HND","DXB","ATL","LAX","PEK"]
// 输出：[3,4,5,4,3,2,1]
// 解释：[3,4,5,4,3,2,1] 是唯一与 targetPath 的编辑距离 = 0 的路径。
// 该路径等价于 ["ATL","DXB","HND","DXB","ATL","LAX","PEK"]
//
// 提示：
//
// - 2 <= n <= 100
//
// - m == roads.length
//
// - n - 1 <= m <= (n * (n - 1) / 2)
//
// - 0 <= a_i, b_i <= n - 1
//
// - a_i != b_i
//
// - 给定的图保证是连通的，任意两个节点至多有一个直接连通的道路。
//
// - names.length == n
//
// - names[i].length == 3
//
// - names[i] 包含大写英文字母。
//
// - 可能有两个名称相同的城市。
//
// - 1 <= targetPath.length <= 100
//
// - targetPath[i].length == 3
//
// - targetPath[i] 由大写英文字母组成。
//
// 进阶：如果路径中每个节点只可访问一次，你该如何修改你的答案？
//
// 【算法思路】
// 1. 根据无向边 roads 构建邻接表 g；定义 f[i][j] 表示匹配完 targetPath[0..i] 且当前位于城市 j 的最小编辑距离，pre[i][j] 记录达到该最优值的前驱城市。
// 2. 初始状态 f[0][j] = (targetPath[0] != names[j])；对于 i = 1..m-1，枚举城市 j 及其邻居 k ∈ g[j]，转移 f[i][j] = min(f[i-1][k] + (targetPath[i] != names[j])) 并同步更新 pre[i][j]。
// 3. 在最后一层 f[m-1][0..n-1] 中找到最小编辑距离对应的终点 k，沿 pre 数组从后往前倒推还原整条路径。
//
// 【图示推演】
// names = [0:ATL, 1:PEK, 2:LAX, 3:DXB, 4:HND], targetPath = [ATL, DXB, HND, LAX]
// i=0 (ATL): f[0] = [0, 1, 1, 1, 1]
// i=1 (DXB): 从 0 可达 2,3 -> f[1][3]=0 (pre=0), f[1][2]=1 (pre=0)
// i=2 (HND): 从 2 可达 4 -> f[2][4]=1 (pre=2)
// i=3 (LAX): 从 4 可达 2 -> f[3][2]=1 (pre=4) -> 倒推路径: 2 <- 4 <- 2 <- 0 即 [0, 2, 4, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2)，其中 m 为 targetPath 长度，n 为城市数（每步遍历所有边，稠密图边数 O(n^2)）。
// - 空间复杂度：O(m * n)，用于存储 DP 表 f 与前驱表 pre。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> mostSimilar(int n, int[][] roads, String[] names, String[] targetPath) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] r : roads) {
            int a = r[0], b = r[1];
            g[a].add(b);
            g[b].add(a);
        }
        int m = targetPath.length;
        final int inf = 1 << 30;
        // f[i][j] 记录第 i 步停在城市 j 的最小编辑距离，pre[i][j] 记录最优前驱
        int[][] f = new int[m][n];
        int[][] pre = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(f[i], inf);
            Arrays.fill(pre[i], -1);
        }
        for (int j = 0; j < n; ++j) {
            f[0][j] = targetPath[0].equals(names[j]) ? 0 : 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k : g[j]) {
                    // 从邻居 k 转移到 j，累加当前城市名是否与 targetPath[i] 匹配的代价
                    int t = f[i - 1][k] + (targetPath[i].equals(names[j]) ? 0 : 1);
                    if (t < f[i][j]) {
                        f[i][j] = t;
                        pre[i][j] = k;
                    }
                }
            }
        }
        int mi = inf, k = 0;
        for (int j = 0; j < n; ++j) {
            if (f[m - 1][j] < mi) {
                mi = f[m - 1][j];
                k = j;
            }
        }
        List<Integer> ans = new ArrayList<>();
        // 从最优终点 k 出发沿 pre 倒推，最后反转得到正向路径
        for (int i = m - 1; i >= 0; --i) {
            ans.add(k);
            k = pre[i][k];
        }
        Collections.reverse(ans);
        return ans;
    }
}