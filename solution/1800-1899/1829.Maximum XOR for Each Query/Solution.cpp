// clang-format off
// ============================================================================
// 1829. 每个查询的最大异或值 - 方法一：前缀异或 + 按位贪心构造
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
// 先计算整个数组的异或和 xs。每次查询需要选出 k < 2^maximumBit 使 xs ^ k 最大，随后删除末尾元素。
// 要使 xs ^ k 最大，应使低 maximumBit 位尽可能全为 1：从高位到低位检查 xs 的每一位，若该位为 0 则将 k 对应位置 1。
// 记录答案 k 后，利用异或自反性令 xs ^= nums[n - 1 - i] 回退末尾元素，进入下一次查询。
//
// 【图示推演】
// 示例: nums = [0, 1, 1, 3], maximumBit = 2
//   总异或 xs = 0^1^1^3 = 3 (0b11)
//   查询 0: xs=0b11 -> k=0b00=0, 删 3 后 xs=0b00
//   查询 1: xs=0b00 -> k=0b11=3, 删 1 后 xs=0b01
//   查询 2: xs=0b01 -> k=0b10=2, 删 1 后 xs=0b00; 查询 3: k=3。
//
// 【复杂度分析】
// 时间复杂度：O(n * maximumBit)，每次查询按位构造 k。
// 空间复杂度：O(1)，不计结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getMaximumXor(vector<int>& nums, int maximumBit) {
        int xs = 0;
        for (int& x : nums) {
            // 预处理整个数组的异或和 xs
            xs ^= x;
        }
        int n = nums.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int x = nums[n - i - 1];
            int k = 0;
            for (int j = maximumBit - 1; ~j; --j) {
                // 若 xs 第 j 位为 0，则将 k 第 j 位置 1 以最大化异或结果
                if ((xs >> j & 1) == 0) {
                    k |= 1 << j;
                }
            }
            ans[i] = k;
            // 利用异或自反性移除当前末尾元素
            xs ^= x;
        }
        return ans;
    }
};