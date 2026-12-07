// clang-format off
// ============================================================================
// 241. 为运算表达式设计优先级 - 方法一：分治 + 记忆化搜索
//
// 【题目描述】
// 给你一个由数字和运算符组成的字符串 expression ，按不同优先级组合数字和运算符，计算并返回所有可能组合的结果。你可以 按任意顺序 返回答案。
//
// 生成的测试用例满足其对应输出值符合 32 位整数范围，不同结果的数量不超过 10^4 。
//
// 示例 1：
//
// 输入：expression = "2-1-1"
// 输出：[0,2]
// 解释：
// ((2-1)-1) = 0
// (2-(1-1)) = 2
//
// 示例 2：
//
// 输入：expression = "2*3-4*5"
// 输出：[-34,-14,-10,-10,10]
// 解释：
// (2*(3-(4*5))) = -34
// ((2*3)-(4*5)) = -14
// ((2*(3-4))*5) = -10
// (2*((3-4)*5)) = -10
// (((2*3)-4)*5) = 10
//
// 提示：
//
// - 1 <= expression.length <= 20
//
// - expression 由数字和算符 '+'、'-' 和 '*' 组成。
//
// - 输入表达式中的所有整数值在范围 [0, 99]
//
// - 输入表达式中的所有整数都没有前导 '-' 或 '+' 表示符号。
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
    private static Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        return dfs(expression);
    }

    private List<Integer> dfs(String exp) {
        // 若记忆化哈希表中已存在该子串，直接返回缓存列表
        if (memo.containsKey(exp)) {
            return memo.get(exp);
        }
        List<Integer> ans = new ArrayList<>();
        // 长度小于 3 说明不包含运算符，直接解析为单个数字
        if (exp.length() < 3) {
            ans.add(Integer.parseInt(exp));
            return ans;
        }
        for (int i = 0; i < exp.length(); ++i) {
            char c = exp.charAt(i);
            // 以当前运算符为界切分左右子表达式并递归求解
            if (c == '-' || c == '+' || c == '*') {
                List<Integer> left = dfs(exp.substring(0, i));
                List<Integer> right = dfs(exp.substring(i + 1));
                // 枚举左右结果组合并依据运算符生成合并结果
                for (int a : left) {
                    for (int b : right) {
                        if (c == '-') {
                            ans.add(a - b);
                        } else if (c == '+') {
                            ans.add(a + b);
                        } else {
                            ans.add(a * b);
                        }
                    }
                }
            }
        }
        // 记录当前子串对应的结果列表到 memo
        memo.put(exp, ans);
        return ans;
    }
}