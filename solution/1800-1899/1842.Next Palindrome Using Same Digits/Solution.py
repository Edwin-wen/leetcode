# ============================================================================
# 1842. 下个由相同数字构成的回文串 - 方法一：前半段求下一个排列 + 镜像对称
#
# 【算法思路】
# 1. 回文串由前一半（长度为 n/2）唯一决定；若长度 n 为奇数，正中间字符无法变动。
# 2. 对前一半子串执行「下一个字典序排列（Next Permutation）」：从右向左找首个递增对 nums[i] < nums[i+1]，再从右向左找首个大于 nums[i] 的 nums[j] 交换，并将 [i+1, n/2-1] 反转。
# 3. 若前一半已为最大排列（无下一个排列），返回空串；否则将更新后的前一半镜像复制到后一半即可。
#
# 【图示推演】
# 以 num = 「45544554」 为例（n = 8，前半段为 「4554」）：
#   前半段 「4554」 求下一个排列：
#     i=0('4') < '5'，从右找首个 > '4' 的位置 j=2('5')
#     交换得 「5544」，反转 [1..3] 得 「5445」
#   镜像到后半段：「5445」 + 「5445」 = 「54455445」
#
# 【复杂度分析】
# - 时间复杂度：O(n)，求下一个排列与镜像赋值各需线性遍历一次。
# - 空间复杂度：O(n)，字符数组或子串占用 O(n) 空间。
# ============================================================================

class Solution:
    def nextPalindrome(self, num: str) -> str:
        def next_permutation(nums: list[str]) -> bool:
            n = len(nums) // 2
            i = n - 2
            # 在前半段从右向左找首个满足 nums[i] < nums[i+1] 的下标
            while i >= 0 and nums[i] >= nums[i + 1]:
                i -= 1
            if i < 0:
                return False
            j = n - 1
            while j >= 0 and nums[j] <= nums[i]:
                j -= 1
            # 交换 nums[i] 与右侧最小的大于它的字符
            nums[i], nums[j] = nums[j], nums[i]
            # 将后缀反转为升序以得到最小下一个排列
            nums[i + 1 : n] = nums[i + 1 : n][::-1]
            return True

        nums = list(num)
        if not next_permutation(nums):
            return ""
        n = len(nums)
        for i in range(n // 2):
            # 将前半段镜像复制到后半段
            nums[n - i - 1] = nums[i]
        return "".join(nums)
