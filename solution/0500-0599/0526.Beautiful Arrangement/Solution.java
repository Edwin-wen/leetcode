// clang-format off
// ============================================================================
// 526. 优美的排列 - 方法一：预处理合法候选 + 回溯搜索
//
// 【题目描述】
// 假设有从 1 到 n 的 n 个整数。用这些整数构造一个数组 perm（下标从 1 开始），只要满足下述条件 之一 ，该数组就是一个 优美的排列 ：
//
// - perm[i] 能够被 i 整除
//
// - i 能够被 perm[i] 整除
//
// 给你一个整数 n ，返回可以构造的 优美排列 的 数量 。
//
// 示例 1：
//
// 输入：n = 2
// 输出：2
// 解释：
// 第 1 个优美的排列是 [1,2]：
// - perm[1] = 1 能被 i = 1 整除
// - perm[2] = 2 能被 i = 2 整除
// 第 2 个优美的排列是 [2,1]:
// - perm[1] = 2 能被 i = 1 整除
// - i = 2 能被 perm[2] = 1 整除
//
// 示例 2：
//
// 输入：n = 1
// 输出：1
//
// 提示：
//
// - 1 <= n <= 15
//
// 【算法思路】
// 对于第 i 个位置（1 <= i <= n），能填入的数字 j 必须满足 i % j == 0 或 j % i == 0。
// 预先计算每个位置 i 对应的所有合法数字列表 match[i]，然后从位置 1 开始深度优先回溯搜索，配合 vis 数组标记数字 j 是否已被使用。
// 当搜索深度到达 i == n + 1 时，说明 1..n 所有位置均已合法填充，方案数 ans 加 1 并回溯。
//
// 【图示推演】
// 示例：n = 2，预处理 match[1] = [1, 2], match[2] = [1, 2]
// dfs(1) ─┬─ 选 j=1 -> vis[1]=true -> dfs(2): 仅 j=2 未用 -> dfs(3) 命中 ans=1
//         └─ 选 j=2 -> vis[2]=true -> dfs(2): 仅 j=1 未用 -> dfs(3) 命中 ans=2
// 搜索结束，返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(k)，其中 k 为搜索树中合法部分排列的状态总数，远小于 n!（n <= 15 时可高效通过）。
// - 空间复杂度：O(n^2)，预处理邻接表 match 最多存储 n^2 个候选对，递归栈与 vis 数组占 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int ans;
    private boolean[] vis;
    private Map<Integer, List<Integer>> match;

    public int countArrangement(int n) {
        this.n = n;
        ans = 0;
        vis = new boolean[n + 1];
        match = new HashMap<>();
        // 预处理位置 i 可填入的合法数字表 match
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (i % j == 0 || j % i == 0) {
                    match.computeIfAbsent(i, k -> new ArrayList<>()).add(j);
                }
            }
        }
        dfs(1);
        return ans;
    }

    private void dfs(int i) {
        // 全部位置填完时方案数加一并返回
        if (i == n + 1) {
            ++ans;
            return;
        }
        if (!match.containsKey(i)) {
            return;
        }
        for (int j : match.get(i)) {
            // 跳过已使用数字，选中后递归下一位置并在回溯时撤销标记
            if (!vis[j]) {
                vis[j] = true;
                dfs(i + 1);
                vis[j] = false;
            }
        }
    }
}