// clang-format off
// ============================================================================
// 1580. 把箱子放进仓库里 II - 方法一：预处理 + 排序 + 贪心
//
// 【算法思路】
// 1. 箱子可从左端或右端推入：房间 i 左侧沿途最小高度为 left[i]，右侧沿途最小高度为 right[i]，故房间 i 能容纳的最大箱子高度为 min(warehouse[i], max(left[i], right[i]))。
// 2. 预处理所有房间的有效容量后，将 boxes 与有效容量数组分别升序排序。
// 3. 贪心双指针匹配：从小到大遍历箱子，为每个箱子分配当前最矮但仍能装下它的房间，最大化放入总数。
//
// 【图示推演】
// boxes = [1, 2, 2, 3, 4], warehouse = [3, 4, 1, 2]
// left  = [inf, 3, 3, 1], right = [1, 1, 2, inf]
// 有效容量 = [min(3,inf)=3, min(4,3)=3, min(1,3)=1, min(2,inf)=2] -> 排序 [1, 2, 3, 3]
// 匹配 boxes [1, 2, 2, 3, 4]: 1->1, 2->2, 2->3, 3->3 -> 共放入 4 个
//
// 【复杂度分析】
// - 时间复杂度：O(m log m + n log n)，其中 m、n 分别为箱子数与房间数，排序占主导。
// - 空间复杂度：O(n)，用于存储左右前缀最小值数组 left 与 right。
// ============================================================================
// clang-format on

class Solution {
    public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
        int n = warehouse.length;
        int[] left = new int[n];
        int[] right = new int[n];
        final int inf = 1 << 30;
        left[0] = inf;
        right[n - 1] = inf;
        for (int i = 1; i < n; ++i) {
            // 预处理从左端推入到房间 i 时左侧沿途的最小高度
            left[i] = Math.min(left[i - 1], warehouse[i - 1]);
        }
        for (int i = n - 2; i >= 0; --i) {
            right[i] = Math.min(right[i + 1], warehouse[i + 1]);
        }
        for (int i = 0; i < n; ++i) {
            // 房间 i 的有效容量取决于自身高度与左右两条入口通路中的较宽者
            warehouse[i] = Math.min(warehouse[i], Math.max(left[i], right[i]));
        }
        Arrays.sort(boxes);
        Arrays.sort(warehouse);
        int ans = 0, i = 0;
        for (int x : boxes) {
            // 排序后贪心匹配：为当前最小箱子寻找最矮的可用房间
            while (i < n && warehouse[i] < x) {
                ++i;
            }
            if (i == n) {
                break;
            }
            ++ans;
            ++i;
        }
        return ans;
    }
}