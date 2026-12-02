// clang-format off
// ============================================================================
// 2303. 计算应缴税款总额 - 方法一：模拟
//
// 【算法思路】
// 税级按上限 upper 严格递增，用 prev 记录上一税级上限（初始为 0）。
// 顺序遍历每个税级 [upper, percent]，落入当前税级的应纳税金额为 max(0, min(income, upper) - prev)，乘以税率 percent 累加到整数 ans 中，最后统一除以 100.0 得到实缴税额，减少浮点累积误差。
//
// 【图示推演】
// 以 brackets = [[3, 50], [7, 10], [12, 25]], income = 10 为例：
//   第 0 档 (0~3,  50%): 金额 3 -> 3 * 50 = 150
//   第 1 档 (3~7,  10%): 金额 4 -> 4 * 10 = 40
//   第 2 档 (7~10, 25%): 金额 3 -> 3 * 25 = 75
//   总税额 = (150 + 40 + 75) / 100.0 = 2.65。
//
// 【复杂度分析】
// 时间复杂度：O(n)，遍历一次税级数组，其中 n 为 brackets 长度。
// 空间复杂度：O(1)，仅使用常数个额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    double calculateTax(vector<vector<int>>& brackets, int income) {
        int ans = 0, prev = 0;
        for (auto& e : brackets) {
            int upper = e[0], percent = e[1];
            // 计算落入当前税级的收入金额并乘以百分率累加
            ans += max(0, min(income, upper) - prev) * percent;
            prev = upper;
        }
        // 最后统一除以 100.0 转为实际税款
        return ans / 100.0;
    }
};