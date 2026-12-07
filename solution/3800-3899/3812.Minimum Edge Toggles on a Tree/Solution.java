// clang-format off
// ============================================================================
// 3812. 翻转树上最少边 - 方法一：DFS
// 【题目描述】
// 给你一棵包含 n 个节点的 无向树，节点编号从 0 到 n - 1。该树由长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [a_i, b_i] 表示树中节点 a_i 和 b_i 之间存在一条边。
//
// 另外给你两个长度为 n 的 二进制 字符串 start 和 target。对于每个节点 x，start[x] 是其初始颜色，而 target[x] 是其目标颜色。
//
// 在一次操作中，你可以选择下标为 i 的一条边并 翻转 它的两个端点。也就是说，如果这条边是 [u, v]，那么节点 u 和 v 的颜色 各自 从 '0' 变为 '1'，或者从 '1' 变为 '0'。
//
// 返回一个边下标数组，执行这些边对应的操作可以将 start 转换为 target。在所有有效序列中找出 长度最短 的序列，以 升序 返回边下标。
//
// 如果无法将 start 转换为 target，则返回一个仅包含单个元素 -1 的数组。
//
// 示例 1：
//
// [图示见题面]
//
// 输入： n = 3, edges = [[0,1],[1,2]], start = "010", target = "100"
//
// 输出： [0]
//
// 解释：
//
// 翻转下标为 0 的边，这会改变节点 0 和 1 的颜色。
//
// 字符串从 "010" 变为 "100"，与目标匹配。
//
// 示例 2：
//
// [图示见题面]
//
// 输入： n = 7, edges = [[0,1],[1,2],[2,3],[3,4],[3,5],[1,6]], start = "0011000", target = "0010001"
//
// 输出： [1,2,5]
//
// 解释：
//
// - 翻转下标为 1 的边，改变节点 1 和 2 的颜色。
//
// - 翻转下标为 2 的边，改变节点 2 和 3 的颜色。
//
// - 翻转下标为 5 的边，改变节点 1 和 6 的颜色。
//
// 执行这些操作后，结果字符串变为 "0010001"，与目标匹配。
//
// 示例 3：
//
// [图示见题面]
//
// 输入： n = 2, edges = [[0,1]], start = "00", target = "01"
//
// 输出： [-1]
//
// 解释：
//
// 不存在可以将 "00" 转换为 "01" 的边翻转序列。因此，我们返回 [-1]。
//
// 提示：
//
// - 2 <= n == start.length == target.length <= 10^5
//
// - edges.length == n - 1
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i < n
//
// - start[i] 是 '0' 或 '1'。
//
// - target[i] 是 '0' 或 '1'。
//
// - 输入数据保证 edges 构成一棵有效的树。
//
// 【算法思路】
// 树结构无环，每个叶节点若与目标颜色不同，唯一能改变它颜色的操作就是翻转其连向父节点的边。
// 自底向上递归 DFS：dfs(a, fa) 返回子树 a 处理完毕后，节点 a 是否仍需通过翻转父边来满足目标颜色。
// 若某子节点 b 返回 true，则必须翻转边 (a, b) 并记录其下标，同时将当前节点 a 的翻转需求 rev 取反；若根节点 0 最终仍返回 true 则无解，否则将答案升序返回。
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], start = 「010」, target = 「100」
//   树结构：0 -(e0)- 1 -(e1)- 2，初始需求 rev: [1, 1, 0]
//   dfs(2, 1): 叶子 rev[2]=0 -> 返回 false
//   dfs(1, 0): 子节点 2 返回 false，自身 rev[1]=1 -> 返回 true
//   dfs(0, -1): 子节点 1 返回 true -> 选边 e0，rev[0] 由 1 取反为 0 -> 返回 false
// 根节点需求已消化，返回升序边集 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数（排序耗时 O(n log n)）。
// ============================================================================
// clang-format on

class Solution {
    private final List<Integer> ans = new ArrayList<>();
    private List<int[]>[] g;
    private char[] start;
    private char[] target;

    public List<Integer> minimumFlips(int n, int[][] edges, String start, String target) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n - 1; ++i) {
            int a = edges[i][0], b = edges[i][1];
            g[a].add(new int[] {b, i});
            g[b].add(new int[] {a, i});
        }
        this.start = start.toCharArray();
        this.target = target.toCharArray();
        // 根节点若仍有未满足的翻转需求则返回 [-1]
        if (dfs(0, -1)) {
            return List.of(-1);
        }
        Collections.sort(ans);
        return ans;
    }

    private boolean dfs(int a, int fa) {
        // 初始化节点 a 的翻转需求
        boolean rev = start[a] != target[a];
        for (var e : g[a]) {
            int b = e[0], i = e[1];
            // 子节点返回 true 时必须翻转边 i，同时改变节点 a 的翻转状态
            if (b != fa && dfs(b, a)) {
                ans.add(i);
                rev = !rev;
            }
        }
        return rev;
    }
}
