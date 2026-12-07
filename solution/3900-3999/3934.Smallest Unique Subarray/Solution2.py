# ============================================================================
# 3934. 最短唯一子数组 - 方法二：二分查找 + 倍增
#
# 【算法思路】
# 最短唯一子数组长度具有单调性，可在 [1, n] 上二分答案。为避免哈希碰撞，采用倍增思想为所有长度为 2^k 的窗口分配精确编号 names[k][i]：第 0 层为原数组，第 k+1 层由相邻两段长度 2^k 的编号对 (names[k][i], names[k][i + 2^k]) 离散化得到。
# 判定任意长度 L 是否存在唯一子数组时，取 k = floor(log2(L))，每个窗口由前缀 2^k 与后缀 2^k 的编号对 (names[k][i], names[k][i + L - 2^k]) 唯一确定，统计该编号对频次，若存在频次为 1 则可行。
#
# 【图示推演】
# 示例：nums = [1, 1, 2, 2, 1]
# k=0 (长1): names[0] = [1, 1, 2, 2, 1]
# k=1 (长2): 配对 (1,1)->0, (1,2)->1, (2,2)->2, (2,1)->3 => names[1] = [0, 1, 2, 3]
# 判定 L=3 (k=1, shift=1): 编号对 (0,1), (1,2), (2,3) 频次均为 1 -> 可行
# 判定 L=1 (k=0, shift=0): 编号对 (1,1)x3, (2,2)x2 -> 不可行；最终二分得 2
#
# 【复杂度分析】
# 时间复杂度：O(n log n)（若使用排序离散化则为 O(n log^2 n)），倍增预处理 O(log n) 层，二分 O(log n) 次。
# 空间复杂度：O(n log n)，用于保存各层倍增窗口编号。
# ============================================================================

class Solution:
    def smallestUniqueSubarray(self, nums: list[int]) -> int:
        n = len(nums)
        names = [nums]  # names[k][i] same for equal windows nums[i:i + 2**k]
        # 倍增合并相邻 2^k 窗口并为其分配递增编号
        for k in range(n.bit_length() - 1):  # blocks of 2, 4, 8, ... while they fit
            ids = {}  # pair of halves -> number of the whole window
            names.append(
                [
                    ids.setdefault(pair, len(ids))
                    for pair in zip(names[k], names[k][2**k :])
                ]
            )

        def found(length):  # is some window of this length unique?
            k = (
                length.bit_length() - 1
            # 用前 2^k 与后 2^k 的编号对计数，判断是否存在频次为 1 的窗口
            )  # its first 2**k elements and its last 2**k cover it
            return 1 in Counter(zip(names[k], names[k][length - 2**k :])).values()

        # 二分查找首个满足存在唯一子数组的长度
        return bisect_left(range(1, n), True, key=found) + 1
