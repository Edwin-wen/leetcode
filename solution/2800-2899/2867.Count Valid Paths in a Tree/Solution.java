// clang-format off
// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法一：预处理 + 并查集 + 枚举
//
// 【题目描述】
// 给你一棵 n 个节点的无向树，节点编号为 1 到 n 。给你一个整数 n 和一个长度为 n - 1 的二维整数数组 edges ，其中 edges[i] = [u_i, v_i] 表示节点 u_i 和 v_i 在树中有一条边。
//
// 请你返回树中的 合法路径数目 。
//
// 如果在节点 a 到节点 b 之间 恰好有一个 节点的编号是质数，那么我们称路径 (a, b) 是 合法的 。
//
// 注意：
//
// - 路径 (a, b) 指的是一条从节点 a 开始到节点 b 结束的一个节点序列，序列中的节点 互不相同 ，且相邻节点之间在树上有一条边。
//
// - 路径 (a, b) 和路径 (b, a) 视为 同一条 路径，且只计入答案 一次 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
// 输出：4
// 解释：恰好有一个质数编号的节点路径有：
// - (1, 2) 因为路径 1 到 2 只包含一个质数 2 。
// - (1, 3) 因为路径 1 到 3 只包含一个质数 3 。
// - (1, 4) 因为路径 1 到 4 只包含一个质数 2 。
// - (2, 4) 因为路径 2 到 4 只包含一个质数 2 。
// 只有 4 条合法路径。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
// 输出：6
// 解释：恰好有一个质数编号的节点路径有：
// - (1, 2) 因为路径 1 到 2 只包含一个质数 2 。
// - (1, 3) 因为路径 1 到 3 只包含一个质数 3 。
// - (1, 4) 因为路径 1 到 4 只包含一个质数 2 。
// - (1, 6) 因为路径 1 到 6 只包含一个质数 3 。
// - (2, 4) 因为路径 2 到 4 只包含一个质数 2 。
// - (3, 6) 因为路径 3 到 6 只包含一个质数 3 。
// 只有 6 条合法路径。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 1 <= u_i, v_i <= n
//
// - 输入保证 edges 形成一棵合法的树。
//
// 【算法思路】
// 合法路径恰好包含一个质数节点，先用埃氏筛预处理 [1, mx] 内的所有质数。
// 建图时仅将两端均为非质数的边用并查集合并，得到若干不含质数的连通块。
// 枚举每个质数节点 i，遍历其相邻的非质数连通块（大小依次为 c1, c2, ...），以 i 为端点的路径数为 sum(c)，以 i 为中间点的路径数为两两乘积之和。
//
// 【图示推演】
// 示例：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]，质数：2, 3, 5
// 非质数节点：1, 4（无边相连，各自构成大小为 1 的连通块）
// 质数 2 相邻非质数块：{1}(cnt=1), {4}(cnt=1)：
//   经过 {1}: ans += 1 + 1*0 = 1, t = 1
//   经过 {4}: ans += 1 + 1*1 = 2, t = 2  (共 3 条: 1-2, 4-2, 1-2-4)
// 质数 3 相邻非质数块：{1}(cnt=1) => ans += 1  (共 4 条)
//
// 【复杂度分析】
// - 时间复杂度 O(n * alpha(n))，埃氏筛预处理后并查集操作近似线性。
// - 空间复杂度 O(n)，用于存储邻接表、并查集与质数表。
// ============================================================================
// clang-format on

class PrimeTable {
    private final boolean[] prime;

    public PrimeTable(int n) {
        prime = new boolean[n + 1];
        Arrays.fill(prime, true);
        prime[0] = false;
        prime[1] = false;
        for (int i = 2; i <= n; ++i) {
            if (prime[i]) {
                // 埃氏筛标记合数
                for (int j = i + i; j <= n; j += i) {
                    prime[j] = false;
                }
            }
        }
    }

    public boolean isPrime(int x) {
        return prime[x];
    }
}

class UnionFind {
    private final int[] p;
    private final int[] size;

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
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    public int size(int x) {
        return size[find(x)];
    }
}

class Solution {
    private static final PrimeTable PT = new PrimeTable(100010);

    public long countPaths(int n, int[][] edges) {
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, i -> new ArrayList<>());
        UnionFind uf = new UnionFind(n + 1);
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
            // 两端均非质数时合并到同一非质数连通块
            if (!PT.isPrime(u) && !PT.isPrime(v)) {
                uf.union(u, v);
            }
        }
        long ans = 0;
        for (int i = 1; i <= n; ++i) {
            if (PT.isPrime(i)) {
                long t = 0;
                for (int j : g[i]) {
                    if (!PT.isPrime(j)) {
                        long cnt = uf.size(j);
                        // 累加质数 i 作为端点的合法路径数
                        ans += cnt;
                        // 累加质数 i 作为中间点的跨块合法路径数
                        ans += cnt * t;
                        t += cnt;
                    }
                }
            }
        }
        return ans;
    }
}