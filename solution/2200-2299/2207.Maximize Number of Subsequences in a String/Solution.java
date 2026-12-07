// clang-format off
// ============================================================================
// 2207. 字符串中最多数目的子序列 - 方法一：一次遍历 + 贪心计数
// 【题目描述】
// 给你一个下标从 0 开始的字符串 text 和另一个下标从 0 开始且长度为 2 的字符串 pattern ，两者都只包含小写英文字母。
//
// 你可以在 text 中任意位置插入 一个 字符，这个插入的字符必须是 pattern[0] 或者 pattern[1] 。注意，这个字符可以插入在 text 开头或者结尾的位置。
//
// 请你返回插入一个字符后，text 中最多包含多少个等于 pattern 的 子序列 。
//
// 子序列 指的是将一个字符串删除若干个字符后（也可以不删除），剩余字符保持原本顺序得到的字符串。
//
// 示例 1：
//
// 输入：text = "abdcdbc", pattern = "ac"
// 输出：4
// 解释：
// 如果我们在 text[1] 和 text[2] 之间添加 pattern[0] = 'a' ，那么我们得到 "abadcdbc" 。那么 "ac" 作为子序列出现 4 次。
// 其他得到 4 个 "ac" 子序列的方案还有 "aabdcdbc" 和 "abdacdbc" 。
// 但是，"abdcadbc" ，"abdccdbc" 和 "abdcdbcc" 这些字符串虽然是可行的插入方案，但是只出现了 3 次 "ac" 子序列，所以不是最优解。
// 可以证明插入一个字符后，无法得到超过 4 个 "ac" 子序列。
//
// 示例 2：
//
// 输入：text = "aabb", pattern = "ab"
// 输出：6
// 解释：
// 可以得到 6 个 "ab" 子序列的部分方案为 "aaabb" ，"aaabb" 和 "aabbb" 。
//
// 提示：
//
// - 1 <= text.length <= 10^5
//
// - pattern.length == 2
//
// - text 和 pattern 都只包含小写英文字母。
//
// 【算法思路】
// 从左到右遍历 text，用 x、y 分别记录已出现的 pattern[0] 和 pattern[1] 的个数。每当遇到 c == pattern[1] 时，它能与前面所有 x 个 pattern[0] 组成子序列，因此 ans += x（注意：当 pattern[0] == pattern[1] 时必须先结算 pattern[1] 再递增 x，避免当前字符与自身配对）。
// 对于额外插入的一个字符：若在 text 开头插入 pattern[0]，可与全部 y 个 pattern[1] 配对（新增 y 个）；若在 text 结尾插入 pattern[1]，可与全部 x 个 pattern[0] 配对（新增 x 个）。贪心取 max(x, y) 加到 ans 中即可。
// 【图示推演】
// 以 text = 「abdcdbc」, pattern = 「ac」 为例：
// 遍历 text：遇到 'a' -> x=1；遇到第 1 个 'c' -> y=1, ans+=1(1)；遇到第 2 个 'c' -> y=2, ans+=1(2)
// 原串共有 ans = 2 个 「ac」，且 x = 1, y = 2
// 在开头插 'a' 可新增 y=2 个，在结尾插 'c' 可新增 x=1 个 -> ans + max(1, 2) = 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 text 长度，只需一次线性扫描。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public long maximumSubsequenceCount(String text, String pattern) {
        long ans = 0;
        int x = 0, y = 0;
        for (int i = 0; i < text.length(); ++i) {
            // 先判断 pattern[1] 再判断 pattern[0]，防止相同字符自配对
            if (text.charAt(i) == pattern.charAt(1)) {
                ++y;
                // 累加当前 pattern[1] 能与前面 pattern[0] 形成的子序列数
                ans += x;
            }
            if (text.charAt(i) == pattern.charAt(0)) {
                ++x;
            }
        }
        // 贪心加上 max(x, y) 作为插入一个字符后的最大增量
        ans += Math.max(x, y);
        return ans;
    }
}
