// clang-format off
// ============================================================================
// 984. 不含 AAA 或 BBB 的字符串 - 方法一：贪心 + 构造
// 【算法思路】
// 为了避免出现连续三个相同字母，应优先消耗剩余数量更多的字母，并用另一个字母将其隔开。
// 当 a 和 b 均大于 0 时循环构造：若 a > b 则拼接 「aab」；若 a < b 则拼接 「bba」；若 a == b 则拼接 「ab」。循环结束后将剩余的单种字母直接追加到末尾。
// 【图示推演】
// 示例：a = 4, b = 1
//   初始：a=4, b=1 -> a > b，拼接 「aab」，剩余 a=2, b=0
//   循环结束（b == 0），追加剩余 2 个 「a」 -> 「aabaa」
//   验证：不含 「aaa」 或 「bbb」，且恰好 4 个 a、1 个 b
// 【复杂度分析】
// 时间复杂度：O(a + b)，每次循环至少消耗两个字符。空间复杂度：O(1)（不计返回字符串空间）。
// ============================================================================
// clang-format on

class Solution {
    public String strWithout3a3b(int a, int b) {
        StringBuilder ans = new StringBuilder();
        while (a > 0 && b > 0) {
            // a 更多时拼接 aab，避免后续 a 堆积
            if (a > b) {
                ans.append("aab");
                a -= 2;
                b -= 1;
            // b 更多时拼接 bba，避免后续 b 堆积
            } else if (a < b) {
                ans.append("bba");
                a -= 1;
                b -= 2;
            // 数量相等时交替拼接 ab
            } else {
                ans.append("ab");
                --a;
                --b;
            }
        }
        // 循环结束后追加剩余的单个字母
        if (a > 0) {
            ans.append("a".repeat(a));
        }
        if (b > 0) {
            ans.append("b".repeat(b));
        }
        return ans.toString();
    }
}