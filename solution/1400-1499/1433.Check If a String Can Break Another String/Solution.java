// clang-format off
// ============================================================================
// 1433. 检查一个字符串是否可以打破另一个字符串 - 方法一：排序 + 贪心比较
// 【题目描述】
// 给你两个字符串 s1 和 s2 ，它们长度相等，请你检查是否存在一个 s1 的排列可以打破 s2 的一个排列，或者是否存在一个 s2 的排列可以打破 s1 的一个排列。
//
// 字符串 x 可以打破字符串 y （两者长度都为 n ）需满足对于所有 i（在 0 到 n - 1 之间）都有 x[i] >= y[i]（字典序意义下的顺序）。
//
// 示例 1：
//
// 输入：s1 = "abc", s2 = "xya"
// 输出：true
// 解释："ayx" 是 s2="xya" 的一个排列，"abc" 是字符串 s1="abc" 的一个排列，且 "ayx" 可以打破 "abc" 。
//
// 示例 2：
//
// 输入：s1 = "abe", s2 = "acd"
// 输出：false
// 解释：s1="abe" 的所有排列包括："abe"，"aeb"，"bae"，"bea"，"eab" 和 "eba" ，s2="acd" 的所有排列包括："acd"，"adc"，"cad"，"cda"，"dac" 和 "dca"。然而没有任何 s1 的排列可以打破 s2 的排列。也没有 s2 的排列能打破 s1 的排列。
//
// 示例 3：
//
// 输入：s1 = "leetcodee", s2 = "interview"
// 输出：true
//
// 提示：
//
// - s1.length == n
//
// - s2.length == n
//
// - 1 <= n <= 10^5
//
// - 所有字符串都只包含小写英文字母。
//
// 【算法思路】
// 若存在 s1 的某个排列能打破 s2 的某个排列，由贪心交换论证可知，将两字符串各自升序排序后逐位比较必然也能满足。
// 分别对 s1 和 s2 按字典序升序排序，检查是否对所有下标 i 都有 s1[i] >= s2[i]，或者对所有 i 都有 s2[i] >= s1[i]。
// 【图示推演】
// s1 = 「abc」, s2 = 「xya」
// 升序排序后：cs1 = ['a', 'b', 'c'], cs2 = ['a', 'x', 'y']
// 逐位比较 cs2 >= cs1：'a'>='a', 'x'>='b', 'y'>='c' -> 全部成立，返回 true
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n) 或 O(log n)（取决于排序实现与语言特性）。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        char[] cs1 = s1.toCharArray();
        char[] cs2 = s2.toCharArray();
        // 将两个字符数组分别升序排序
        Arrays.sort(cs1);
        Arrays.sort(cs2);
        // 检查是否存在任一方可逐位打破另一方
        return check(cs1, cs2) || check(cs2, cs1);
    }

    private boolean check(char[] cs1, char[] cs2) {
        for (int i = 0; i < cs1.length; ++i) {
            // 若出现 cs1[i] < cs2[i] 则无法打破
            if (cs1[i] < cs2[i]) {
                return false;
            }
        }
        return true;
    }
}