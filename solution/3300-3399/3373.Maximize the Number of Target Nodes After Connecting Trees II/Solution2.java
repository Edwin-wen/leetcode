// clang-format off
// ============================================================================
// 3373. 连接两棵树后最大目标节点数目 II - 方法二：二分图染色 (显式栈)
// 【题目描述】
// 有两棵 无向 树，分别有 n 和 m 个树节点。两棵树中的节点编号分别为[0, n - 1] 和 [0, m - 1] 中的整数。
//
// 给你两个二维整数 edges1 和 edges2 ，长度分别为 n - 1 和 m - 1 ，其中 edges1[i] = [a_i, b_i] 表示第一棵树中节点 a_i 和 b_i 之间有一条边，edges2[i] = [u_i, v_i] 表示第二棵树中节点 u_i 和 v_i 之间有一条边。
//
// 如果节点 u 和节点 v 之间路径的边数是偶数，那么我们称节点 u 是节点 v 的 目标节点 。注意 ，一个节点一定是它自己的 目标节点 。
//
// 请你返回一个长度为 n 的整数数组 answer ，answer[i] 表示将第一棵树中的一个节点与第二棵树中的一个节点连接一条边后，第一棵树中节点 i 的 目标节点 数目的 最大值 。
//
// 注意 ，每个查询相互独立。意味着进行下一次查询之前，你需要先把刚添加的边给删掉。
//
// 示例 1：
//
// 输入：edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]]
//
// 输出：[8,7,7,8,8]
//
// 解释：
//
// - 对于 i = 0 ，连接第一棵树中的节点 0 和第二棵树中的节点 0 。
//
// - 对于 i = 1 ，连接第一棵树中的节点 1 和第二棵树中的节点 4 。
//
// - 对于 i = 2 ，连接第一棵树中的节点 2 和第二棵树中的节点 7 。
//
// - 对于 i = 3 ，连接第一棵树中的节点 3 和第二棵树中的节点 0 。
//
// - 对于 i = 4 ，连接第一棵树中的节点 4 和第二棵树中的节点 4 。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]]
//
// 输出：[3,6,6,6,6]
//
// 解释：
//
// 对于每个 i ，连接第一棵树中的节点 i 和第二棵树中的任意一个节点。
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n, m <= 10^5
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
// 【算法思路】
// 利用树的二分性，与方法一相同：分别统计两棵树中两种深度奇偶性（0/1）的节点数量，答案为 cnt1[c1[i]] + max(cnt2[0], cnt2[1])。
// 由于 n, m <= 10^5，树退化为链时递归 DFS 可能栈溢出，故使用显式栈保存 (节点 a, 父节点 fa, 颜色 d)，每次扩展子节点时将颜色翻转为 d ^ 1。
// 【图示推演】
// 显式栈染色过程（从根 0 开始）：
// 1. 初始栈: [(0, -1, 0)]
// 2. 弹出 (0, -1, 0): c[0]=0, cnt[0]++, 压入邻居 (b, 0, 1)
// 3. 弹出 (b, 0, 1): c[b]=1, cnt[1]++, 压入邻居 (c, b, 0)
// 4. 两棵树染色完成后，对树 1 每个节点 i 计算 cnt1[c1[i]] + max(cnt2[0], cnt2[1])
// 【复杂度分析】
// 时间复杂度：O(n + m)，两棵树各线性遍历一次。空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        var g1 = build(edges1);
        var g2 = build(edges2);
        int n = g1.length, m = g2.length;
        int[] c1 = new int[n];
        int[] c2 = new int[m];
        int[] cnt1 = new int[2];
        int[] cnt2 = new int[2];
        dfs(g2, c2, cnt2);
        dfs(g1, c1, cnt1);
        // 第二棵树最优贡献为两色节点数的较大值
        int t = Math.max(cnt2[0], cnt2[1]);
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = t + cnt1[c1[i]];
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

    private void dfs(List<Integer>[] g, int[] c, int[] cnt) {
        // 显式栈存 [节点, 父节点, 颜色] 进行迭代染色
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], d = cur[2];
            c[a] = d;
            cnt[d]++;
            for (int b : g[a]) {
                if (b != fa) {
                    // 子节点入栈时用 d ^ 1 翻转颜色
                    stk.push(new int[] {b, a, d ^ 1});
                }
            }
        }
    }
}
