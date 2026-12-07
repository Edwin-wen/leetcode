// clang-format off
// ============================================================================
// 2155. 分组得分最高的所有下标 - 方法一：前缀和
//
// 【题目描述】
// 给你一个下标从 0 开始的二进制数组 nums ，数组长度为 n 。nums 可以按下标 i（ 0 <= i <= n ）拆分成两个数组（可能为空）：nums_left 和 nums_right 。
//
// - nums_left 包含 nums 中从下标 0 到 i - 1 的所有元素（包括 0 和 i - 1 ），而 nums_right 包含 nums 中从下标 i 到 n - 1 的所有元素（包括 i 和 n - 1 ）。
//
// - 如果 i == 0 ，nums_left 为 空 ，而 nums_right 将包含 nums 中的所有元素。
//
// - 如果 i == n ，nums_left 将包含 nums 中的所有元素，而 nums_right 为 空 。
//
// 下标 i 的 分组得分 为 nums_left 中 0 的个数和 nums_right 中 1 的个数之 和 。
//
// 返回 分组得分 最高 的 所有不同下标 。你可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：nums = [0,0,1,0]
// 输出：[2,4]
// 解释：按下标分组
// - 0 ：nums_left 为 [] 。nums_right 为 [0,0,1,0] 。得分为 0 + 1 = 1 。
// - 1 ：nums_left 为 [0] 。nums_right 为 [0,1,0] 。得分为 1 + 1 = 2 。
// - 2 ：nums_left 为 [0,0] 。nums_right 为 [1,0] 。得分为 2 + 1 = 3 。
// - 3 ：nums_left 为 [0,0,1] 。nums_right 为 [0] 。得分为 2 + 0 = 2 。
// - 4 ：nums_left 为 [0,0,1,0] 。nums_right 为 [] 。得分为 3 + 0 = 3 。
// 下标 2 和 4 都可以得到最高的分组得分 3 。
// 注意，答案 [4,2] 也被视为正确答案。
//
// 示例 2：
//
// 输入：nums = [0,0,0]
// 输出：[3]
// 解释：按下标分组
// - 0 ：nums_left 为 [] 。nums_right 为 [0,0,0] 。得分为 0 + 0 = 0 。
// - 1 ：nums_left 为 [0] 。nums_right 为 [0,0] 。得分为 1 + 0 = 1 。
// - 2 ：nums_left 为 [0,0] 。nums_right 为 [0] 。得分为 2 + 0 = 2 。
// - 3 ：nums_left 为 [0,0,0] 。nums_right 为 [] 。得分为 3 + 0 = 3 。
// 只有下标 3 可以得到最高的分组得分 3 。
//
// 示例 3：
//
// 输入：nums = [1,1]
// 输出：[0]
// 解释：按下标分组
// - 0 ：nums_left 为 [] 。nums_right 为 [1,1] 。得分为 0 + 2 = 2 。
// - 1 ：nums_left 为 [1] 。nums_right 为 [1] 。得分为 0 + 1 = 1 。
// - 2 ：nums_left 为 [1,1] 。nums_right 为 [] 。得分为 0 + 0 = 0 。
// 只有下标 0 可以得到最高的分组得分 2 。
//
// 提示：
//
// - n == nums.length
//
// - 1 <= n <= 10^5
//
// - nums[i] 为 0 或 1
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