// clang-format off
// ============================================================================
// 1995. 统计特殊四元组 - 方法二：哈希表（固定 c 统计 d）
//
// 【算法思路】
// 1. 倒序枚举第三个下标 c（从 n - 2 到 2），每次将新进入右侧的 nums[c + 1] 计入频次表 counter（代表所有合法的 d > c）。
// 2. 内层两重循环枚举 a < b < c，直接累加 counter[nums[a] + nums[b] + nums[c]]，将时间复杂度降至 O(n³)。
//
// 【图示推演】
// 倒序枚举 c：
//   c = n-2 时，counter 含 {nums[n-1]}
//   c = n-3 时，counter 含 {nums[n-2], nums[n-1]}
//   对每对 (a, b) 直接 O(1) 查询和在 counter 中的出现次数
//
// 【复杂度分析】
// 时间复杂度：O(n³)，其中 n 为数组长度。
// 空间复杂度：O(min(n, C))，用于存储频次数组/哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    int countQuadruplets(vector<int>& nums) {
        int ans = 0, n = nums.size();
        vector<int> counter(310);
        // 倒序枚举 c，维护其右侧所有 d 的值频次
        for (int c = n - 2; c > 1; --c) {
            // 将新进入右侧范围的 nums[c+1] 加入计数表
            ++counter[nums[c + 1]];
            for (int a = 0; a < c - 1; ++a) {
                for (int b = a + 1; b < c; ++b) {
                    // O(1) 累加右侧满足 nums[d] == nums[a]+nums[b]+nums[c] 的个数
                    ans += counter[nums[a] + nums[b] + nums[c]];
                }
            }
        }
        return ans;
    }
};