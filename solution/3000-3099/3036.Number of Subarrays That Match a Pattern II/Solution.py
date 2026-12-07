# ============================================================================
# 3036. 匹配模式数组的子数组数目 II - 方法一：KMP 算法
#
# 【算法思路】
# 本题与 3034 题题意相同，但 n <= 10^6，暴力枚举会超时。
# 将 nums 中相邻元素的大小关系转化为长度为 n - 1 的数组（升为 1、等为 0、降为 -1），
# 问题等价于在该数组中统计模式数组 pattern 出现的次数，直接使用 KMP 算法即可在线性时间内求解。
# 先对 pattern 预处理前缀函数（失败指针），再流式或显式扫描相邻关系数组完成匹配计数。
#
# 【图示推演】
# 以 nums = [1, 4, 4, 1, 3, 5, 5, 3], pattern = [1, 0, -1] 为例：
#   相邻关系序列 T = [1, 0, -1, 1, 1, 0, -1]
#   KMP 匹配 T 中的 pattern [1, 0, -1]：
#     下标 0..2 命中 -> res = 1，利用前缀函数回退继续匹配
#     下标 4..6 命中 -> res = 2
# 最终返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为 nums 长度，m 为 pattern 长度。
# 空间复杂度：O(m) 或 O(n + m)，用于存储 KMP 前缀函数（及可选的相邻关系数组）。
# ============================================================================

def partial(s):
    g, pi = 0, [0] * len(s)
    # 计算模式串的 KMP 前缀函数 pi
    for i in range(1, len(s)):
        while g and (s[g] != s[i]):
            g = pi[g - 1]
        pi[i] = g = g + (s[g] == s[i])
    return pi


def match(s, pat):
    pi = partial(pat)
    g, idx = 0, []
    for i in range(len(s)):
        # 失配时沿前缀函数 pi 回退
        while g and pat[g] != s[i]:
            g = pi[g - 1]
        g += pat[g] == s[i]
        # 完整匹配一次 pattern，记录位置并回退继续匹配
        if g == len(pi):
            idx.append(i + 1 - g)
            g = pi[g - 1]
    return idx


def string_find(s, pat):
    pi = partial(pat)
    g = 0
    for i in range(len(s)):
        while g and pat[g] != s[i]:
            g = pi[g - 1]
        g += pat[g] == s[i]
        if g == len(pi):
            return True
    return False


class Solution:
    def countMatchingSubarrays(self, nums: list[int], pattern: list[int]) -> int:
        # 将 nums 转化为相邻元素的 1 / 0 / -1 关系序列
        s = []
        for i in range(1, len(nums)):
            if nums[i] > nums[i - 1]:
                s.append(1)
            elif nums[i] == nums[i - 1]:
                s.append(0)
            else:
                s.append(-1)
        return len(match(s, pattern))
