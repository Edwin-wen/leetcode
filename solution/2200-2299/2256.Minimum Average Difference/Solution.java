// clang-format off
// ============================================================================
// 2256. 最小平均差 - 方法一：前后缀和一次遍历
// 【算法思路】
// 先计算数组总和作为初始后缀和 suf，前缀和 pre 初始为 0。
// 从左到右枚举分割下标 i：将 nums[i] 加入 pre 并从 suf 中减去，即可 O(1) 得到前 i + 1 个元素的均值 a = floor(pre / (i + 1)) 与后 n - i - 1 个元素的均值 b（当右侧为空时规定 b = 0）。
// 计算绝对差 t = |a - b|，仅当 t 严格小于当前最小平均差 mi 时更新 mi 与答案下标 ans，从而在平局时自动保留最小下标。
// 【图示推演】
// 以 nums = [2, 5, 3, 9, 5, 3] (总和 27) 为例：
//   i=0: pre=2,  suf=25 -> |2/1  - 25/5| = |2 - 5| = 3 -> ans=0, mi=3
//   i=1: pre=7,  suf=20 -> |7/2  - 20/4| = |3 - 5| = 2 -> ans=1, mi=2
//   i=2: pre=10, suf=17 -> |10/3 - 17/3| = |3 - 5| = 2 (不严格小于)
//   i=3: pre=19, suf=8  -> |19/4 - 8/2|  = |4 - 4| = 0 -> ans=3, mi=0
// 最终返回下标 3。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度，遍历数组两次（求和与扫描）。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long pre = 0, suf = 0;
        for (int x : nums) {
            suf += x;
        }
        int ans = 0;
        long mi = Long.MAX_VALUE;
        for (int i = 0; i < n; ++i) {
            // 动态维护当前前缀和 pre 与后缀和 suf
            pre += nums[i];
            suf -= nums[i];
            long a = pre / (i + 1);
            // 后段长度为 0 时按题意规定平均值为 0
            long b = n - i - 1 == 0 ? 0 : suf / (n - i - 1);
            long t = Math.abs(a - b);
            // 严格小于时更新最小平均差及对应下标
            if (t < mi) {
                ans = i;
                mi = t;
            }
        }
        return ans;
    }
}