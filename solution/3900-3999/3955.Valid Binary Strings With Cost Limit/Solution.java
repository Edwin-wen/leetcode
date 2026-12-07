// clang-format off
// ============================================================================
// 3955. 成本限制的有效二进制字符串 - 方法一：DFS
//
// 【算法思路】
// 由于 n <= 12，采用回溯 DFS 按位构造长度为 n 的二进制字符串。定义 dfs(i, tot) 表示当前构造第 i 位、已放置的 1 的下标总和为 tot。
// 在每位 i 上，总是可以尝试放 0（成本不变）；仅当上一位不是 1 且 tot + i <= k 时才可尝试放 1（成本增加 i）。当 i == n 时将当前路径收集进答案列表，并在递归返回后回溯撤销选择。
//
// 【图示推演】
// 示例：n = 3, k = 1
// i=0: 放 '0' -> i=1: 放 '0' -> i=2: 放 '0' => 「000」(tot=0)
//                         -> i=2: 放 '1' 需要 tot+2=2>1 (剪枝)
//             -> i=1: 放 '1' (tot=1<=1) -> i=2: 只能放 '0' => 「010」
// i=0: 放 '1' (tot=0) -> i=1: 只能放 '0' -> i=2: 放 '0' => 「100」
// 最终收集：[「000」, 「010」, 「100」]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)（受无相邻 1 约束，实际有效状态数为斐波那契级别 O(n * 1.618^n)）。
// 空间复杂度：O(n)，递归栈和路径缓冲区深度均为 n（不计返回结果空间）。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int k;
    private List<String> ans;
    private StringBuilder path;

    public List<String> generateValidStrings(int n, int k) {
        this.n = n;
        this.k = k;
        ans = new ArrayList<>();
        path = new StringBuilder();

        dfs(0, 0);

        return ans;
    }

    private void dfs(int i, int tot) {
        // 递归到达终点，将当前路径转为字符串加入结果
        if (i >= n) {
            ans.add(path.toString());
            return;
        }

        // 分支一：当前位置放 '0' 并回溯
        path.append('0');
        dfs(i + 1, tot);
        path.deleteCharAt(path.length() - 1);

        // 分支二：上一位非 '1' 且成本未超限时放 '1' 并回溯
        if ((path.isEmpty() || path.charAt(path.length() - 1) == '0') && tot + i <= k) {
            path.append('1');
            dfs(i + 1, tot + i);
            path.deleteCharAt(path.length() - 1);
        }
    }
}