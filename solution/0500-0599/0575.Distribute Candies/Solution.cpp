// clang-format off
// ============================================================================
// 575. 分糖果 - 方法一：哈希表（集合去重）
//
// 【算法思路】
// 总共有 n 枚糖果且医生只允许吃 n / 2 枚。为了吃到尽可能多的种类，每种糖果至多取 1 枚。
// 用哈希集合统计所有糖果的不同种类数 k，则最终能吃到的最多不同种类数为 min(k, n / 2)。
//
// 【图示推演】
//   candyType = [1, 1, 2, 2, 3, 3], n = 6, 上限 n/2 = 3
//   集合去重得种类 {1, 2, 3}, 种类数 k = 3
//   答案 = min(3, 3) = 3;  若 candyType = [6,6,6,6] -> min(1, 2) = 1
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为糖果总数。
// ============================================================================
// clang-format on

class Solution {
public:
    int distributeCandies(vector<int>& candyType) {
        // 使用 unordered_set 对糖果类型去重统计种类数
        unordered_set<int> s(candyType.begin(), candyType.end());
        // 可吃数量上限 n/2 与实际种类数取较小值
        return min(candyType.size() >> 1, s.size());
    }
};