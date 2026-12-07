// clang-format off
// ============================================================================
// 3171. 找到按位或最接近 K 的子数组 - 方法二：哈希表 + 枚举
//
// 【算法思路】
// 固定右端点时，向左扩展子数组的按位或值单调不减，每次严格增大至少将一个二进制 0 位变为 1，因此不同或值至多只有 O(log M) 种。
// 使用哈希集合 pre 保存以上一位置结尾的所有不同子数组按位或值。
// 遍历到新元素 x 时，新集合 cur 由 {x} 以及 pre 中每个值与 x 按位或的结果组成，遍历 cur 更新最小绝对差 |y - k|。
//
// 【图示推演】
// 以 nums = [1, 2, 4, 5], k = 3 为例：
//   x=1: cur = {1}        -> min|y-3| = 2
//   x=2: cur = {2, 3}     -> min|y-3| = 0
//   x=4: cur = {4, 6, 7}  -> min|y-3| = 1
//   x=5: cur = {5, 7}     -> min|y-3| = 2
//   全局最小绝对差 ans = 0
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，空间复杂度：O(log M)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumDifference(vector<int>& nums, int k) {
        int ans = INT_MAX;
        // pre 维护以上一元素结尾的所有不同子数组按位或值
        unordered_set<int> pre;
        for (int x : nums) {
            unordered_set<int> cur;
            cur.insert(x);
            for (int y : pre) {
                // 将前一位置的所有或值与当前元素 x 按位或，得到新集合
                cur.insert(x | y);
            }
            for (int y : cur) {
                // 枚举以当前元素结尾的所有或值，更新最小绝对差
                ans = min(ans, abs(y - k));
            }
            // 滚动更新集合供下一轮使用
            pre = move(cur);
        }
        return ans;
    }
};