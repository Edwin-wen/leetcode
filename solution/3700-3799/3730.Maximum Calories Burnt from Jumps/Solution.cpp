// clang-format off
// ============================================================================
// 3730. 跳跃燃烧的最大卡路里 - 方法一：贪心 + 排序
//
// 【算法思路】
// 每次跳跃的卡路里消耗为高度差的平方 (a - b)^2，从地面高度 0 出发且每个方块恰好跳一次。
// 为了最大化平方和，应让每次跳跃的落差尽可能大：将 heights 升序排序后，使用双指针 l, r，
// 从地面 0 先跳到最高方块 heights[r]，再跳到最低方块 heights[l]，如此在最高与最低之间交替向中间收缩。
//
// 【图示推演】
// 以 heights = [1, 7, 9] 为例，排序后 [1, 7, 9]，初始 pre = 0, l = 0, r = 2：
// 1. l=0 < r=2: 0 -> 9 (+81), 9 -> 1 (+64), pre = 1, l = 1, r = 1
// 2. 循环结束，跳到中间块 heights[1] = 7: 1 -> 7 (+36)
// 总消耗 = 81 + 64 + 36 = 181。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要开销为对 heights 排序。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxCaloriesBurnt(vector<int>& heights) {
        // 将方块高度升序排序，便于双指针交替选取极值
        ranges::sort(heights);
        long long ans = 0;
        int pre = 0;
        int r = heights.size() - 1;
        for (int l = 0; l < r; ++l, --r) {
            // 从上一位置跳到当前最高块 heights[r]
            ans += 1LL * (heights[r] - pre) * (heights[r] - pre);
            // 再从最高块跳到当前最低块 heights[l]
            ans += 1LL * (heights[l] - heights[r]) * (heights[l] - heights[r]);
            pre = heights[l];
        }
        // 若 n 为奇数则跳到中间块；若 n 为偶数则 heights[r]==pre 增量为 0
        ans += 1LL * (heights[r] - pre) * (heights[r] - pre);
        return ans;
    }
};
