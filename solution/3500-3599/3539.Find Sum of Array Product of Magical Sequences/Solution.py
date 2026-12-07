# ============================================================================
# 3539. 魔法序列的数组乘积之和 - 方法一：组合数学 + 记忆化搜索
# 【算法思路】
# 序列长度为 m，按 nums 的下标 i 从低位到高位依次决定下标 i 在序列中出现的次数 t (0 <= t <= j)。
# 定义 dfs(i, j, k, st) 表示当前处理到 nums[i]、还需分配 j 个序列位置、还需 k 个二进制置位、来自低位的进位为 st 时的乘积总和。
# 若下标 i 出现 t 次，从剩余 j 个位置中选 t 个的方案数为 C(j, t)，乘积贡献为 nums[i]^t；当前二进制位总和为 nt = t + st，产生置位 nt & 1，向下一位进位 nt >> 1。预处理阶乘与逆元以 O(1) 计算组合数。
# 【图示推演】
# 以 m = 2, k = 1, nums = [2, 3] 为例，调用 dfs(0, 2, 1, 0)：
# 1. i=0 选 t=2 次：C(2,2)*2^2 = 4，nt = 2+0 = 2 -> 当前位 0，进位 st=1，进入 dfs(1, 0, 1, 1)
# 2. i=1 选 t=0 次：nt = 0+1 = 1 -> 当前位 1，剩余 k=0，进位 st=0，进入 dfs(2, 0, 0, 0) 返回 1
# 3. 该分支贡献 4 * 1 = 4（对应序列 [0, 0]，2^0+2^0=2 有 1 个置位）
# 【复杂度分析】
# 时间复杂度：O(n * m^3 * k)，状态数 O(n * m^2 * k)，每个状态枚举 t 需要 O(m)。
# 空间复杂度：O(n * m^2 * k)，四维记忆化数组占用空间。
# ============================================================================

mx = 30
mod = 10**9 + 7
f = [1] + [0] * mx
g = [1] + [0] * mx

# 预处理阶乘 f 与阶乘逆元 g 以 O(1) 计算组合数
for i in range(1, mx + 1):
    f[i] = f[i - 1] * i % mod
    g[i] = pow(f[i], mod - 2, mod)


def comb(m: int, n: int) -> int:
    return f[m] * g[n] * g[m - n] % mod


class Solution:
    def magicalSum(self, m: int, k: int, nums: list[int]) -> int:
        @cache
        def dfs(i: int, j: int, k: int, st: int) -> int:
            if k < 0 or (i == len(nums) and j > 0):
                return 0
            # 处理完所有下标后，扣除残余进位 st 的置位数并判断是否恰好为 0
            if i == len(nums):
                while st:
                    k -= st & 1
                    st >>= 1
                return int(k == 0)
            res = 0
            for t in range(j + 1):
                # 枚举下标 i 出现 t 次，更新当前位置位与向高位的进位 nt >> 1
                nt = t + st
                p = pow(nums[i], t, mod)
                nk = k - (nt & 1)
                # 累加组合数 C(j, t)、乘积贡献 nums[i]^t 与后续子问题之和
                res += comb(j, t) * p * dfs(i + 1, j - t, nk, nt >> 1)
                res %= mod
            return res

        ans = dfs(0, m, k, 0)
        dfs.cache_clear()
        return ans
