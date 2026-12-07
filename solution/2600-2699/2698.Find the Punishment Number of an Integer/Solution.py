# ============================================================================
# 2698. 求一个整数的惩罚数 - 方法一：枚举 + DFS 剪枝
#
# 【算法思路】
# 枚举 1 到 n 的每个整数 i，将 x = i * i 转为十进制字符串 s，用递归函数 check(s, idx, target) 判断能否将 s[idx..] 分割为若干连续子串，使其数值之和恰好等于 target（初始 target = i）。
# 在 check 中从 idx 开始向右逐位累加当前段数值 y：若 y > target 则后续继续累加只会更大，直接剪枝 break；否则递归检验剩余后缀 check(s, j + 1, target - y)。
#
# 【图示推演】
# 以 i = 36, x = 1296, s = 「1296」 为例，check(「1296」, 0, 36)：
# 1. 切出 「1」(y=1 <= 36) -> 递归 check(「1296」, 1, 35)
# 2. 切出 「29」(y=29 <= 35) -> 递归 check(「1296」, 3, 6)
# 3. 切出 「6」(y=6 <= 6) -> 递归 check(「1296」, 4, 0) 到达末尾且剩余和为 0 -> 返回 true
# 因此 36 合法，累加 1296 到惩罚数中
#
# 【复杂度分析】
# - 时间复杂度：O(n * 2^d)，其中 d <= 7 为 i^2 的十进制位数，剪枝后实际运行极快。
# - 空间复杂度：O(d)，递归调用栈深度不超过平方数的十进制位数。
# ============================================================================

class Solution:
    def punishmentNumber(self, n: int) -> int:
        def check(s: str, i: int, x: int) -> bool:
            m = len(s)
            # 遍历完所有数位后，剩余目标和为 0 表示分割成功
            if i >= m:
                return x == 0
            y = 0
            for j in range(i, m):
                y = y * 10 + int(s[j])
                # 当前段数值超过剩余目标和，剪枝退出循环
                if y > x:
                    break
                if check(s, j + 1, x - y):
                    return True
            return False

        ans = 0
        for i in range(1, n + 1):
            x = i * i
            # 枚举 1..n，若平方数满足分割条件则累加其平方
            if check(str(x), 0, i):
                ans += x
        return ans
