// clang-format off
// ============================================================================
// 673. 最长递增子序列的个数 - 方法一：动态规划
//
// 【算法思路】
// 不仅需要知道最长递增子序列（LIS）的长度，还要统计达到该长度的子序列方案数。设 f[i] 表示以 nums[i] 结尾的 LIS 长度，cnt[i] 表示以 nums[i] 结尾、长度为 f[i] 的递增子序列个数，初值均为 1。
// 枚举下标 i ∈ [0, n - 1] 及前驱 j ∈ [0, i - 1]：当 nums[j] < nums[i] 时，nums[i] 可接在 nums[j] 之后形成长度 f[j] + 1 的递增子序列：
// - 若 f[j] + 1 > f[i]，说明发现了更长的序列，更新 f[i] = f[j] + 1 并重置计数 cnt[i] = cnt[j]；
// - 若 f[j] + 1 == f[i]，说明又多出 cnt[j] 条同长度路径，累加 cnt[i] += cnt[j]。
// 同时动态维护全局最大长度 mx 与总方案数 ans：若 f[i] > mx 则重置 mx = f[i], ans = cnt[i]；若 f[i] == mx 则累加 ans += cnt[i]。
//
// 【图示推演】
// 示例：nums = [1, 3, 5, 4, 7]
// i=0 (1): f[0]=1, cnt[0]=1
// i=1 (3): 接 1 -> f[1]=2, cnt[1]=1
// i=2 (5): 接 3 -> f[2]=3, cnt[2]=1
// i=3 (4): 接 3 -> f[3]=3, cnt[3]=1
// i=4 (7): 接 5 得长4(cnt=1)；接 4 也得长4(cnt+=1) -> f[4]=4, cnt[4]=2 -> ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，其中 n 为数组长度，双重循环枚举子序列前后继关系。
// - 空间复杂度：O(n)，需要两个长度为 n 的一维数组 f 和 cnt。
// ============================================================================
// clang-format on

class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] f = new int[n];
        int[] cnt = new int[n];
        int mx = 0, ans = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            cnt[i] = 1;
            for (int j = 0; j < i; ++j) {
                if (nums[j] < nums[i]) {
                    // 若接在 j 后更长，重置 f[i] 并令 cnt[i] = cnt[j]
                    if (f[i] < f[j] + 1) {
                        f[i] = f[j] + 1;
                        cnt[i] = cnt[j];
                    // 若接在 j 后恰好同长，累加方案数 cnt[j]
                    } else if (f[i] == f[j] + 1) {
                        cnt[i] += cnt[j];
                    }
                }
            }
            // 更新全局最长长度 mx 与总个数 ans
            if (mx < f[i]) {
                mx = f[i];
                ans = cnt[i];
            } else if (mx == f[i]) {
                ans += cnt[i];
            }
        }
        return ans;
    }
}