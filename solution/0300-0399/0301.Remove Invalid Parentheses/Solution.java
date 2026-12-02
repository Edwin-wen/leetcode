// clang-format off
// ============================================================================
// 301. 删除无效的括号 - 方法一：最少删除配额预处理 + DFS 剪枝
//
// 【算法思路】
// 为了只保留「删除最少括号」后的合法字符串，先线性扫描一遍字符串 s，统计出最少必须删除的左括号数量 l 和右括号数量 r（遇到 '(' 则 l++；遇到 ')' 若 l > 0 则配对抵消 l--，否则无法配对 r++）。
// 随后使用 dfs(i, l, r, lcnt, rcnt, t) 枚举每个位置删或不删：l、r 为剩余待删除额度，lcnt、rcnt 为已保留前缀中的左右括号数。
// 剪枝条件：若剩余字符数 (n - i) 小于仍需删除的总数 (l + r)，或已出现右括号多于左括号 (lcnt < rcnt)，直接剪枝返回。利用哈希集合 ans 对合法结果去重。
//
// 【图示推演】
// 示例：s = 「()())()」
// 预处理配额：扫描后得 l = 0（无多余左括号）, r = 1（需删 1 个右括号）
// DFS 枚举删除哪一个 ')'：
//   删下标 2 的 ')' -> 得 「(())()」（合法，收录）
//   删下标 3 或 4 的 ')' -> 均得 「()()()」（去重后收录一次）
// 最终返回 [「(())()」, 「()()()」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，长度为 n 的字符串至多有 2^n 种删除子序列，每次收集合法串复制耗时 O(n)。
// - 空间复杂度：O(n)（不计结果集），递归深度及临时构造串长度为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private String s;
    private int n;
    private Set<String> ans = new HashSet<>();

    public List<String> removeInvalidParentheses(String s) {
        this.s = s;
        this.n = s.length();
        int l = 0, r = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                ++l;
            // 通过线性扫描计算出最少需要删除的左、右括号数 l 和 r
            } else if (c == ')') {
                if (l > 0) {
                    --l;
                } else {
                    ++r;
                }
            }
        }
        dfs(0, l, r, 0, 0, "");
        return new ArrayList<>(ans);
    }

    private void dfs(int i, int l, int r, int lcnt, int rcnt, String t) {
        if (i == n) {
            if (l == 0 && r == 0) {
                ans.add(t);
            }
            return;
        }
        // 剪枝：剩余长度不够删掉 l+r 个字符，或前缀中右括号已多于左括号
        if (n - i < l + r || lcnt < rcnt) {
            return;
        }
        char c = s.charAt(i);
        // 若存在待删配额，尝试跳过当前左括号或右括号
        if (c == '(' && l > 0) {
            dfs(i + 1, l - 1, r, lcnt, rcnt, t);
        }
        if (c == ')' && r > 0) {
            dfs(i + 1, l, r - 1, lcnt, rcnt, t);
        }
        int x = c == '(' ? 1 : 0;
        int y = c == ')' ? 1 : 0;
        // 保留当前字符并更新左右括号累计计数
        dfs(i + 1, l, r, lcnt + x, rcnt + y, t + c);
    }
}