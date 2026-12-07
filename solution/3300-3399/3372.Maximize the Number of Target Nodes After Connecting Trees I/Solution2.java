// clang-format off
// ============================================================================
// 3372. 连接两棵树后最大目标节点数目 I - 方法二：枚举 + 显式栈
// 【题目描述】
// 有两棵 无向 树，分别有 n 和 m 个树节点。两棵树中的节点编号分别为[0, n - 1] 和 [0, m - 1] 中的整数。
//
// 给你两个二维整数 edges1 和 edges2 ，长度分别为 n - 1 和 m - 1 ，其中 edges1[i] = [a_i, b_i] 表示第一棵树中节点 a_i 和 b_i 之间有一条边，edges2[i] = [u_i, v_i] 表示第二棵树中节点 u_i 和 v_i 之间有一条边。同时给你一个整数 k 。
//
// 如果节点 u 和节点 v 之间路径的边数小于等于 k ，那么我们称节点 u 是节点 v 的 目标节点 。注意 ，一个节点一定是它自己的 目标节点 。
//
// 请你返回一个长度为 n 的整数数组 answer ，answer[i] 表示将第一棵树中的一个节点与第二棵树中的一个节点连接一条边后，第一棵树中节点 i 的 目标节点 数目的 最大值 。
//
// 注意 ，每个查询相互独立。意味着进行下一次查询之前，你需要先把刚添加的边给删掉。
//
// 示例 1：
//
// 输入：edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2
//
// 输出：[9,7,9,8,8]
//
// 解释：
//
// - 对于 i = 0 ，连接第一棵树中的节点 0 和第二棵树中的节点 0 。
//
// - 对于 i = 1 ，连接第一棵树中的节点 1 和第二棵树中的节点 0 。
//
// - 对于 i = 2 ，连接第一棵树中的节点 2 和第二棵树中的节点 4 。
//
// - 对于 i = 3 ，连接第一棵树中的节点 3 和第二棵树中的节点 4 。
//
// - 对于 i = 4 ，连接第一棵树中的节点 4 和第二棵树中的节点 4 。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1
//
// 输出：[6,3,3,3,3]
//
// 解释：
//
// 对于每个 i ，连接第一棵树中的节点 i 和第二棵树中的任意一个节点。
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n, m <= 1000
//
// - edges1.length == n - 1
//
// - edges2.length == m - 1
//
// - edges1[i].length == edges2[i].length == 2
//
// - edges1[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i < n
//
// - edges2[i] = [u_i, v_i]
//
// - 0 <= u_i, v_i < m
//
// - 输入保证 edges1 和 edges2 都表示合法的树。
//
// - 0 <= k <= 1000
//
// 【算法思路】
// 目标节点数拆分思路与方法一相同：先求第二棵树中深度不超过 k - 1 的最大点数 t，再对第一棵树每个节点 i 求深度不超过 k 的点数并加上 t。
// 为避免树退化为链时递归过深，统计深度预算 d 内的点数时改用显式栈保存 (当前节点 u, 父节点 p, 剩余深度 rem)，弹出时计数，若 rem > 0 则将非父邻居以 rem - 1 压栈。
// 【图示推演】
// 以树 1 节点 0、预算 d = 2 为例：
// 1. 初始栈: [(0, -1, 2)], cnt = 0
// 2. 弹出 (0,-1,2) -> cnt=1, 压入邻居 (1,0,1), (2,0,1)
// 3. 弹出 (2,0,1) -> cnt=2, 压入邻居 (3,2,0), (4,2,0)
// 4. 剩余节点 rem=0 仅计数不扩展 -> 总计 cnt = 5，再加树 2 最大值 t
// 【复杂度分析】
// 时间复杂度：O(n^2 + m^2)，其中 n、m 分别为两棵树的节点数。空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        var g2 = build(edges2);
        int m = edges2.length + 1;
        int t = 0;
        // 求第二棵树中深度 <= k-1 的最大节点数 t
        for (int i = 0; i < m; ++i) {
            t = Math.max(t, dfs(g2, i, -1, k - 1));
        }
        var g1 = build(edges1);
        int n = edges1.length + 1;
        int[] ans = new int[n];
        Arrays.fill(ans, t);
        for (int i = 0; i < n; ++i) {
            ans[i] += dfs(g1, i, -1, k);
        }
        return ans;
    }

    private List<Integer>[] build(int[][] edges) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        return g;
    }

    private int dfs(List<Integer>[] g, int a, int fa, int d) {
        if (d < 0) {
            return 0;
        }
        int cnt = 0;
        // 显式栈保存 [节点, 父节点, 剩余深度] 迭代遍历
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {a, fa, d});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int u = cur[0], p = cur[1], rem = cur[2];
            ++cnt;
            // 剩余深度为 0 时停止向邻居扩展
            if (rem == 0) {
                continue;
            }
            for (int b : g[u]) {
                if (b != p) {
                    stk.push(new int[] {b, u, rem - 1});
                }
            }
        }
        return cnt;
    }
}
