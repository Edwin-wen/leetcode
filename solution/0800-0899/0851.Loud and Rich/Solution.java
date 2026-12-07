// clang-format off
// ============================================================================
// 851. 喧闹和富有 - 方法一：记忆化 DFS
// 【题目描述】
// 有一组 n 个人作为实验对象，从 0 到 n - 1 编号，其中每个人都有不同数目的钱，以及不同程度的安静值（quietness）。为了方便起见，我们将编号为 x 的人简称为 "person x "。
//
// 给你一个数组 richer ，其中 richer[i] = [a_i, b_i] 表示 person a_i 比 person b_i 更有钱。另给你一个整数数组 quiet ，其中 quiet[i] 是 person i 的安静值。richer 中所给出的数据 逻辑自洽（也就是说，在 person x 比 person y 更有钱的同时，不会出现 person y 比 person x 更有钱的情况 ）。
//
// 现在，返回一个整数数组 answer 作为答案，其中 answer[x] = y 的前提是，在所有拥有的钱肯定不少于 person x 的人中，person y 是最不安静的人（也就是安静值 quiet[y] 最小的人）。
//
// 示例 1：
//
// 输入：richer = [[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]], quiet = [3,2,5,4,6,1,7,0]
// 输出：[5,5,2,5,4,5,6,7]
// 解释：
// answer[0] = 5，
// person 5 比 person 3 有更多的钱，person 3 比 person 1 有更多的钱，person 1 比 person 0 有更多的钱。
// 唯一较为安静（有较低的安静值 quiet[x]）的人是 person 7，
// 但是目前还不清楚他是否比 person 0 更有钱。
// answer[7] = 7，
// 在所有拥有的钱肯定不少于 person 7 的人中（这可能包括 person 3，4，5，6 以及 7），
// 最安静（有较低安静值 quiet[x]）的人是 person 7。
// 其他的答案也可以用类似的推理来解释。
//
// 示例 2：
//
// 输入：richer = [], quiet = [0]
// 输出：[0]
//
// 提示：
//
// - n == quiet.length
//
// - 1 <= n <= 500
//
// - 0 <= quiet[i] < n
//
// - quiet 的所有值 互不相同
//
// - 0 <= richer.length <= n * (n - 1) / 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - richer 中的所有数对 互不相同
//
// - 对 richer 的观察在逻辑上是一致的
//
// 【算法思路】
// richer[i] = [a, b] 表示 a 比 b 更有钱，且关系逻辑自洽构成有向无环图（DAG）。构建从穷人 b 指向富人 a 的有向边。
// 对每个人 i 进行记忆化 DFS：先初始化 ans[i] = i，再递归求解所有更富有邻居 j 的答案 ans[j]，取其中 quiet 值最小者更新 ans[i]。
// 记忆化保证每个节点仅被深入计算一次，避免重复遍历共用子图。
//
// 【图示推演】
// richer: 5─>3, 4─>3, 6─>3, 3─>1─>0 (边按「更富─>较穷」表示，建图为反向边 0─>1─>3─>{4,5,6})
// quiet = [3,2,5,4,6,1,7,0]
// dfs(3): 遍历 4(q=6), 5(q=1), 6(q=7), 加上自身 3(q=4) ─> ans[3] = 5
// dfs(1): 复用 ans[3]=5(q=1) < quiet[1]=2 ─> ans[1] = 5
// dfs(0): 复用 ans[1]=5(q=1) < quiet[0]=3 ─> ans[0] = 5
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为人数，m 为 richer 边数，每个点与每条边仅访问一次。
// 空间复杂度：O(n + m)，用于存储邻接表、答案数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int n;
    private int[] quiet;
    private int[] ans;

    public int[] loudAndRich(int[][] richer, int[] quiet) {
        n = quiet.length;
        this.quiet = quiet;
        g = new List[n];
        ans = new int[n];
        Arrays.fill(ans, -1);
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var r : richer) {
            // 构建反向有向图：由穷人指向更富有的人
            g[r[1]].add(r[0]);
        }
        for (int i = 0; i < n; ++i) {
            dfs(i);
        }
        return ans;
    }

    private void dfs(int i) {
        // 若 ans[i] 已求出则直接返回，实现记忆化剪枝
        if (ans[i] != -1) {
            return;
        }
        ans[i] = i;
        for (int j : g[i]) {
            dfs(j);
            // 比较邻居最优人选与当前最优人选的安静值
            if (quiet[ans[j]] < quiet[ans[i]]) {
                ans[i] = ans[j];
            }
        }
    }
}