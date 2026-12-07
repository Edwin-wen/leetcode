// clang-format off
// ============================================================================
// 1208. 尽可能使字符串相等 - 方法一：前缀和 + 二分查找
// 【题目描述】
// 给你两个长度相同的字符串，s 和 t。
//
// 将 s 中的第 i 个字符变到 t 中的第 i 个字符需要 |s[i] - t[i]| 的开销（开销可能为 0），也就是两个字符的 ASCII 码值的差的绝对值。
//
// 用于变更字符串的最大预算是 maxCost。在转化字符串时，总开销应当小于等于该预算，这也意味着字符串的转化可能是不完全的。
//
// 如果你可以将 s 的子字符串转化为它在 t 中对应的子字符串，则返回可以转化的最大长度。
//
// 如果 s 中没有子字符串可以转化成 t 中对应的子字符串，则返回 0。
//
// 示例 1：
//
// 输入：s = "abcd", t = "bcdf", maxCost = 3
// 输出：3
// 解释：s 中的 "abc" 可以变为 "bcd"。开销为 3，所以最大长度为 3。
//
// 示例 2：
//
// 输入：s = "abcd", t = "cdef", maxCost = 3
// 输出：1
// 解释：s 中的任一字符要想变成 t 中对应的字符，其开销都是 2。因此，最大长度为 1。
//
// 示例 3：
//
// 输入：s = "abcd", t = "acde", maxCost = 0
// 输出：1
// 解释：a -> a, cost = 0，字符串未发生变化，所以最大长度为 1。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - t.length == s.length
//
// - 0 <= maxCost <= 10^6
//
// - s 和 t 都只含小写英文字母。
//
// 【算法思路】
// 1. 预处理前缀和数组 f，其中 f[i] 表示将 s[0..i-1] 转化为 t[0..i-1] 的累计 ASCII 差值开销，任意子串 [i..j] 的开销可 O(1) 由 f[j+1] - f[i] 求得。
// 2. 可行子串长度具有单调性（长度 x 可行则 x - 1 必可行），在 [0, n] 上二分答案长度 mid，用 check(mid) 线性检验是否存在长度 mid 且开销 <= maxCost 的子串。
// 【图示推演】
// s = 「abcd」, t = 「bcdf」, maxCost = 3
// 逐位开销: [1, 1, 1, 2] -> 前缀和 f = [0, 1, 2, 3, 5]
// 二分 mid=3: f[3]-f[0]=3 <= 3 (可行); mid=4: f[4]-f[0]=5 > 3 (不可行) -> 答案 3
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int maxCost;
    private int[] f;
    private int n;

    public int equalSubstring(String s, String t, int maxCost) {
        n = s.length();
        f = new int[n + 1];
        this.maxCost = maxCost;
        for (int i = 0; i < n; ++i) {
            int x = Math.abs(s.charAt(i) - t.charAt(i));
            // 累加每位字符转化开销构建前缀和数组
            f[i + 1] = f[i] + x;
        }
        int l = 0, r = n;
        while (l < r) {
            // 二分枚举最大可行子串长度
            int mid = (l + r + 1) >>> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int x) {
        for (int i = 0; i + x - 1 < n; ++i) {
            int j = i + x - 1;
            // 通过前缀和差值检验长度为 x 的子串是否满足预算
            if (f[j + 1] - f[i] <= maxCost) {
                return true;
            }
        }
        return false;
    }
}