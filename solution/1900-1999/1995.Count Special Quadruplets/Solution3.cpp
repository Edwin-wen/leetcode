// clang-format off
// ============================================================================
// 1995. 统计特殊四元组 - 方法三：哈希表优化（移项统计 nums[d] - nums[c]）
//
// 【题目描述】
// 给你一个 下标从 0 开始 的整数数组 nums ，返回满足下述条件的 不同 四元组 (a, b, c, d) 的 数目 ：
//
// - nums[a] + nums[b] + nums[c] == nums[d] ，且
//
// - a < b < c < d
//
// 示例 1：
//
// 输入：nums = [1,2,3,6]
// 输出：1
// 解释：满足要求的唯一一个四元组是 (0, 1, 2, 3) 因为 1 + 2 + 3 == 6 。
//
// 示例 2：
//
// 输入：nums = [3,3,6,4,5]
// 输出：0
// 解释：[3,3,6,4,5] 中不存在满足要求的四元组。
//
// 示例 3：
//
// 输入：nums = [1,1,1,3,5]
// 输出：4
// 解释：满足要求的 4 个四元组如下：
// - (0, 1, 2, 3): 1 + 1 + 1 == 3
// - (0, 1, 3, 4): 1 + 1 + 3 == 5
// - (0, 2, 3, 4): 1 + 1 + 3 == 5
// - (1, 2, 3, 4): 1 + 1 + 3 == 5
//
// 提示：
//
// - 4 <= nums.length <= 50
//
// - 1 <= nums[i] <= 100
//
// 【算法思路】
// 1. 将等式移项为 nums[a] + nums[b] == nums[d] - nums[c]，其中 a < b < c < d。
// 2. 倒序枚举第二个下标 b（从 n - 3 到 1），令 c = b + 1，枚举所有 d > c 将非负差值 nums[d] - nums[c] 计入 counter。
// 3. 再枚举所有 a < b，直接累加 counter[nums[a] + nums[b]]，时间复杂度进一步降至 O(n²)。
//
// 【图示推演】
// 移项等价：nums[a] + nums[b] == nums[d] - nums[c]
//   固定 b -> c = b + 1 -> 把所有 d > c 的 (nums[d] - nums[c]) 加入 counter
//   枚举 a < b -> 累加 counter[nums[a] + nums[b]]
//
// 【复杂度分析】
// 时间复杂度：O(n²)，其中 n 为数组长度。
// 空间复杂度：O(min(n², C))，用于存储差值频次表。
// ============================================================================
// clang-format on

class Solution {
public:
    int countQuadruplets(vector<int>& nums) {
        int ans = 0, n = nums.size();
        vector<int> counter(310);
        // 倒序枚举 b，令 c = b + 1
        for (int b = n - 3; b > 0; --b) {
            int c = b + 1;
            for (int d = c + 1; d < n; ++d) {
                if (nums[d] - nums[c] >= 0) {
                    // 统计所有 d > c 的差值 nums[d] - nums[c] 出现次数
                    ++counter[nums[d] - nums[c]];
                }
            }
            for (int a = 0; a < b; ++a) {
                // 枚举 a < b，查询满足 nums[a] + nums[b] == nums[d] - nums[c] 的个数
                ans += counter[nums[a] + nums[b]];
            }
        }
        return ans;
    }
};