# ============================================================================
# 294. 翻转游戏 II - 方法二：Sprague-Grundy 定理（SG 函数）
#
# 【算法思路】
# 连续的 '+' 极长子串之间互不影响，因此整个局面可视为若干独立子游戏的组合，每个子游戏只由连续 '+' 的长度 i 决定。
# 对长度为 i 的连续 '+' 执行一次翻转（去掉位置 j 与 j + 1），会将其分裂为长度 j 与 i - j - 2 的两段独立连续 '+'；因此其状态转移后的 SG 值为 SG(j) ^ SG(i - j - 2)。
# 利用 SG(i) = mex{ SG(j) ^ SG(i - j - 2) | 0 <= j < i - 1 } 递推记忆化求出各段 SG 值，再将原串中所有极长 '+' 段的 SG 值异或，结果大于 0 则先手必胜，否则先手必败。
#
# 【图示推演】
# 示例：currentState = 「++++」(一段长度为 4 的连续 '+')
# SG(0)=0, SG(1)=0
# SG(2)=mex{SG(0)^SG(0)} = mex{0} = 1
# SG(3)=mex{SG(0)^SG(1), SG(1)^SG(0)} = mex{0} = 1
# SG(4)=mex{SG(0)^SG(2), SG(1)^SG(1), SG(2)^SG(0)} = mex{1, 0} = 2
# 总 SG = SG(4) = 2 > 0 -> 先手必胜 (true)
#
# 【复杂度分析】
# - 时间复杂度：O(n^2)，计算长度 0..n 的 SG 值各需 O(n) 枚举分割点。
# - 空间复杂度：O(n)，用于存储 sg 数组及局部 mex 标记数组。
# ============================================================================

class Solution:
    def canWin(self, currentState: str) -> bool:
        def win(i):
            if sg[i] != -1:
                return sg[i]
            vis = [False] * n
            # 翻转后分裂为 j 与 i-j-2 两段，记录两者 SG 异或值
            for j in range(i - 1):
                vis[win(j) ^ win(i - j - 2)] = True
            # 求取最小未出现的非负整数作为 sg[i]
            for j in range(n):
                if not vis[j]:
                    sg[i] = j
                    return j
            return 0

        n = len(currentState)
        sg = [-1] * (n + 1)
        sg[0] = sg[1] = 0
        ans = i = 0
        while i < n:
            j = i
            # 统计各连续 '+' 块长度，异或全部分块的 SG 值判断胜负
            while j < n and currentState[j] == '+':
                j += 1
            ans ^= win(j - i)
            i = j + 1
        return ans > 0
