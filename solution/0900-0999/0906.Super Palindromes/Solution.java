// clang-format off
// ============================================================================
// 906. 超级回文数 - 方法一：预处理 + 枚举
// 【题目描述】
// 如果一个正整数自身是回文数，而且它也是一个回文数的平方，那么我们称这个数为 超级回文数 。
//
// 现在，给你两个以字符串形式表示的正整数 left 和 right ，统计并返回区间 [left, right] 中的 超级回文数 的数目。
//
// 示例 1：
//
// 输入：left = "4", right = "1000"
// 输出：4
// 解释：4、9、121 和 484 都是超级回文数。
// 注意 676 不是超级回文数：26 * 26 = 676 ，但是 26 不是回文数。
//
// 示例 2：
//
// 输入：left = "1", right = "2"
// 输出：1
//
// 提示：
//
// - 1 <= left.length, right.length <= 18
//
// - left 和 right 仅由数字（0 - 9）组成。
//
// - left 和 right 不含前导零。
//
// - left 和 right 表示的整数在区间 [1, 10^18 - 1] 内。
//
// - left 小于等于 right 。
//
// 【算法思路】
// 1. 超级回文数 x = p^2 < 10^18，因此其平方根 p < 10^9 且 p 本身是回文数。
// 2. 枚举 p 的前半部分 i ∈ [1, 10^5]，将 i 的字符串形式 s 与其反转拼接，分别构造偶数长度回文 (s + reverse(s)) 和奇数长度回文 (s + reverse(s[:-1]))，预处理存入数组 ps。
// 3. 查询时遍历 ps 中所有回文数 p，计算 x = p^2，若 x ∈ [left, right] 且 x 也是回文数，则答案加 1。
// 【图示推演】
// 以 left = 「4」, right = 「1000」 为例：
//   i=1 -> 构造回文 p=11(p^2=121, 回文✓), p=1(p^2=1<4)
//   i=2 -> 构造回文 p=22(p^2=484, 回文✓), p=2(p^2=4, 回文✓)
//   i=3 -> 构造回文 p=33(p^2=1089>1000), p=3(p^2=9, 回文✓)
//   区间内共 4 个超级回文数：4, 9, 121, 484。
// 【复杂度分析】
// 时间复杂度：O(M^(1/4) * log M)，其中 M <= 10^18，预处理约 2*10^5 个回文数，每次回文判断 O(log M)。
// 空间复杂度：O(M^(1/4))，用于存储预处理得到的所有回文数 ps。
// ============================================================================
// clang-format on

class Solution {
    private static long[] ps;

    static {
        ps = new long[2 * (int) 1e5];
        for (int i = 1; i <= 1e5; i++) {
            String s = Integer.toString(i);
            String t1 = new StringBuilder(s).reverse().toString();
            String t2 = new StringBuilder(s.substring(0, s.length() - 1)).reverse().toString();
            // 拼接构造偶数长度与奇数长度的回文数 p
            ps[2 * i - 2] = Long.parseLong(s + t1);
            ps[2 * i - 1] = Long.parseLong(s + t2);
        }
    }

    public int superpalindromesInRange(String left, String right) {
        long l = Long.parseLong(left);
        long r = Long.parseLong(right);
        int ans = 0;
        for (long p : ps) {
            // 计算回文数 p 的平方，检查是否在区间内且仍为回文
            long x = p * p;
            if (x >= l && x <= r && isPalindrome(x)) {
                ++ans;
            }
        }
        return ans;
    }

    private boolean isPalindrome(long x) {
        long y = 0;
        // 按十进制反转数字 x 以判断回文
        for (long t = x; t > 0; t /= 10) {
            y = y * 10 + t % 10;
        }
        return x == y;
    }
}