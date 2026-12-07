// clang-format off
// ============================================================================
// 3373. 连接两棵树后最大目标节点数目 II - 方法二：二分图染色 (显式栈)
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
