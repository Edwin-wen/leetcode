// clang-format off
// ============================================================================
// 3026. 最大好子数组和 - 方法一：前缀和 + 哈希表
//
// 【算法思路】
// 子数组 nums[l..r] 的和等于前缀和 s[r+1] - s[l]。要使以 nums[i] 结尾的好子数组和最大，
// 左端点的值必须是 nums[i] - k 或 nums[i] + k，且其对应的前缀和（不含左端点自身）应尽可能小。
// 用哈希表 p 记录每个元素值作为左端点时的最小前缀和，从左到右扫描并维护当前前缀和 s，
// 先查询 nums[i] - k 与 nums[i] + k 更新最大答案，再尝试用当前 s 更新下一个元素 nums[i+1] 的最小前缀和。
//
// 【图示推演】
// 以 nums = [-1, 3, 2, 4, 5], k = 3 为例（初始 p[-1] = 0, s = 0）：
// i=0, x=-1: s=-1, 查 -4/2 无 -> 更新 p[3] = -1
// i=1, x=3 : s=2 , 查 0/6 无  -> 更新 p[2] = 2
// i=2, x=2 : s=4 , 查 -1 命中 -> ans = max(-inf, 4 - p[-1]) = 4; 更新 p[4] = 4
// i=3, x=4 : s=8 , 查 1/7 无  -> 更新 p[5] = 8
// i=4, x=5 : s=13, 查 2 命中  -> ans = max(4, 13 - p[2]) = 11
// 最终返回 11（对应子数组 [2, 4, 5]）。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，每个元素仅遍历一次且哈希表操作为均摊 O(1)。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同元素的最小前缀和。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {
        // 哈希表 p[v] 记录元素 v 之前（不含 v）的最小前缀和
        unordered_map<int, long long> p;
        p[nums[0]] = 0;
        long long s = 0;
        const int n = nums.size();
        long long ans = LONG_LONG_MIN;
        for (int i = 0;; ++i) {
            // 累加当前元素，得到前缀和 nums[0..i]
            s += nums[i];
            // 检查左端点为 nums[i] - k 的好子数组并更新最大和
            auto it = p.find(nums[i] - k);
            if (it != p.end()) {
                ans = max(ans, s - it->second);
            }
            // 检查左端点为 nums[i] + k 的好子数组并更新最大和
            it = p.find(nums[i] + k);
            if (it != p.end()) {
                ans = max(ans, s - it->second);
            }
            if (i + 1 == n) {
                break;
            }
            it = p.find(nums[i + 1]);
            // 维护下一个元素 nums[i+1] 对应的最小前缀和
            if (it == p.end() || it->second > s) {
                p[nums[i + 1]] = s;
            }
        }
        return ans == LONG_LONG_MIN ? 0 : ans;
    }
};