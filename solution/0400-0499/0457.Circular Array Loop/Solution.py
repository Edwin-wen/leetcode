# ============================================================================
# 457. 环形数组是否存在循环 - 方法一：快慢指针 + 原地置零标记
#
# 【算法思路】
# 将环形数组视为有向图，每个下标 i 指向 next(i) = ((i + nums[i]) % n + n) % n。合法循环要求长度 k > 1 且沿途所有步长同号。
# 枚举每个未访问的起点 i，使用快慢指针同向推进：循环条件通过乘法 nums[slow] * nums[fast] > 0（以及 fast 下一步）确保全程方向一致且不含已标记的 0。
# 当 slow == fast 相遇时，只需检验 slow != next(slow) 即可排除长度为 1 的自环；若探测无合法环，则再沿路径将同向可达节点原地置 0，避免后续起点重复探测无环链。
#
# 【图示推演】
# 以 nums = [2, -1, 1, 2, 2] (n = 5) 为例：
# i=0: slow=0, fast=next(0)=2
# 第1步: nums[0]*nums[2]>0 且 nums[0]*nums[3]>0 -> slow=2, fast=next(next(2))=0
# 第2步: slow=2, fast=0 -> 同向推进至 slow=3, fast=3 (相遇!)
# 检验自环: next(3)=0 != 3 -> 存在长度 > 1 的同向环 (0->2->3->0)，返回 true。
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点最多被置零一次，所有快慢指针及清理步数总和为线性级别。
# 空间复杂度：O(1)，原地置零标记已访问的非环路径，无需额外辅助数组。
# ============================================================================

class Solution:
    def circularArrayLoop(self, nums: list[int]) -> bool:
        n = len(nums)

        def next(i):
            # 计算环形下标下一跳，取模两次保证非负
            return (i + nums[i] % n + n) % n

        for i in range(n):
            if nums[i] == 0:
                continue
            slow, fast = i, next(i)
            # 乘积大于 0 保证同正或同负且不为 0
            while nums[slow] * nums[fast] > 0 and nums[slow] * nums[next(fast)] > 0:
                if slow == fast:
                    # 相遇时若下一步不是自己，则找到长度至少为 2 的循环
                    if slow != next(slow):
                        return True
                    break
                slow, fast = next(slow), next(next(fast))
            j = i
            # 沿当前起点同向路径将元素清零标记，避免重复遍历
            while nums[j] * nums[next(j)] > 0:
                nums[j] = 0
                j = next(j)
        return False
