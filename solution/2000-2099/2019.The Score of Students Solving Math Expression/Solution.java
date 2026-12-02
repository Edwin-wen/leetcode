// clang-format off
// ============================================================================
// 2019. 解出数学表达式的学生分数 - 方法一：区间动态规划
//
// 【算法思路】
// 先按标准「先乘后加」优先级用 cal(s) 算出表达式的唯一正确答案 x。
// 表达式含 m = (n + 1) / 2 个数字，用区间 DP 集合 f[i][j] 记录第 i 到第 j 个数字按任意运算顺序可能得到的所有不超过 1000 的结果（题目保证学生答案不超过 1000，且运算符只有 + 与 *，中间结果单调不减故可剪枝）。
// 枚举分割点 k 合并 f[i][k] 与 f[k + 1][j] 后，统计 answers 频次：等于 x 每人得 5 分，否则若在 f[0][m - 1] 中每人得 2 分。
//
// 【图示推演】
// 以 s = 「7+3*1*2」, answers = [20, 13, 42] 为例：
//   正确计算 cal(s)：7 + (3*1*2) = 13
//   区间 DP 合并 f[0][3]：{13, 20}（如 (7+3)*1*2 = 20）
//   打分：13 得 5 分，20 得 2 分，42 得 0 分  ==> 总分 7
//
// 【复杂度分析】
// 时间复杂度：O(m^3 * M^2)，其中 m <= 16 为数字个数，M <= 1000 为值域剪枝上限。
// 空间复杂度：O(m^2 * M)。
// ============================================================================
// clang-format on

class Solution {
    public int scoreOfStudents(String s, int[] answers) {
        int n = s.length();
        int x = cal(s);
        int m = (n + 1) >> 1;
        Set<Integer>[][] f = new Set[m][m];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < m; ++j) {
                f[i][j] = new HashSet<>();
            }
            // 单数字区间的初始结果集合仅包含该数字
            f[i][i].add(s.charAt(i << 1) - '0');
        }
        for (int i = m - 1; i >= 0; --i) {
            for (int j = i; j < m; ++j) {
                for (int k = i; k < j; ++k) {
                    for (int l : f[i][k]) {
                        for (int r : f[k + 1][j]) {
                            // 枚举分界点 k 的运算符，合并左右子区间并将 <= 1000 的值加入集合
                            char op = s.charAt(k << 1 | 1);
                            if (op == '+' && l + r <= 1000) {
                                f[i][j].add(l + r);
                            } else if (op == '*' && l * r <= 1000) {
                                f[i][j].add(l * r);
                            }
                        }
                    }
                }
            }
        }
        int[] cnt = new int[1001];
        for (int ans : answers) {
            ++cnt[ans];
        }
        int ans = 5 * cnt[x];
        for (int i = 0; i <= 1000; ++i) {
            // 统计答对顺序错误答案的学生，每人计 2 分
            if (i != x && f[0][m - 1].contains(i)) {
                ans += 2 * cnt[i];
            }
        }
        return ans;
    }

    private int cal(String s) {
        int res = 0, pre = s.charAt(0) - '0';
        for (int i = 1; i < s.length(); i += 2) {
            char op = s.charAt(i);
            int cur = s.charAt(i + 1) - '0';
            // 先乘后加计算表达式唯一正确答案
            if (op == '*') {
                pre *= cur;
            } else {
                res += pre;
                pre = cur;
            }
        }
        res += pre;
        return res;
    }
}