// clang-format off
// ============================================================================
// 16. 最接近的三数之和 - 方法一：排序 + 双指针
//
// 【算法思路】
// 将数组升序排序后，枚举三元组的第一个元素 nums[i]，在右侧区间 [i + 1, n - 1] 内用双指针 j、k 夹逼寻找使三数之和 t 最接近 target 的组合。
// 每轮计算 t = nums[i] + nums[j] + nums[k]：若 t == target，偏差为 0 已达最优，直接返回；否则比较 |t - target| 与当前最优偏差 |ans - target|，更小则更新 ans。
// 若 t > target 说明当前和偏大，左移右指针 k 以减小总和；若 t < target 说明偏小，右移左指针 j 以增大总和。
//
// 【图示推演】
// 示例：nums = [-1, 2, 1, -4], target = 1 -> 排序后 [-4, -1, 1, 2]
// i=0(-4): j=1(-1), k=3(2) -> t=-3 < 1, ans=-3; j=2(1), k=3(2) -> t=-1 < 1, ans=-1
// i=1(-1): j=2(1),  k=3(2) -> t=2 > 1, |2-1|=1 < |-1-1|=2 -> ans=2
// 最终返回最接近之和 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，排序耗时 O(n log n)，外层枚举与双指针夹逼总计 O(n^2)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的额外栈空间。
// ============================================================================
// clang-format on

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        // 升序排序便于使用双指针逼近目标值
        Arrays.sort(nums);
        int ans = 1 << 30;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            int j = i + 1, k = n - 1;
            while (j < k) {
                int t = nums[i] + nums[j] + nums[k];
                // 若三数之和正好等于 target，直接返回
                if (t == target) {
                    return t;
                }
                // 比较绝对差值更新最接近的和
                if (Math.abs(t - target) < Math.abs(ans - target)) {
                    ans = t;
                }
                // 和偏大左移 k，和偏小右移 j
                if (t > target) {
                    --k;
                } else {
                    ++j;
                }
            }
        }
        return ans;
    }
}