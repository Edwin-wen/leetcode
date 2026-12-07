// clang-format off
// ============================================================================
// 1168. 水资源分配优化 - 方法二：Kruskal 算法（按秩合并并查集）
// 【题目描述】
// 村里面一共有 n 栋房子。我们希望通过建造水井和铺设管道来为所有房子供水。
//
// 对于每个房子 i，我们有两种可选的供水方案：一种是直接在房子内建造水井，成本为 wells[i - 1] （注意 -1 ，因为 索引从0开始 ）；另一种是从另一口井铺设管道引水，数组 pipes 给出了在房子间铺设管道的成本，其中每个 pipes[j] = [house1_j, house2_j, cost_j] 代表用管道将 house1_j 和 house2_j连接在一起的成本。连接是双向的。
//
// 请返回 为所有房子都供水的最低总成本 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, wells = [1,2,2], pipes = [[1,2,1],[2,3,1]]
// 输出：3
// 解释：
// 上图展示了铺设管道连接房屋的成本。
// 最好的策略是在第一个房子里建造水井（成本为 1），然后将其他房子铺设管道连起来（成本为 2），所以总成本为 3。
//
// 示例 2：
//
// 输入：n = 2, wells = [1,1], pipes = [[1,2,1]]
// 输出：2
// 解释：我们可以用以下三种方法中的一种来提供低成本的水:
// 选项1:
// 在1号房子里面建一口井，成本为1
// 在房子2内建造井，成本为1
// 总成本是2。
// 选项2:
// 在1号房子里面建一口井，成本为1
// -花费1连接房子2和房子1。
// 总成本是2。
// 选项3:
// 在房子2内建造井，成本为1
// -花费1连接房子1和房子2。
// 总成本是2。
// 注意，我们可以用cost 1或cost 2连接房子1和房子2，但我们总是选择最便宜的选项。
//
// 提示：
//
// - 2 <= n <= 10^4
//
// - wells.length == n
//
// - 0 <= wells[i] <= 10^5
//
// - 1 <= pipes.length <= 10^4
//
// - pipes[j].length == 3
//
// - 1 <= house1_j, house2_j <= n
//
// - 0 <= cost_j <= 10^5
//
// - house1_j != house2_j
//
// 【算法思路】
// 与方法一相同，引入虚拟水源节点 0 并将其到各房子的建井边加入边集，按边权升序排序后执行 Kruskal 最小生成树算法。
// 本方法将并查集封装为支持路径压缩与按大小合并的 UnionFind 类，由 union 返回是否发生有效合并，使主循环逻辑更清晰。
// 【图示推演】
// 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
//   边集排序后依次尝试 uf.union(a, b)：
//   (0,1,1) -> true, ans=1; (1,2,1) -> true, ans=2; (2,3,1) -> true, ans=3
//   成功合并 n=3 条边后全部连通，返回 3。
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
// ============================================================================
// clang-format on

class UnionFind {
    private int[] p;
    private int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        // 按大小合并并查集
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        int[][] nums = Arrays.copyOf(pipes, pipes.length + n);
        for (int i = 0; i < n; i++) {
            // 添加虚拟节点 0 到各房子的建井边
            nums[pipes.length + i] = new int[] {0, i + 1, wells[i]};
        }
        Arrays.sort(nums, (a, b) -> a[2] - b[2]);
        UnionFind uf = new UnionFind(n + 1);
        int ans = 0;
        for (var x : nums) {
            int a = x[0], b = x[1], c = x[2];
            // 若合并成功则累加费用，凑齐 n 条边提前退出
            if (uf.union(a, b)) {
                ans += c;
                if (--n == 0) {
                    break;
                }
            }
        }
        return ans;
    }
}