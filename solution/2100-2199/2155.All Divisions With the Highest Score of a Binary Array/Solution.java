// clang-format off
// ============================================================================
// 2155. 分组得分最高的所有下标 - 方法一：前缀和
//
// 【算法思路】
// 下标 i 的分组得分为左侧 0 的个数 l0 与右侧 1 的个数 r1 之和。初始分割点 i = 0 时，l0 = 0，r1 为数组所有元素之和。
// 从左到右枚举分割点 i = 1..n，每越过元素 x = nums[i-1]，令 l0 += x ^ 1、r1 -= x，计算当前得分 t = l0 + r1，动态维护最高分 mx 及对应的下标列表 ans。
//
// 【图示推演】
// 以 nums = [0, 0, 1, 0] 为例，初始 l0=0, r1=1, mx=1, ans=[0]：
//   i=1 (x=0): l0=1, r1=1, t=2 > mx -> mx=2, ans=[1]
//   i=2 (x=0): l0=2, r1=1, t=3 > mx -> mx=3, ans=[2]
//   i=3 (x=1): l0=2, r1=0, t=2 < mx -> 不变
//   i=4 (x=0): l0=3, r1=0, t=3 = mx -> ans=[2, 4]
//   最终返回 [2, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 nums 的长度，求和与扫描各遍历一次。
// - 空间复杂度：O(1)，不计返回数组 ans 时仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> maxScoreIndices(int[] nums) {
        // 初始化分割点 i=0 时的左侧 0 个数与右侧 1 个数
        int l0 = 0, r1 = Arrays.stream(nums).sum();
        int mx = r1;
        List<Integer> ans = new ArrayList<>();
        ans.add(0);
        for (int i = 1; i <= nums.length; ++i) {
            int x = nums[i - 1];
            // 利用 x^1 累加左侧 0 的个数，并同步扣除右侧 1 的个数
            l0 += x ^ 1;
            r1 -= x;
            int t = l0 + r1;
            if (mx == t) {
                ans.add(i);
            } else if (mx < t) {
                // 当前得分超过历史最高分，清空并记录新下标
                mx = t;
                ans.clear();
                ans.add(i);
            }
        }
        return ans;
    }
}