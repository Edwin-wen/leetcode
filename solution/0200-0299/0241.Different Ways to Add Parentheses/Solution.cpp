// clang-format off
// ============================================================================
// 241. 为运算表达式设计优先级 - 方法一：分治 + 记忆化搜索
//
// 【算法思路】
// 表达式中的每一个二元运算符都可以作为最后一步计算的根节点，从而将原表达式划分为左右两个子表达式。
// 递归求出左右子表达式各自所有可能的计算结果列表，再按当前运算符进行笛卡尔积组合，并利用哈希表缓存已计算过的子串结果，避免重复递归。
// 当子表达式不再包含运算符（仅由数字组成）时，直接将其解析为单元素整数列表返回。
//
// 【图示推演】
// 以 expression = 「2*3-4*5」 为例（枚举最后执行的运算符）：
//   split at 「*」(index 1):  left=「2」->[2]   right=「3-4*5」->[-17, -5]  => [-34, -10]
//   split at 「-」(index 3):  left=「2*3」->[6] right=「4*5」->[20]        => [-14]
//   split at 「*」(index 5):  left=「2*3-4」->[2, -2]  right=「5」->[5]     => [10, -10]
// 汇总全部结果：[-34, -10, -14, 10, -10]
//
// 【复杂度分析】
// 时间复杂度：O(2^n) 级别（与卡特兰数及组合结果数相关，记忆化可避免相同子串重复求解），其中 n 为表达式长度。
// 空间复杂度：O(n * C_k) 级别，用于递归栈与记忆化表存储各子串的结果集。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> diffWaysToCompute(string expression) {
        return dfs(expression);
    }

    vector<int> dfs(string exp) {
        // 命中记忆化缓存则直接返回该子串的所有可能结果
        if (memo.count(exp)) return memo[exp];
        // 题目数字在 [0, 99] 内，长度小于 3 说明不含运算符，直接转为整数
        if (exp.size() < 3) return {stoi(exp)};
        vector<int> ans;
        int n = exp.size();
        for (int i = 0; i < n; ++i) {
            char c = exp[i];
            // 以当前运算符作为最后一步计算，分治求解左右子表达式
            if (c == '-' || c == '+' || c == '*') {
                vector<int> left = dfs(exp.substr(0, i));
                vector<int> right = dfs(exp.substr(i + 1, n - i - 1));
                for (int& a : left) {
                    for (int& b : right) {
                        // 对左右子结果集合做笛卡尔积并按当前运算符求值
                        if (c == '-')
                            ans.push_back(a - b);
                        else if (c == '+')
                            ans.push_back(a + b);
                        else
                            ans.push_back(a * b);
                    }
                }
            }
        }
        // 将当前子串的结果列表写入记忆化表
        memo[exp] = ans;
        return ans;
    }

private:
    unordered_map<string, vector<int>> memo;
};