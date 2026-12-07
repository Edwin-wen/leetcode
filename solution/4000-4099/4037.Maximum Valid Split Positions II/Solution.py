# ============================================================================
# 4037. 最多有效分割位置 II - 方法一：前后缀 GCD + 枚举候选删除位置
# 【算法思路】
# 前缀 GCD 序列单调递减且每次变化至少减半，因此前缀与后缀 GCD 各自至多变化 O(log M) 次。
# 若下标 i 处前缀 GCD 与后缀 GCD 均未发生变化，则删除 nums[i] 不改变其余前后缀 GCD，反而使分割点减少，得分不会增加。
# 因此仅需正向、反向各扫描一次标记 GCD 发生变化的候选下标（至多 O(log M) 个），对这些候选下标分别删除后 O(n) 计分并与不删除取最大值。
# 【图示推演】
# 示例 nums = [10, 30, 15, 10]：
#   正向 GCD: [10, 10, 5, 5] -> 变化下标 pos1 = {0, 2}
#   反向 GCD: [10, 5, 5, 5]  -> 对应原下标 pos2 = {3, 2}
#   候选删除下标仅 {0, 2, 3}；删除下标 2 (15) 得 [10, 30, 10]，有效分割 2 个
#   与不删除得分 1 比较，返回最大值 2
# 【复杂度分析】
# 时间复杂度：O(n log^2 M)，至多 O(log M) 个候选位置，每次计分 O(n log M)。
# 空间复杂度：O(n)，用于存储标记数组与前后缀 GCD 数组。
# ============================================================================

class Solution:
    def maxValidSplits(self, nums: list[int]) -> int:
        n = len(nums)

        def calc(arr):
            m = len(arr)
            pre = [0] * m
            suf = [0] * m

            pre[0] = arr[0]
            for i in range(1, m):
                pre[i] = gcd(pre[i - 1], arr[i])

            suf[-1] = arr[-1]
            for i in range(m - 2, -1, -1):
                suf[i] = gcd(suf[i + 1], arr[i])

            ans = 0
            for i in range(m - 1):
                if pre[i] == suf[i + 1]:
                    ans += 1

            return ans

        def mark(arr):
            pos = [False] * n
            pos[0] = True
            g = arr[0]

            for i in range(1, n):
                # 记录前缀 GCD 严格变小的位置，总数不超过 O(log M)
                ng = gcd(g, arr[i])
                pos[i] = ng != g
                g = ng

            return pos

        # 正反两趟标记候选删除下标，排除无意义的删除位置
        pos1 = mark(nums)
        pos2 = mark(nums[::-1])

        ans = calc(nums)

        for i in range(n):
            # 仅对候选下标执行删除并重新统计有效分割数
            if pos1[i] or pos2[n - 1 - i]:
                arr = nums[:i] + nums[i + 1 :]
                ans = max(ans, calc(arr))

        return ans
