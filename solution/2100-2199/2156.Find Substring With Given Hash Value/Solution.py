# ============================================================================
# 2156. 查找给定哈希值的子串 - 方法一：滑动窗口 + 倒序遍历
#
# 【算法思路】
# 若从左向右滑动窗口，移除左端字符涉及除以 power 取模，需要求模逆元且 modulo 不一定与 power 互质；改为从右向左倒序滑窗，只需乘法、加减法与取模。
# 先用秦九韶算法倒序算出末尾长度 k 子串的哈希值 h 及最高位权重 p = power^(k-1) mod modulo；再向左滑动窗口，每次减去移出的最高位贡献 pre * p，整体乘 power 后加上新移入的最低位 cur，若命中 hashValue 则更新答案起点 j（越靠左越覆盖，最终得到第一个匹配子串）。
#
# 【图示推演】
# 以 s = 「leetcode」, power = 7, modulo = 20, k = 2, hashValue = 0 为例：
#   初始末尾子串 「de」(i=6..7)：val(e)=5, val(d)=4, p = 7^1 = 7
#     h = (5*7 + 4) % 20 = 19
#   向左滑窗至 「ee」(i=1)：移除右侧 't' 贡献，乘 7 加 'e'
#     h = (5*7 + 5) % 20 = 0 == hashValue -> 更新 j = 1
#   继续滑至 i=0 (「le」) 未命中，最终返回 s[1:3] = 「ee」
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为字符串 s 的长度，倒序遍历一次完成所有窗口哈希计算。
# - 空间复杂度：O(1)，仅使用常数级辅助变量。
# ============================================================================

class Solution:
    def subStrHash(
        self, s: str, power: int, modulo: int, k: int, hashValue: int
    ) -> str:
        h, n = 0, len(s)
        p = 1
        for i in range(n - 1, n - 1 - k, -1):
            val = ord(s[i]) - ord("a") + 1
            # 倒序计算末尾长度为 k 的子串哈希值
            h = ((h * power) + val) % modulo
            if i != n - k:
                # 累乘维护最高位权重 p = power^(k-1) % modulo
                p = p * power % modulo
        j = n - k
        for i in range(n - 1 - k, -1, -1):
            pre = ord(s[i + k]) - ord("a") + 1
            cur = ord(s[i]) - ord("a") + 1
            # 滑窗左移一步，扣除移出字符贡献后乘 power 并加上新移入字符
            h = ((h - pre * p) * power + cur) % modulo
            if h == hashValue:
                j = i
        return s[j : j + k]
