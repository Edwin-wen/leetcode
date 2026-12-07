// clang-format off
// ============================================================================
// 4074. 和为目标值的最大乘积对 - 方法一：哈希表
// 【算法思路】
// 遍历数组时，对于当前元素 x = nums[i]，其唯一配对补数为 y = target - x。因有效对要求 nums[i] > nums[j]，故 x == y 的情况可直接跳过。
// 用哈希表 pos 记录每个值最近一次出现的下标。当 x != y、y 已出现且乘积 x * y 大于当前最大值 mx 时，更新 mx 并将较大值对应的下标放在首位。扫描结束若无合法对则返回 [-1, -1]。
// 【图示推演】
// 示例: nums = [1, 2, 3, 4], target = 5
// i=0(x=1, y=4): 4未见, pos[1]=0 | i=1(x=2, y=3): 3未见, pos[2]=1
// i=2(x=3, y=2): 2在pos[2]=1, 3*2=6 > -inf -> mx=6, ans=[2, 1], pos[3]=2
// i=3(x=4, y=1): 1在pos[1]=0, 4*1=4 <= 6 (不更新) -> 返回 [2, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> maxProductPair(vector<int>& nums, int target) {
        // 哈希表 pos 记录已遍历元素的值到下标的映射
        unordered_map<int, int> pos;
        int mx = INT_MIN;
        vector<int> ans = {-1, -1};
        for (int i = 0; i < nums.size(); ++i) {
            int x = nums[i], y = target - x;
            // 若补数 y != x 已出现且乘积更大，则更新最优下标对
            if (x != y && x * y > mx && pos.contains(y)) {
                int j = pos[y];
                mx = x * y;
                // 按题意保证返回二元组满足 nums[ans[0]] > nums[ans[1]]
                ans = x > y ? vector<int>{i, j} : vector<int>{j, i};
            }
            pos[x] = i;
        }
        return ans;
    }
};