# ============================================================================
# 3134. 找出唯一性数组的中位数 - 方法一：二分查找 + 双指针
#
# 【算法思路】
# 长度为 n 的数组共有 m = n*(n+1)/2 个非空子数组，唯一性数组的中位数是第 (m+1)/2 小的值。
# 不同元素个数不超过 mx 的子数组数量随 mx 单调递增，因此可对答案 mx 进行二分查找。判定函数 check(mx) 使用滑动窗口与哈希表，统计不同元素种类 <= mx 的子数组总数，一旦达到 (m+1)/2 即返回 true。
#
# 【图示推演】
# 示例：nums = [1, 2, 3], n = 3, m = 6, 中位数位置 = (6+1)/2 = 3
#   二分范围 [0, 3]：
#     mid = 1：滑动窗口统计不同元素 <= 1 的子数组
#       r=0:[1] (+1), r=1:[2] (+1), r=2:[3] (+1) -> 总计 k = 3 >= 3 -> check(1)=true，收缩 r=1
#     mid = 0：check(0)=false -> 收缩 l=1
#   循环结束，返回 l = 1
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，二分查找 O(log n) 次，每次双指针滑动窗口 O(n)。
# 空间复杂度：O(n)，哈希表 cnt 最多存储 n 个不同元素。
# ============================================================================

class Solution:
    def medianOfUniquenessArray(self, nums: list[int]) -> int:
        def check(mx: int) -> bool:
            cnt = defaultdict(int)
            k = l = 0
            for r, x in enumerate(nums):
                cnt[x] += 1
                # 窗口内不同元素个数超过 mx 时，右移左指针收缩
                while len(cnt) > mx:
                    y = nums[l]
                    cnt[y] -= 1
                    if cnt[y] == 0:
                        cnt.pop(y)
                    l += 1
                # 累加右端点为 r 的合法子数组数量
                k += r - l + 1
                if k >= (m + 1) // 2:
                    return True
            return False

        n = len(nums)
        m = (1 + n) * n // 2
        # 二分查找第一个满足 check(mx) 为 True 的值
        return bisect_left(range(n), True, key=check)
