// clang-format off
// ============================================================================
// 267. 回文排列 II - 方法一：频次校验 + 由中心向两侧回溯
//
// 【题目描述】
// 给定一个字符串 s ，返回 其重新排列组合后可能构成的所有回文字符串，并去除重复的组合 。
//
// 你可以按 任意顺序 返回答案。如果 s 不能形成任何回文排列时，则返回一个空列表。
//
// 示例 1：
//
// 输入: s = "aabb"
// 输出: ["abba", "baab"]
//
// 示例 2：
//
// 输入: s = "abc"
// 输出: []
//
// 提示：
//
// - 1 <= s.length <= 16
//
// - s 仅由小写英文字母组成
//
// 【算法思路】
// 首先统计 s 中各字符出现次数：若出现奇数次的字符超过 1 个，则无法构成任何回文排列，直接返回空列表；否则将唯一出现奇数次的字符（若存在）取出作为回文中心 mid（否则 mid 为空串）。
// 随后从中心串 mid 出发执行回溯 dfs(t)：遍历所有剩余次数大于 1 的不同字符 c，将其可用次数减 2 并左右对称拼接为 c + t + c 后继续递归，返回时恢复次数。
// 由于每次枚举的是「不同的字符键」而非下标位置，天然避免了重复排列；当 t 长度等于原串长度 n 时收集一个有效结果。
//
// 【图示推演】
// 以 s = 「aabb」 为例（cnt={'a':2, 'b':2}, mid=「」）：
//   dfs(「」):
//     选 'a' (cnt['a']-=2): dfs(「aa」) -> 选 'b' -> dfs(「baab」) 收录「baab」
//     选 'b' (cnt['b']-=2): dfs(「bb」) -> 选 'a' -> dfs(「abba」) 收录「abba」
// 最终返回 [「baab」, 「abba」]
//
// 【复杂度分析】
// 时间复杂度：O((n/2 + 1) * (n/2)!) 级别，最多生成 (n/2)! 个半边排列，每次拼接耗时 O(n)。
// 空间复杂度：O(n)，递归栈深度不超过 n/2 + 1，字符计数表为常数空间 O(|Σ|)。
// ============================================================================
// clang-format on

class Solution {
    private List<String> ans = new ArrayList<>();
    private int[] cnt = new int[26];
    private int n;

    public List<String> generatePalindromes(String s) {
        n = s.length();
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        String mid = "";
        // 确定唯一的中心字符 mid；出现第二个奇数次字符则无解
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] % 2 == 1) {
                if (!"".equals(mid)) {
                    return ans;
                }
                mid = String.valueOf((char) (i + 'a'));
            }
        }
        dfs(mid);
        return ans;
    }

    private void dfs(String t) {
        // 拼接长度等于 n 时将回文排列加入答案
        if (t.length() == n) {
            ans.add(t);
            return;
        }
        // 枚举可用次数大于 1 的不同字母，向两侧对称扩展并回溯
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] > 1) {
                String c = String.valueOf((char) (i + 'a'));
                cnt[i] -= 2;
                dfs(c + t + c);
                cnt[i] += 2;
            }
        }
    }
}