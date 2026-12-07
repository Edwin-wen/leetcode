// clang-format off
// ============================================================================
// 3349. 检测相邻递增子数组 I - 方法一：一次遍历统计递增段
// 【算法思路】
// 将数组按极长严格递增子数组分段，维护当前递增段长度 cur 与上一段递增段长度 pre。
// 任意两个相邻严格递增子数组要么来自同一递增段对半切分（最大长度 floor(cur / 2)），要么分别取自相邻两段递增段（最大长度 min(pre, cur)）。
// 每次在递增断裂处（或数组末尾）更新最大可行长度 mx，最终判断 mx >= k 即可。
// 【图示推演】
// 示例：nums = [2,5,7,8,9, 2,3,4, 3, 1], k = 3
// 第 1 段 [2,5,7,8,9]：cur=5, pre=0 -> mx = max(0, 5/2=2, min(0,5)=0) = 2；pre=5
// 第 2 段 [2,3,4]：cur=3, pre=5 -> mx = max(2, 3/2=1, min(5,3)=3) = 3；pre=3
// 最终 mx = 3 >= k(3)，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(1)，仅使用常量个计数变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int mx = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                // 在递增断裂处用同段对半切 cur/2 与两段取短 min(pre, cur) 更新 mx
                mx = Math.max(mx, Math.max(cur / 2, Math.min(pre, cur)));
                pre = cur;
                cur = 0;
            }
        }
        // 判断最大可行长度是否不小于 k
        return mx >= k;
    }
}
