// clang-format off
// ============================================================================
// 3301. 高度互不相同的最大塔高和 - 方法一：排序 + 贪心
// 【算法思路】
// 要使所有塔的高度互不相同且总和最大，应优先为上限更高的塔分配尽可能大的高度，避免矮塔占用高塔本可使用的高度。
// 将 maximumHeight 降序排列，维护上一座塔已分配的高度 mx：当前塔最多可取 x = min(maximumHeight[i], mx - 1)；若 x <= 0 说明无法分配正整数高度，直接返回 -1，否则累加 x 并更新 mx = x。
// 【图示推演】
// maximumHeight = [2, 3, 4, 3] -> 降序排序: [4, 3, 3, 2]
// i=0 (4): x = min(4, inf-1) = 4, ans = 4, mx = 4
// i=1 (3): x = min(3, 3)     = 3, ans = 7, mx = 3
// i=2 (3): x = min(3, 2)     = 2, ans = 9, mx = 2
// i=3 (2): x = min(2, 1)     = 1, ans = 10, mx = 1 -> 返回 10
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导。
// 空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    public long maximumTotalSum(int[] maximumHeight) {
        long ans = 0;
        int mx = 1 << 30;
        // 升序排序后倒序遍历，等价于从大到小分配
        Arrays.sort(maximumHeight);
        for (int i = maximumHeight.length - 1; i >= 0; --i) {
            // 当前塔分配不超过自身上限且小于 mx 的最大高度
            int x = Math.min(maximumHeight[i], mx - 1);
            // 无法分配正整数高度时直接返回 -1
            if (x <= 0) {
                return -1;
            }
            ans += x;
            mx = x;
        }
        return ans;
    }
}
