// clang-format off
// ============================================================================
// 740. 删除并获得点数 - 方法一：值域转换 + 打家劫舍 DP
//
// 【算法思路】
// 一旦选择删除某个数值 x，所有同为 x 的元素都可以一并安全拿下（互不冲突），但所有 x - 1 和 x + 1 都会被销毁。
// 因此先按数值聚合总得分：vals[x] = x * count(x)，把问题等价转化为在值域数组 vals 上相邻元素不能同时选取的「打家劫舍」。
// 令 dp[i] 表示考虑数值 0..i 能获得的最大点数，转移方程为 dp[i] = max(dp[i - 2] + vals[i], dp[i - 1])，可用滚动变量把 DP 空间压至 O(1)。
//
// 【图示推演】
// nums = [2, 2, 3, 3, 3, 4], 最大值 mx = 4
// 聚合得分 total = [0, 0, 4, 9, 4] (对应数值 0, 1, 2, 3, 4)
// i=2: max(first+4, second) = max(0+4, 0) = 4  (first=0, second=4)
// i=3: max(first+9, second) = max(0+9, 4) = 9  (first=4, second=9)
// i=4: max(first+4, second) = max(4+4, 9) = 9  (first=9, second=9) -> 返回 9
//
// 【复杂度分析】
// 时间复杂度 O(n + M)，空间复杂度 O(M)，其中 n 为数组长度，M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
public:
    int deleteAndEarn(vector<int>& nums) {
        vector<int> vals(10010);
        // 按数值累加相同元素总点数，转化为相邻互斥的打家劫舍序列
        for (int& num : nums) {
            vals[num] += num;
        }
        return rob(vals);
    }

    int rob(vector<int>& nums) {
        // 滚动变量 a, b 分别代表前两格与前一格的最大得分
        int a = 0, b = nums[0];
        for (int i = 1; i < nums.size(); ++i) {
            // 状态转移：选当前数值 vals[i] + a，或不选维持 b
            int c = max(nums[i] + a, b);
            a = b;
            b = c;
        }
        return b;
    }
};