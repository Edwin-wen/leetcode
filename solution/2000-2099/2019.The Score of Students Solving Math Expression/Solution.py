# ============================================================================
# 2019. 解出数学表达式的学生分数 - 方法一：区间动态规划
#
# 【算法思路】
# 先按标准「先乘后加」优先级用 cal(s) 算出表达式的唯一正确答案 x。
# 表达式含 m = (n + 1) / 2 个数字，用区间 DP 集合 f[i][j] 记录第 i 到第 j 个数字按任意运算顺序可能得到的所有不超过 1000 的结果（题目保证学生答案不超过 1000，且运算符只有 + 与 *，中间结果单调不减故可剪枝）。
# 枚举分割点 k 合并 f[i][k] 与 f[k + 1][j] 后，统计 answers 频次：等于 x 每人得 5 分，否则若在 f[0][m - 1] 中每人得 2 分。
#
# 【图示推演】
# 以 s = 「7+3*1*2」, answers = [20, 13, 42] 为例：
#   正确计算 cal(s)：7 + (3*1*2) = 13
#   区间 DP 合并 f[0][3]：{13, 20}（如 (7+3)*1*2 = 20）
#   打分：13 得 5 分，20 得 2 分，42 得 0 分  ==> 总分 7
#
# 【复杂度分析】
# 时间复杂度：O(m^3 * M^2)，其中 m <= 16 为数字个数，M <= 1000 为值域剪枝上限。
# 空间复杂度：O(m^2 * M)。
# ============================================================================

class Solution:
    def scoreOfStudents(self, s: str, answers: list[int]) -> int:
        def cal(s: str) -> int:
            res, pre = 0, int(s[0])
            # 按先乘后加优先级扫描计算表达式正确答案
            for i in range(1, n, 2):
                if s[i] == "*":
                    pre *= int(s[i + 1])
                else:
                    res += pre
                    pre = int(s[i + 1])
            res += pre
            return res

        n = len(s)
        x = cal(s)
        m = (n + 1) >> 1
        f = [[set() for _ in range(m)] for _ in range(m)]
        for i in range(m):
            # 初始化单个数字区间的可能结果集合
            f[i][i] = {int(s[i << 1])}
        for i in range(m - 1, -1, -1):
            for j in range(i, m):
                for k in range(i, j):
                    for l in f[i][k]:
                        for r in f[k + 1][j]:
                            # 枚举分界点 k 合并左右子区间，剪枝超过 1000 的中间值
                            if s[k << 1 | 1] == "+" and l + r <= 1000:
                                f[i][j].add(l + r)
                            elif s[k << 1 | 1] == "*" and l * r <= 1000:
                                f[i][j].add(l * r)
        cnt = Counter(answers)
        ans = cnt[x] * 5
        for k, v in cnt.items():
            # 对非正确答案但在 f[0][m-1] 中的答案每人加 2 分
            if k != x and k in f[0][m - 1]:
                ans += v << 1
        return ans
