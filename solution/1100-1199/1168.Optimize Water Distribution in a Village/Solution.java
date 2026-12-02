// clang-format off
// ============================================================================
// 1168. 水资源分配优化 - 方法一：Kruskal 算法（最小生成树）
// 【算法思路】
// 引入虚拟水源节点 0，将每栋房子 i 自建水井的成本 wells[i-1] 转化为一条连接 0 与 i、权值为 wells[i-1] 的无向边。
// 至此问题等价于求包含 n + 1 个节点的无向图的最小生成树：将所有边按费用升序排序，用并查集执行 Kruskal 算法，每成功合并两个连通分量即累加边权，合并 n 次后全部连通。
// 【图示推演】
// 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
//   加虚点边后排序: (0,1,1), (1,2,1), (2,3,1), (0,2,2), (0,3,2)
//   1. 选 (0,1,1) 合并 {0,1}, ans=1, 剩余 n=2
//   2. 选 (1,2,1) 合并 {0,1,2}, ans=2, 剩余 n=1
//   3. 选 (2,3,1) 合并 {0,1,2,3}, ans=3, 剩余 n=0 -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))，m 为管道数，排序为主导；空间复杂度：O(m + n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        int[][] nums = Arrays.copyOf(pipes, pipes.length + n);
        for (int i = 0; i < n; i++) {
            // 将各房子自建水井转为与虚拟节点 0 相连的边
            nums[pipes.length + i] = new int[] {0, i + 1, wells[i]};
        }
        // 按费用升序排列所有候选边
        Arrays.sort(nums, (a, b) -> a[2] - b[2]);
        p = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            p[i] = i;
        }
        int ans = 0;
        for (var x : nums) {
            int a = x[0], b = x[1], c = x[2];
            int pa = find(a), pb = find(b);
            if (pa != pb) {
                // 合并不同连通分量，累计 n 条边即构成最小生成树
                p[pa] = pb;
                ans += c;
                if (--n == 0) {
                    return ans;
                }
            }
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}