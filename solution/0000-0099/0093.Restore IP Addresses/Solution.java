// clang-format off
// ============================================================================
// 93. 复原 IP 地址：DFS 回溯
//
// 【算法思路】
// 合法 IP 地址由 4 个范围在 [0, 255] 且不含前导零的十进制整数构成。使用回溯函数 dfs(i) 表示从下标 i 开始切分剩余字符串，路径 t 记录当前已选出的若干 IP 段。
// 当段数等于 4 且下标恰好到达末尾 n 时收集答案；若提前用尽字符或段数已满 4 则剪枝返回。每次从 i 起向后尝试截取 1 至 3 位，若出现前导零（j > i 且 s[i] == 「0」）或数值超过 255 则停止继续加长该段。
//
// 【图示推演】
// 示例：s = 「101023」
// dfs(0) 从下标 0 尝试切分第 1 段：
// ├─ 取 「1」   -> dfs(1): 取 「0」(不可延展至「01」), 再切出 「10.23」 或 「102.3」
// │                        得到 「1.0.10.23」, 「1.0.102.3」
// ├─ 取 「10」  -> dfs(2): 切出 「1.0.23」 或 「10.2.3」
// │                        得到 「10.1.0.23」, 「10.10.2.3」
// └─ 取 「101」 -> dfs(3): 切出 「0.2.3」
//                          得到 「101.0.2.3」
//
// 【复杂度分析】
// 时间复杂度：O(3^4 * n)，递归树最多 4 层、每层至多 3 个分支，拼接 IP 耗时 O(n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private String s;
    private List<String> ans = new ArrayList<>();
    private List<String> t = new ArrayList<>();

    public List<String> restoreIpAddresses(String s) {
        n = s.length();
        this.s = s;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 恰好消耗全部数字并得到 4 段，收集合法 IP 结果
        if (i >= n && t.size() == 4) {
            ans.add(String.join(".", t));
            return;
        }
        // 字符已尽或已有 4 段但仍有剩余字符，直接回溯
        if (i >= n || t.size() >= 4) {
            return;
        }
        int x = 0;
        for (int j = i; j < Math.min(i + 3, n); ++j) {
            x = x * 10 + s.charAt(j) - '0';
            // 当前段数值越界或含前导零，停止继续向后扩展
            if (x > 255 || (s.charAt(i) == '0' && i != j)) {
                break;
            }
            t.add(s.substring(i, j + 1));
            dfs(j + 1);
            t.remove(t.size() - 1);
        }
    }
}