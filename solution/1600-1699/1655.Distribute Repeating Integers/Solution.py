# ============================================================================
# 1655. 分配重复整数 - 方法一：状态压缩动态规划 + 子集枚举
#
# 【算法思路】
# 统计 nums 中每种不同数字的出现频次存入 arr（长度 n <= 50），顾客数 m <= 10，可用 m 位二进制掩码表示顾客子集。
# 先预处理每个顾客子集掩码 i 所需的总整数个数 s[i]。
# 定义 f[i][j] 表示前 i + 1 种数字能否满足顾客集合 j：若 f[i - 1][j] 已为真则直接继承；
# 否则枚举 j 的非空子集 k 分给第 i 种数字，当 s[k] <= arr[i] 且剩余集合 j ^ k 可由前 i 种数字满足时，f[i][j] = true。
#
# 【图示推演】
# 示例：nums = [1,1,2,2], quantity = [2,2] -> arr = [2, 2], m = 2
#   子集和 s: s[00]=0, s[01]=2, s[10]=2, s[11]=4
#   i=0 (arr[0]=2): f[0][01]=true, f[0][10]=true, f[0][11]=false
#   i=1 (arr[1]=2): 枚举 j=11 的子集 k=01 -> s[01]<=2 且 f[0][10]=true -> f[1][11]=true
#   最终返回 f[1][11] = true
#
# 【复杂度分析】
# 时间复杂度：O(n * 3^m)，其中 n 为不同数字个数（<= 50），m 为顾客数（<= 10），枚举所有子集的子集总数为 3^m。
# 空间复杂度：O(n * 2^m)，DP 状态表空间。
# ============================================================================

class Solution:
    def canDistribute(self, nums: list[int], quantity: list[int]) -> bool:
        m = len(quantity)
        s = [0] * (1 << m)
        for i in range(1, 1 << m):
            for j in range(m):
                if i >> j & 1:
                    # 预处理顾客子集 i 所需的总整数数量 s[i]
                    s[i] = s[i ^ (1 << j)] + quantity[j]
                    break
        cnt = Counter(nums)
        arr = list(cnt.values())
        n = len(arr)
        f = [[False] * (1 << m) for _ in range(n)]
        for i in range(n):
            f[i][0] = True
        for i, x in enumerate(arr):
            for j in range(1, 1 << m):
                # 前 i-1 种数字已可满足集合 j 时直接继承
                if i and f[i - 1][j]:
                    f[i][j] = True
                    continue
                k = j
                # 枚举集合 j 的所有非空子集 k
                while k:
                    ok1 = j == k if i == 0 else f[i - 1][j ^ k]
                    # 校验当前数字数量 x 能否满足子集 k 的总需求
                    ok2 = s[k] <= x
                    if ok1 and ok2:
                        f[i][j] = True
                        break
                    k = (k - 1) & j
        return f[-1][-1]
