// clang-format off
// ============================================================================
// 1208. 尽可能使字符串相等 - 方法二：双指针（滑动窗口）
// 【算法思路】
// 1. 每个位置的转化开销非负，右指针 r 右移时窗口开销单调不减，左指针 l 右移时窗口开销单调不增。
// 2. 右指针逐步扩张并累加开销 cost，当 cost > maxCost 时循环右移左指针 l 扣除左侧开销直至满足预算，同时用 r - l + 1 更新最大长度。
// 【图示推演】
// s = 「abcd」, t = 「bcdf」, 逐位开销 [1, 1, 1, 2], maxCost = 3
// r=0..2: 窗口 [0..2], cost=3 <= 3, ans=3
// r=3: cost=5 > 3 -> 收缩 l=0,1 至 l=2, 窗口 [2..3], cost=3, ans=max(3,2)=3
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各最多移动 n 次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int ans = 0, cost = 0;
        for (int l = 0, r = 0; r < n; ++r) {
            cost += Math.abs(s.charAt(r) - t.charAt(r));
            // 超出预算时收缩左边界直至窗口合法
            while (cost > maxCost) {
                cost -= Math.abs(s.charAt(l) - t.charAt(l));
                ++l;
            }
            // 用当前合法窗口长度更新答案
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}
