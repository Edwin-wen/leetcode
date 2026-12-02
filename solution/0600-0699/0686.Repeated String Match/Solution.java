// clang-format off
// ============================================================================
// 686. 重复叠加字符串匹配 - 方法一：计算最小叠加下界 + 子串匹配
//
// 【算法思路】
// 若要使 b 成为 a 重复叠加后的子串，叠加后的长度至少不小于 b 的长度 n，因此最小重复次数的下界为 ans = ceil(n / m)，其中 m = len(a)。
// 由于 b 最多只在首尾两端各跨过一个 a 的部分片段，实际若存在匹配，重复次数必然不会超过 ceil(n / m) + 1（代码中连续检测 ans、ans + 1、ans + 2 共 3 次以稳妥覆盖跨界对齐）。
// 从重复 ans 次的字符串 t 开始，每次检查 b 是否为 t 的子串：命中即返回当前 ans；否则追加一个 a 并令 ans 加 1。若 3 次均未命中则返回 -1。
//
// 【图示推演】
// 示例：a = 「abcd」(m=4), b = 「cdabcdab」(n=8)
// 最小次数下界：ans = ceil(8 / 4) = 2，初始 t = 「abcdabcd」
// 第 1 次检查(ans=2): 「cdabcdab」不在「abcdabcd」中 -> 追加 a，ans=3，t = 「abcdabcdabcd」
// 第 2 次检查(ans=3): 「ab[cdabcdab]cd」命中子串 -> 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)（最坏子串匹配复杂度，若底层使用 KMP/Two-Way 可达 O(m + n)），其中 m、n 分别为 a 与 b 的长度。
// - 空间复杂度：O(m + n)，拼接后的字符串 t 长度不超过 n + 2m。
// ============================================================================
// clang-format on

class Solution {
    public int repeatedStringMatch(String a, String b) {
        int m = a.length(), n = b.length();
        // 计算使总长度不少于 b 的最小重复次数下界
        int ans = (n + m - 1) / m;
        StringBuilder t = new StringBuilder(a.repeat(ans));
        // 连续检验至多三次递增，覆盖跨边界起始的所有可能
        for (int i = 0; i < 3; ++i) {
            // 若包含 b 则立刻返回当前叠加次数
            if (t.toString().contains(b)) {
                return ans;
            }
            ++ans;
            t.append(a);
        }
        return -1;
    }
}