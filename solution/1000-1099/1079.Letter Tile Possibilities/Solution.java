// clang-format off
// ============================================================================
// 1079. 活字印刷 - 方法一：频次统计 + 回溯搜索
// 【算法思路】
// 为避免相同字母产生重复排列，先统计 26 个大写字母各自的出现次数 cnt。
// 在 dfs(cnt) 中枚举所有剩余次数大于 0 的字母：选用该字母即构成一个新的非空序列（res++），将其计数减 1 后递归统计后续可扩展的序列数，回溯时恢复计数。
// 【图示推演】
// 以 tiles = 「AAB」 为例，初始 cnt = {A:2, B:1}：
//   选 A (res+1) -> 剩 {A:1, B:1}: 选 A -> 「AA」 -> 选 B -> 「AAB」; 选 B -> 「AB」 -> 选 A -> 「ABA」
//   选 B (res+1) -> 剩 {A:2, B:0}: 选 A -> 「BA」 -> 选 A -> 「BAA」
// 共统计出 8 个不同的非空序列
// 【复杂度分析】
// 时间复杂度：O(n * n!)，n 为 tiles 长度，最多枚举所有不重复排列；空间复杂度：O(n)，递归栈深度不超过 n。
// ============================================================================
// clang-format on

class Solution {
    public int numTilePossibilities(String tiles) {
        int[] cnt = new int[26];
        for (char c : tiles.toCharArray()) {
            // 统计各字母的初始频次
            ++cnt[c - 'A'];
        }
        return dfs(cnt);
    }

    private int dfs(int[] cnt) {
        int res = 0;
        for (int i = 0; i < cnt.length; ++i) {
            // 枚举剩余次数大于 0 的字母，防止同层重复枚举
            if (cnt[i] > 0) {
                ++res;
                --cnt[i];
                // 扣除当前字母计数后递归统计，返回后恢复计数完成回溯
                res += dfs(cnt);
                ++cnt[i];
            }
        }
        return res;
    }
}