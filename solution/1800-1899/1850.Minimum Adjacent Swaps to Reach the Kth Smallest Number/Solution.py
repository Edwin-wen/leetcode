# ============================================================================
# 1850. 邻位交换的最小次数 - 方法一：求 k 次下一个排列 + 逆序对计数
#
# 【算法思路】
# 1. 对原字符串 num 连续执行 k 次「下一个字典序排列（next_permutation）」，得到第 k 个最小妙数 s。
# 2. 记录原串 num 中每个数字 0~9 出现的下标列表 d；随后遍历目标串 s，对相同数字按出现顺序贪心分配原串中对应的下标，得到目标位置映射数组 arr。
# 3. 将原串通过相邻交换变为目标串 s 的最少交换次数，等价于映射数组 arr 的逆序对总数（双重循环统计 arr[j] > arr[i] 且 j < i 的对数）。
#
# 【图示推演】
# 以 num = 「11112」, k = 4 为例：
#   4 次 next_permutation 后 s = 「21111」
#   原串下标：d[1] = [0, 1, 2, 3], d[2] = [4]
#   贪心映射 s -> arr = [4, 0, 1, 2, 3]
#   逆序对：(4,0), (4,1), (4,2), (4,3) 共 4 对 -> 返回 4
#
# 【复杂度分析】
# - 时间复杂度：O(n * (k + n))，求 k 次下一个排列需 O(nk)，双重循环统计逆序对需 O(n^2)。
# - 空间复杂度：O(n)，存储目标串 s、下标列表 d 与映射数组 arr。
# ============================================================================

class Solution:
    def getMinSwaps(self, num: str, k: int) -> int:
        def next_permutation(nums: list[str]) -> bool:
            n = len(nums)
            i = n - 2
            while i >= 0 and nums[i] >= nums[i + 1]:
                i -= 1
            if i < 0:
                return False
            j = n - 1
            while j >= 0 and nums[j] <= nums[i]:
                j -= 1
            nums[i], nums[j] = nums[j], nums[i]
            nums[i + 1 : n] = nums[i + 1 : n][::-1]
            return True

        s = list(num)
        for _ in range(k):
            # 执行 k 次下一个排列得到第 k 个最小妙数
            next_permutation(s)
        d = [[] for _ in range(10)]
        idx = [0] * 10
        n = len(s)
        for i, c in enumerate(num):
            j = ord(c) - ord("0")
            # 记录原串每个数字的出现下标列表
            d[j].append(i)
        arr = [0] * n
        for i, c in enumerate(s):
            j = ord(c) - ord("0")
            # 贪心映射目标串 s 为原串下标数组 arr
            arr[i] = d[j][idx[j]]
            idx[j] += 1
        # 统计 arr 的逆序对总数即为最少邻位交换次数
        return sum(arr[j] > arr[i] for i in range(n) for j in range(i))
