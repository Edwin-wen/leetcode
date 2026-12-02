# ============================================================================
# 658. 找到 K 个最接近的元素 - 方法三：二分查找窗口左边界
#
# 【算法思路】
# 同样基于结果是长度为 k 的连续子数组，设该窗口的左边界为 left，则 left 的合法取值范围是 [0, n - k]。
# 考察候选窗口 [mid, mid + k - 1] 与向右移动一格后的窗口 [mid + 1, mid + k]：两者的公共部分完全相同，优劣仅取决于移出的左端 arr[mid] 与新入的右端 arr[mid + k] 谁离 x 更近。
# 在有序数组中比较 x - arr[mid] 与 arr[mid + k] - x（注意不用绝对值即可同时处理 x 落在窗口内、左侧或右侧的所有情形）：若 x - arr[mid] <= arr[mid + k] - x，说明 arr[mid] 至少不比 arr[mid + k] 差，最优左边界不可能在 mid 右侧，故收缩 right = mid；否则令 left = mid + 1。最终返回 arr[left : left + k]。
#
# 【图示推演】
# 示例：arr = [1, 2, 3, 4, 5], k = 4, x = 3 (n = 5)
# 二分范围 left=0, right=5-4=1
# mid = (0 + 1) / 2 = 0: 比较 x-arr[0] = 3-1 = 2 与 arr[4]-x = 5-3 = 2
# 2 <= 2 成立 -> right = 0，循环结束，返回 arr[0..4] = [1, 2, 3, 4]
#
# 【复杂度分析】
# - 时间复杂度：O(log(n - k) + k)，二分查找左边界耗时 O(log(n - k))，构造长度 k 的结果耗时 O(k)。
# - 空间复杂度：O(1)，忽略返回值存储，仅使用常数个整型变量。
# ============================================================================

class Solution:
    def findClosestElements(self, arr: list[int], k: int, x: int) -> list[int]:
        left, right = 0, len(arr) - k
        # 二分定位长度为 k 的目标窗口起始下标 left
        while left < right:
            mid = (left + right) >> 1
            # 通过比较 x - arr[mid] 与 arr[mid + k] - x 判断窗口应左移还是右移
            if x - arr[mid] <= arr[mid + k] - x:
                right = mid
            else:
                left = mid + 1
        return arr[left : left + k]
