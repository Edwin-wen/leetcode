# ============================================================================
# 1067. 范围内的数字计数 - 方法一：数位 DP（前缀相减）
#
# 【题目描述】
# 给定一个在 0 到 9 之间的整数 d，和两个正整数 low 和 high 分别作为上下界。返回 d 在 low 和 high 之间的整数中出现的次数，包括边界 low 和 high。
#
# 示例 1：
#
# 输入：d = 1, low = 1, high = 13
# 输出：6
# 解释：
# 数字 d=1 在 1,10,11,12,13 中出现 6 次。注意 d=1 在数字 11 中出现两次。
#
# 示例 2：
#
# 输入：d = 3, low = 100, high = 250
# 输出：35
# 解释：
# 数字 d=3 在 103,113,123,130,131,...,238,239,243 出现 35 次。
#
# 提示：
#
# - 0 <= d <= 9
#
# - 1 <= low <= high <= 2×10^8
#
# 【算法思路】
# 统计区间 [low, high] 内所有整数中数字 d 出现的总次数，可利用前缀思想转化为 f(high) - f(low - 1)，其中 f(n) 表示 1..n 中数字 d 出现的次数。
# 在 f(n) 中将 n 从低到高拆成数位数组 a[1..len]，采用记忆化搜索 dfs(pos, cnt, lead, limit)：pos 为当前处理到的数位，cnt 为高位已填入的 d 的个数，lead 标记是否仍处于前导零状态，limit 标记当前位是否受限于原数上界 a[pos]。
# 特别注意当 lead 为真且当前位填 0 时，属于前导零而非有效数字 0，此时不累加 cnt（防止 d == 0 时误统计前导零）。
#
# 【图示推演】
# 示例: d = 1, low = 1, high = 13 -> 计算 f(13) - f(0)
# f(13): 拆位 a[2]=1, a[1]=3, 调用 dfs(pos=2, cnt=0, lead=true, limit=true)
#   pos=2 填 0(仍前导零): pos=1 可填 0..9 -> 仅 1 贡献 1 次
#   pos=2 填 1(cnt=1, limit=true): pos=1 可填 0..3 -> 10(1次), 11(2次), 12(1次), 13(1次)
# f(13) = 1 + (1 + 2 + 1 + 1) = 6, f(0) = 0 -> 最终返回 6
#
# 【复杂度分析】
# 时间复杂度：O(L^2 * 10)，其中 L = log10(high) <= 10 为十进制位数；空间复杂度：O(L^2)。
#
# 【语言实现说明】
# Python 版本使用 @cache 装饰器直接记忆化 dfs 的全部四个参数 (pos, cnt, lead, limit)，因此无需在无限制条件分支中手动读写 dp 表。
# ============================================================================

class Solution:
    def digitsCount(self, d: int, low: int, high: int) -> int:
        # 利用前缀相减 f(high) - f(low - 1) 求解闭区间计数
        return self.f(high, d) - self.f(low - 1, d)

    def f(self, n, d):
        @cache
        def dfs(pos, cnt, lead, limit):
            if pos <= 0:
                return cnt
            # 受上界限制时当前位最大只能填 a[pos]，否则可填 0..9
            up = a[pos] if limit else 9
            ans = 0
            for i in range(up + 1):
                # 前导零期间填 0 不算作有效数字 0，保持 lead 为 True
                if i == 0 and lead:
                    ans += dfs(pos - 1, cnt, lead, limit and i == up)
                else:
                    ans += dfs(pos - 1, cnt + (i == d), False, limit and i == up)
            return ans

        a = [0] * 11
        l = 0
        while n:
            l += 1
            a[l] = n % 10
            n //= 10
        return dfs(l, 0, True, True)
