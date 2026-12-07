// clang-format off
// ============================================================================
// 3355. 零数组变换 I - 方法一：差分数组
// 【算法思路】
// 每个查询 [l, r] 可使区间内任意子集元素减 1，等价于为区间 [l, r] 中每个位置提供 1 次可选的减 1 机会。
// 使用长度为 n + 1 的差分数组 d 统计每个位置被查询覆盖的总次数：对每个查询 [l, r] 执行 d[l] += 1、d[r + 1] -= 1。
// 最后从左到右累加差分前缀和 s 得到每个位置的最大可减少次数，若存在 nums[i] > s 则无法归零返回 false，否则返回 true。
// 【图示推演】
// 示例：nums = [1, 0, 1], queries = [[0, 2]]
// 差分数组 d = [1, 0, 0, -1]
// 前缀和 s = [1, 1, 1]，逐位比较 nums[i] <= s[i]（1<=1, 0<=1, 1<=1）
// 全部满足，返回 true
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n = len(nums)，m = len(queries)。
// 空间复杂度：O(n)，差分数组 d 的空间开销。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isZeroArray(vector<int>& nums, vector<vector<int>>& queries) {
        int n = nums.size();
        int d[n + 1];
        memset(d, 0, sizeof(d));
        for (const auto& q : queries) {
            int l = q[0], r = q[1];
            // 差分数组记录查询区间 [l, r] 的覆盖次数
            ++d[l];
            --d[r + 1];
        }
        for (int i = 0, s = 0; i < n; ++i) {
            // 累加差分前缀和得到下标 i 最多可减少的次数
            s += d[i];
            // 若当前值大于最大可减少次数，则无法变为零数组
            if (nums[i] > s) {
                return false;
            }
        }
        return true;
    }
};
