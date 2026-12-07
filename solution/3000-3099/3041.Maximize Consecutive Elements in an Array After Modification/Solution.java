// clang-format off
// ============================================================================
// 3041. 修改数组后最大化数组中的连续元素数目 - 方法一：排序 + 动态规划
//
// 【算法思路】
// 将 nums 升序排序后扫描，维护相对于上一个原始值 prev 的两个状态：
// f0 表示以 prev 结尾的最长连续序列长度，f1 表示以 prev + 1 结尾的最长连续序列长度。
// 处理当前元素 x 时，按 x - prev 的值进行状态转移：
//   x == prev    ：当前元素不能再作 prev，加 1 接到 prev 后面 -> f1 = f0 + 1；
//   x == prev + 1：原值接 prev、加 1 接 prev + 1 -> f0 += 1, f1 += 1；
//   x == prev + 2：原值只能接 prev + 1，加 1 单独成段 -> f0 = f1 + 1, f1 = 1；
//   否则         ：无法衔接，重置 f0 = f1 = 1。
// 每步更新全局最大值 ans 并令 prev = x。
//
// 【图示推演】
// 以 nums = [2, 1, 5, 1, 1] 排序后 [1, 1, 1, 2, 5] 为例：
//   x=1 (差>2): f0=1, f1=1, prev=1, ans=1
//   x=1 (==prev): f1=f0+1=2 (序列 1,2), prev=1, ans=2
//   x=1 (==prev): f1=f0+1=2, prev=1, ans=2
//   x=2 (==prev+1): f0=2 (1,2), f1=3 (1,2,3), prev=2, ans=3
//   x=5 (差>2): f0=1, f1=1, prev=5, ans=3
// 最终返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，主要耗时在排序。
// 空间复杂度：O(log n)，排序所需的栈空间，DP 状态仅占用 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int maxSelectedElements(int[] nums) {
        // 升序排序，使连续序列可按值从小到大线性转移
        Arrays.sort(nums);
        int ans = 1, prev = Integer.MIN_VALUE;
        int f0 = 1, f1 = 1;
        for (int x : nums) {
            // x == prev 时，当前元素加 1 接到以 prev 结尾的序列后
            if (x == prev) {
                f1 = f0 + 1;
            // x == prev + 1 时，原值与加 1 均可延长对应连续序列
            } else if (x == prev + 1) {
                ++f0;
                ++f1;
            // x == prev + 2 时，仅原值可接在 prev + 1 后，加 1 重新起段
            } else if (x == prev + 2) {
                f0 = f1 + 1;
                f1 = 1;
            } else {
                f0 = 1;
                f1 = 1;
            }
            ans = Math.max(ans, Math.max(f0, f1));
            prev = x;
        }
        return ans;
    }
}
