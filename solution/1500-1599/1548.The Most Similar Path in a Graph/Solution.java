// clang-format off
// ============================================================================
// 1548. 图中最相似的路径 - 方法一：动态规划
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