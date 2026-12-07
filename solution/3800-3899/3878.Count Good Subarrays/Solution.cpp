// clang-format off
// ============================================================================
// 3878. 统计好子数组 - 方法一：单调栈 + 贡献法
//
// 【算法思路】
// 一个子数组的按位或等于其中某个元素 nums[i]，当且仅当该子数组包含 i，且子数组中所有其他元素都是 nums[i] 的二进制位子集（即 (nums[k] | nums[i]) == nums[i]）。
// 为避免同一个好子数组中出现多个相等的「最大值」导致重复计数，我们规定：若子数组中存在多个等于按位或结果的相同元素，仅由最左侧的那个下标 i 负责统计。
// 使用两次单调栈分别求左边界 l[i] 和右边界 r[i]：
// 1. 向左找第一个不满足「nums[k] < nums[i] 且 (nums[k] | nums[i]) == nums[i]」的位置 l[i]（严格小于去重，遇到相等元素即停）；
// 2. 向右找第一个不满足「(nums[k] | nums[i]) == nums[i]」的位置 r[i]（允许右侧出现相等元素）。
// 则每个 i 贡献的好子数组数量为 (i - l[i]) * (r[i] - i)，累加即得答案。
//
// 【图示推演】
// 示例: nums = [4, 2, 3] (二进制: 100, 010, 011)
//   i=0 (4=100): l[0]=-1, r[0]=1 -> 贡献 (0-(-1))*(1-0) = 1 ([4])
//   i=1 (2=010): l[1]=0,  r[1]=2 -> 贡献 (1-0)*(2-1) = 1 ([2])
//   i=2 (3=011): 2|3==3 且 2<3 -> l[2]=0, r[2]=3 -> 贡献 (2-0)*(3-2) = 2 ([3], [2,3])
// 总好子数组数 = 1 + 1 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各两次。
// 空间复杂度：O(n)，用于存储 l、r 数组和单调栈。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countGoodSubarrays(vector<int>& nums) {
        int n = nums.size();

        vector<int> l(n, -1);
        vector<int> stk;

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 向左弹出严格小于 x 且是 x 位子集的元素，遇到相等元素停止以去重
            while (!stk.empty() && nums[stk.back()] < x && (nums[stk.back()] | x) == x) {
                stk.pop_back();
            }
            l[i] = stk.empty() ? -1 : stk.back();
            stk.push_back(i);
        }

        vector<int> r(n, n);
        stk.clear();

        for (int i = n - 1; i >= 0; i--) {
            // 向右弹出所有是 nums[i] 位子集的元素（允许相等）
            while (!stk.empty() && (nums[stk.back()] | nums[i]) == nums[i]) {
                stk.pop_back();
            }
            r[i] = stk.empty() ? n : stk.back();
            stk.push_back(i);
        }

        long long ans = 0;
        for (int i = 0; i < n; i++) {
            // 累加每个元素作为好子数组按位或结果的贡献
            ans += 1LL * (i - l[i]) * (r[i] - i);
        }
        return ans;
    }
};
