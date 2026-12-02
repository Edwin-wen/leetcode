// clang-format off
// ============================================================================
// 152. 乘积最大子数组 - 方法一：动态规划
//
// 【算法思路】
// 由于数组中存在负数（负负得正会使最小值跃变为最大值），仅维护局部最大乘积无法满足最优子结构。
// 因此同时维护以当前位置 i 结尾的最大乘积 f 和最小乘积 g（滚动变量压缩至 O(1) 空间）：
// 转移时先暂存上一状态的 ff = f、gg = g，当前元素 x = nums[i] 有三种选择：单独成段、接在最大段后、接在最小段后，
// 即 f = max(x, ff * x, gg * x)，g = min(x, ff * x, gg * x)，同步更新全局答案 ans = max(ans, f)。
//
// 【图示推演】
// 以 nums = [2, 3, -2, 4] 为例：
// i=0 (2):  f=2,   g=2,   ans=2
// i=1 (3):  f=max(3, 6, 6)=6,     g=min(3, 6, 6)=3,     ans=6
// i=2 (-2): f=max(-2, -12, -6)=-2, g=min(-2, -12, -6)=-12, ans=6
// i=3 (4):  f=max(4, -8, -48)=4,  g=min(4, -8, -48)=-48,  ans=6 => 返回 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，只需单次线性遍历数组。
// 空间复杂度：O(1)，使用滚动变量 f、g、ans 代替 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    public int maxProduct(int[] nums) {
        int f = nums[0], g = nums[0], ans = nums[0];
        for (int i = 1; i < nums.length; ++i) {
            // 记录旧的 f 和 g，确保状态转移互不干扰
            int ff = f, gg = g;
            // 三种候选（当前值、乘前最大、乘前最小）中分别取 max 与 min
            f = Math.max(nums[i], Math.max(ff * nums[i], gg * nums[i]));
            g = Math.min(nums[i], Math.min(ff * nums[i], gg * nums[i]));
            ans = Math.max(ans, f);
        }
        return ans;
    }
}