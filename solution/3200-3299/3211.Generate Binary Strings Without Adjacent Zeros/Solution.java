// clang-format off
// ============================================================================
// 3211. 生成不含相邻零的二进制字符串 - 方法一：DFS
// 【算法思路】
// 有效字符串等价于不含相邻两个 '0' 的长度为 n 的二进制串。
// 使用深度优先搜索逐位构造当前路径 t：在位置 i 可尝试填入 '0' 或 '1'，填 '1' 始终合法，填 '0' 仅当 i == 0 或前一位 t[i - 1] == '1' 时合法。
// 当递归深度到达 n 时将当前路径加入答案，并在递归返回时回溯弹出字符。
// 【图示推演】
// 以 n = 3 为例，合法搜索路径如下：
// i=0 选 '0' -> i=1 只能选 '1' -> i=2 选 '0'/'1' -> 「010」, 「011」
// i=0 选 '1' -> i=1 选 '0' -> i=2 只能选 '1' -> 「101」
// i=0 选 '1' -> i=1 选 '1' -> i=2 选 '0'/'1' -> 「110」, 「111」
// 【复杂度分析】
// 时间复杂度 O(n * 2^n)，空间复杂度 O(n)，其中 n 为二进制字符串长度。
// ============================================================================
// clang-format on

class Solution {
    private List<String> ans = new ArrayList<>();
    private StringBuilder t = new StringBuilder();
    private int n;

    public List<String> validStrings(int n) {
        this.n = n;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 到达长度 n 时将当前构造结果加入答案列表
        if (i >= n) {
            ans.add(t.toString());
            return;
        }
        for (int j = 0; j < 2; ++j) {
            // 仅当不产生相邻 '0' 时允许继续向下搜索
            if ((j == 0 && (i == 0 || t.charAt(i - 1) == '1')) || j == 1) {
                t.append(j);
                dfs(i + 1);
                // 回溯删除刚追加的字符
                t.deleteCharAt(t.length() - 1);
            }
        }
    }
}