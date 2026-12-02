// clang-format off
// ============================================================================
// 1208. 尽可能使字符串相等 - 方法三：双指针（非收缩窗口）
// 【算法思路】
// 1. 题目只求最大可行长度，无需在超预算时把窗口缩回合法状态，只需保证窗口宽度单调不减即可。
// 2. 每次右移 r 累加开销，若 cost > maxCost 则将左指针 l 仅右移 1 位保持窗口长度不变；遍历结束后最终窗口宽度 n - l 即为历史最大可行长度。
// 【图示推演】
// s = 「abcd」, t = 「bcdf」, 开销 [1, 1, 1, 2], maxCost = 3
// r=0..2: l=0, cost=3 <= 3 (窗口宽 3)
// r=3: cost=5 > 3 -> l 右移 1 位至 l=1, cost=4 (窗口宽保持 3) -> 返回 n - l = 3
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int cost = 0, l = 0;
        for (int r = 0; r < n; ++r) {
            cost += Math.abs(s.charAt(r) - t.charAt(r));
            // 超预算时左指针仅前进 1 步，维持非收缩窗口
            if (cost > maxCost) {
                cost -= Math.abs(s.charAt(l) - t.charAt(l));
                ++l;
            }
        }
        // 返回最终窗口宽度 n - l
        return n - l;
    }
}
