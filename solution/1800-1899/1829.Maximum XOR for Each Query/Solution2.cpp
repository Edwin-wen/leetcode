// clang-format off
// ============================================================================
// 1829. 每个查询的最大异或值 - 方法二：前缀异或 + 掩码 O(1) 求解
//
// 【题目描述】
// 给你一个 有序 数组 nums ，它由 n 个非负整数组成，同时给你一个整数 maximumBit 。你需要执行以下查询 n 次：
//
// - 找到一个非负整数 k ，使得 nums[0] XOR nums[1] XOR ... XOR nums[nums.length-1] XOR k 的结果 最大化 。k 是第 i 个查询的答案。
//
// - 从当前数组 nums 删除 最后 一个元素。
//
// 请你返回一个数组 answer ，其中 answer[i]是第 i 个查询的结果。
//
// 示例 1：
//
// 输入：nums = [0,1,1,3], maximumBit = 2
// 输出：[0,3,2,3]
// 解释：查询的答案如下：
// 第一个查询：nums = [0,1,1,3]，k = 0，因为 0 XOR 1 XOR 1 XOR 3 XOR 0 = 3 。
// 第二个查询：nums = [0,1,1]，k = 3，因为 0 XOR 1 XOR 1 XOR 3 = 3 。
// 第三个查询：nums = [0,1]，k = 2，因为 0 XOR 1 XOR 2 = 3 。
// 第四个查询：nums = [0]，k = 3，因为 0 XOR 3 = 3 。
//
// 示例 2：
//
// 输入：nums = [2,3,4,7], maximumBit = 3
// 输出：[5,2,6,5]
// 解释：查询的答案如下：
// 第一个查询：nums = [2,3,4,7]，k = 5，因为 2 XOR 3 XOR 4 XOR 7 XOR 5 = 7。
// 第二个查询：nums = [2,3,4]，k = 2，因为 2 XOR 3 XOR 4 XOR 2 = 7 。
// 第三个查询：nums = [2,3]，k = 6，因为 2 XOR 3 XOR 6 = 7 。
// 第四个查询：nums = [2]，k = 5，因为 2 XOR 5 = 7 。
//
// 示例 3：
//
// 输入：nums = [0,1,2,2,5,7], maximumBit = 3
// 输出：[4,3,6,4,6,7]
//
// 提示：
//
// - nums.length == n
//
// - 1
//
// - 1
//
// - 0
//
// - nums 中的数字已经按 升序 排好序。
//
// 【算法思路】
// 先计算全数组异或和 xs，并构造低 maximumBit 位全为 1 的掩码 mask = (1 << maximumBit) - 1。
// 由于数组元素均严格小于 2^maximumBit，xs 的有效位也在低 maximumBit 位内，
// 使 xs ^ k == mask 的最优解直接为 k = xs ^ mask。每次查询后令 xs ^= nums[n - 1 - i] 弹出末尾元素。
//
// 【图示推演】
// 示例: nums = [2, 3, 4, 7], maximumBit = 3, mask = 7 (0b111)
//   初始 xs = 2^3^4^7 = 2 -> k = 2^7 = 5, 删 7 后 xs = 5
//   xs = 5 -> k = 5^7 = 2, 删 4 后 xs = 1
//   xs = 1 -> k = 1^7 = 6, 删 3 后 xs = 2 -> k = 2^7 = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次查询 O(1) 异或计算。
// 空间复杂度：O(1)，不计结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getMaximumXor(vector<int>& nums, int maximumBit) {
        int xs = 0;
        for (int& x : nums) {
            xs ^= x;
        }
        // 构造低 maximumBit 位全为 1 的掩码
        int mask = (1 << maximumBit) - 1;
        int n = nums.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int x = nums[n - i - 1];
            // 直接与掩码异或得到最优 k
            int k = xs ^ mask;
            ans[i] = k;
            // 利用异或自反性移除当前末尾元素
            xs ^= x;
        }
        return ans;
    }
};