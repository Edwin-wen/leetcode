// clang-format off
// ============================================================================
// 3731. 找出缺失的元素 - 方法一：哈希表
//
// 【算法思路】
// 数组中的最小值 mn 与最大值 mx 确定了原本完整的连续整数范围 [mn, mx]。
// 先遍历 nums 求出 mn、mx 并将所有元素存入哈希集合 s，
// 再按升序枚举区间 (mn, mx) 内的每个整数，将不在集合 s 中的整数依次加入结果列表。
//
// 【图示推演】
// 以 nums = [1, 4, 2, 5] 为例：
// 1. 遍历数组得 mn = 1, mx = 5, 集合 s = {1, 2, 4, 5}。
// 2. 枚举 x in [2, 3, 4]：
//    x = 2 在 s 中；x = 3 不在 s 中 -> 加入 ans；x = 4 在 s 中。
// 3. 返回 [3]。
//
// 【复杂度分析】
// 时间复杂度：O(n + (mx - mn))，其中 n 为数组长度，值域不超过 100。
// 空间复杂度：O(n)，哈希集合存储数组元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findMissingElements(vector<int>& nums) {
        int mn = 100, mx = 0;
        unordered_set<int> s;
        // 一次遍历同时求最小值 mn、最大值 mx 并构建哈希集合
        for (int x : nums) {
            mn = min(mn, x);
            mx = max(mx, x);
            s.insert(x);
        }
        vector<int> ans;
        // 按升序扫描开区间 (mn, mx)
        for (int x = mn + 1; x < mx; ++x) {
            // 若当前整数未在集合中出现，则为缺失元素
            if (!s.count(x)) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
