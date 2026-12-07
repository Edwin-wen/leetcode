// clang-format off
// ============================================================================
// 3811. 交替按位异或分割的数目 - 方法一：递推
// 【题目描述】
// 给你一个整数数组 nums 以及两个 互不相同 的整数 target1 和 target2。
//
// nums 的一个 分割 是指将其划分为一个或多个 连续且非空 的块，这些块在不重叠的情况下覆盖整个数组。
//
// 如果一个分割中各块元素的 按位异或 结果在 target1 和 target2 之间 交替 出现，且以 target1 开始，则称该分割是 有效的。
//
// 形式上，对于块 b1, b2, ... ：
//
// - XOR(b1) = target1
//
// - XOR(b2) = target2（如果存在）
//
// - XOR(b3) = target1，以此类推。
//
// 返回 nums 的有效分割方案数，结果对 10^9 + 7 取余。
//
// 注意： 如果单个块的 按位异或 结果等于 target1，则该分割也是有效的。
//
// 示例 1：
//
// 输入： nums = [2,3,1,4], target1 = 1, target2 = 5
//
// 输出： 1
//
// 解释：
//
// - [2, 3] 的异或结果是 1，匹配 target1。
//
// - 剩余块 [1, 4] 的异或结果是 5，匹配 target2。
//
// - 这是唯一有效的交替分割方案，因此答案为 1。
//
// 示例 2：
//
// 输入： nums = [1,0,0], target1 = 1, target2 = 0
//
// 输出： 3
//
// 解释：
//
// - [1, 0, 0] 的异或结果是 1，匹配 target1。
//
// - [1] 和 [0, 0] 的异或结果分别是 1 和 0，匹配 target1 和 target2。
//
// - [1, 0] 和 [0] 的异或结果分别是 1 和 0，匹配 target1 和 target2。
//
// - 因此，答案为 3。
//
// 示例 3：
//
// 输入： nums = [7], target1 = 1, target2 = 7
//
// 输出： 0
//
// 解释：
//
// - [7] 的异或结果是 7，与 target1 不匹配，因此不存在有效的分割方案。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i], target1, target2 <= 10^5
//
// - target1 != target2
//
// 【算法思路】
// 利用前缀异或 pre，任意子数组 [l, r] 的异或等于 pre[r] ^ pre[l - 1]，因此要求当前块异或为 target 等价于查找历史前缀异或为 pre ^ target 的合法分割数。
// 维护两个哈希表 cnt1[x] 与 cnt2[x]，分别表示前缀异或为 x 且最后一块异或为 target1 或 target2 的方案数；初始设 cnt2[0] = 1 表示空前缀之后第一块必须为 target1。
// 遍历每个元素更新 pre 后，由 cnt2[pre ^ target1] 得到本块为 target1 的方案数 a，由 cnt1[pre ^ target2] 得到本块为 target2 的方案数 b，并同步更新 ans 与两个哈希表。
// 【图示推演】
// 示例：nums = [2, 3, 1, 4], target1 = 1, target2 = 5，初始 cnt2[0] = 1
//   x=2: pre=2 -> a=cnt2[2^1=3]=0, b=cnt1[2^5=7]=0 -> ans=0
//   x=3: pre=1 -> a=cnt2[1^1=0]=1, b=cnt1[1^5=4]=0 -> ans=1, cnt1[1]+=1
//   x=1: pre=0 -> a=cnt2[0^1=1]=0, b=cnt1[0^5=5]=0 -> ans=0
//   x=4: pre=4 -> a=cnt2[4^1=5]=0, b=cnt1[4^5=1]=1 -> ans=1, cnt2[4]+=1
// 遍历结束，以末尾元素收尾的有效交替分割方案数 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int alternatingXOR(int[] nums, int target1, int target2) {
        final int mod = (int) 1e9 + 7;

        Map<Integer, Integer> cnt1 = new HashMap<>();
        Map<Integer, Integer> cnt2 = new HashMap<>();
        // 初始化空前缀为 cnt2[0] = 1，确保首个块匹配 target1
        cnt2.put(0, 1);

        int ans = 0;
        int pre = 0;
        for (int x : nums) {
            // 更新前缀按位异或 pre
            pre ^= x;
            // 统计本块异或等于 target1 的有效接法数 a
            int a = cnt2.getOrDefault(pre ^ target1, 0);
            // 统计本块异或等于 target2 的有效接法数 b
            int b = cnt1.getOrDefault(pre ^ target2, 0);
            // 更新以当前位置结束的总方案数 ans
            ans = (a + b) % mod;
            cnt1.put(pre, (cnt1.getOrDefault(pre, 0) + a) % mod);
            cnt2.put(pre, (cnt2.getOrDefault(pre, 0) + b) % mod);
        }

        return ans;
    }
}
