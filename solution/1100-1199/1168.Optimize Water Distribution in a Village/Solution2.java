// clang-format off
// ============================================================================
// 1168. 水资源分配优化 - 方法二：Kruskal 算法（按秩合并并查集）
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