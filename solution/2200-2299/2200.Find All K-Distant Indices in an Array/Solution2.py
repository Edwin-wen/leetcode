# ============================================================================
# 2200. 找出数组中的所有 K 近邻下标 - 方法二：预处理 + 二分查找
# 【算法思路】
# 先遍历一遍数组，将所有满足 nums[i] == key 的下标按升序存入数组 idx。
# 再枚举每个下标 i，问题转化为判断有序数组 idx 中是否存在元素落在闭区间 [i - k, i + k] 内：用二分查找求第一个 >= i - k 的下标 l 和最后一个 <= i + k 的下标 r，若 l <= r 则说明区间非空，将 i 加入答案。
# 【图示推演】
# 以 nums = [3, 4, 9, 1, 3, 9, 5], key = 9, k = 1 为例：
# 预处理 idx = [2, 5]
# i=0: 查区间 [-1, 1] -> l=0(idx[0]=2), r=-1 -> l > r，不加入
# i=1: 查区间 [0, 2]  -> l=0, r=0 -> l <= r，加入 1
# 依次判断所有 i，得到 [1, 2, 3, 4, 5, 6]
# 【复杂度分析】
# 时间复杂度：O(n log n)，预处理 O(n)，对每个下标执行两次二分 O(log n)。
# 空间复杂度：O(n)，用于存储所有等于 key 的下标数组 idx。
# ============================================================================

class Solution:
    def findKDistantIndices(self, nums: list[int], key: int, k: int) -> list[int]:
        # 预处理所有值为 key 的有序下标列表 idx
        idx = [i for i, x in enumerate(nums) if x == key]
        ans = []
        for i in range(len(nums)):
            # 二分查找 idx 中落在 [i - k, i + k] 内的左右边界并判断非空
            l = bisect_left(idx, i - k)
            r = bisect_right(idx, i + k) - 1
            if l <= r:
                ans.append(i)
        return ans
