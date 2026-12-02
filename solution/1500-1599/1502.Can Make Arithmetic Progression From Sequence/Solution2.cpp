// clang-format off
// ============================================================================
// 1502. 判断能否形成等差数列 - 方法二：哈希表 + 数学
// 【算法思路】
// 若能重排为等差数列，首项必为最小值 a、末项必为最大值 b，公差 d = (b - a) / (n - 1) 必须为整数。
// 将所有元素存入哈希集合后，依次检验 a + d * i (0 <= i < n) 是否全部存在于集合中，从而无需排序在线性时间内完成判定。
// 【图示推演】
// arr = [3, 5, 1], n = 3 -> min a = 1, max b = 5
// (5 - 1) % (3 - 1) == 0 -> 公差 d = 2
// 依次检查 1, 3, 5 均在集合 {3, 5, 1} 中 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canMakeArithmeticProgression(vector<int>& arr) {
        auto [a, b] = minmax_element(arr.begin(), arr.end());
        int n = arr.size();
        // 极差不能被 n - 1 整除时不存在整数公差
        if ((*b - *a) % (n - 1) != 0) {
            return false;
        }
        // 计算唯一确定的公差 d
        int d = (*b - *a) / (n - 1);
        unordered_set<int> s(arr.begin(), arr.end());
        for (int i = 0; i < n; ++i) {
            // 验证等差数列第 i 项是否存在于哈希集合中
            if (!s.count(*a + d * i)) {
                return false;
            }
        }
        return true;
    }
};