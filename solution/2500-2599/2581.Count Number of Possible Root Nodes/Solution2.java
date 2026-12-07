// clang-format off
// ============================================================================
// 2581. 统计可能的树根数目 - 方法二：换根 DP + 显式栈
//
// 【题目描述】
// Alice 有一棵 n 个节点的树，节点编号为 0 到 n - 1 。树用一个长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [a_i, b_i] ，表示树中节点 a_i 和 b_i 之间有一条边。
//
// Alice 想要 Bob 找到这棵树的根。她允许 Bob 对这棵树进行若干次 猜测 。每一次猜测，Bob 做如下事情：
//
// - 选择两个 不相等 的整数 u 和 v ，且树中必须存在边 [u, v] 。
//
// - Bob 猜测树中 u 是 v 的 父节点 。
//
// Bob 的猜测用二维整数数组 guesses 表示，其中 guesses[j] = [u_j, v_j] 表示 Bob 猜 u_j 是 v_j 的父节点。
//
// Alice 非常懒，她不想逐个回答 Bob 的猜测，只告诉 Bob 这些猜测里面 至少 有 k 个猜测的结果为 true 。
//
// 给你二维整数数组 edges ，Bob 的所有猜测和整数 k ，请你返回可能成为树根的 节点数目 。如果没有这样的树，则返回 0。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[0,1],[1,2],[1,3],[4,2]], guesses = [[1,3],[0,1],[1,0],[2,4]], k = 3
// 输出：3
// 解释：
// 根为节点 0 ，正确的猜测为 [1,3], [0,1], [2,4]
// 根为节点 1 ，正确的猜测为 [1,3], [1,0], [2,4]
// 根为节点 2 ，正确的猜测为 [1,3], [1,0], [2,4]
// 根为节点 3 ，正确的猜测为 [1,0], [2,4]
// 根为节点 4 ，正确的猜测为 [1,3], [1,0]
// 节点 0 ，1 或 2 为根时，可以得到 3 个正确的猜测。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [[0,1],[1,2],[2,3],[3,4]], guesses = [[1,0],[3,4],[2,1],[3,2]], k = 1
// 输出：5
// 解释：
// 根为节点 0 ，正确的猜测为 [3,4]
// 根为节点 1 ，正确的猜测为 [1,0], [3,4]
// 根为节点 2 ，正确的猜测为 [1,0], [2,1], [3,4]
// 根为节点 3 ，正确的猜测为 [1,0], [2,1], [3,2], [3,4]
// 根为节点 4 ，正确的猜测为 [1,0], [2,1], [3,2]
// 任何节点为根，都至少有 1 个正确的猜测。
//
// 提示：
//
// - edges.length == n - 1
//
// - 2 <= n <= 10^5
//
// - 1 <= guesses.length <= 10^5
//
// - 0 <= a_i, b_i, u_j, v_j <= n - 1
//
// - a_i != b_i
//
// - u_j != v_j
//
// - edges 表示一棵有效的树。
//
// - guesses[j] 是树中的一条边。
//
// - guesses 是唯一的。
//
// - 0 <= k <= guesses.length
//
// 【算法思路】
// 换根 DP 原理与方法一完全一致，但当树退化为长度为 10^5 的链时，递归 DFS 可能导致调用栈溢出。
// 本方法用两个显式栈迭代完成两遍遍历：
//   1) 第一遍栈 stk 存放 (i, fa)，从 0 出发累加所有顺向边 gs[(i, j)] 得到以 0 为根的猜中数 cnt；
//   2) 第二遍栈 walk 存放 (i, fa, c)，直接将换根后的猜中数 c - gs[(i, j)] + gs[(j, i)] 随栈帧压入，
//      出栈时若 c >= k 则 ans++，无需回溯恢复全局变量。
//
// 【图示推演】
// 以 0 - 1 - 2 为例，guesses = [[0,1], [1,0]]：
//   第一遍栈：从 0 到 1 命中 (0,1) -> cnt = 1
//   第二遍栈：初始 (0, -1, 1) -> 压入 (1, 0, 1 - 1 + 1 = 1) -> 压入 (2, 1, 1 - 0 + 0 = 1)
//   每次弹出检查 c >= k 并累计合法树根数。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n + m)，邻接表、哈希表及显式栈共占 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int rootCount(int[][] edges, int[][] guesses, int k) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, e -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        Map<Long, Integer> gs = new HashMap<>();
        for (var e : guesses) {
            gs.merge(1L * e[0] * n + e[1], 1, Integer::sum);
        }
        int cnt = 0;
        // 使用 ArrayDeque 显式栈完成第一遍遍历，统计 0 为根的猜中数
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1];
            for (int j : g[i]) {
                if (j != fa) {
                    cnt += gs.getOrDefault(1L * i * n + j, 0);
                    stk.push(new int[] {j, i});
                }
            }
        }
        int ans = 0;
        // 第二遍显式栈换根，直接把新计数传入子帧无需回溯
        Deque<int[]> walk = new ArrayDeque<>();
        walk.push(new int[] {0, -1, cnt});
        while (!walk.isEmpty()) {
            int[] cur = walk.pop();
            int i = cur[0], fa = cur[1], c = cur[2];
            if (c >= k) {
                ++ans;
            }
            for (int j : g[i]) {
                if (j != fa) {
                    int a = gs.getOrDefault(1L * i * n + j, 0);
                    int b = gs.getOrDefault(1L * j * n + i, 0);
                    // 计算以 j 为根的猜中数 c - a + b 并入栈
                    walk.push(new int[] {j, i, c - a + b});
                }
            }
        }
        return ans;
    }
}
