# ============================================================================
# 3159. 查询数组中元素的出现位置 - 方法一：预处理下标列表
#
# 【算法思路】
# 先线性扫描一遍 nums，将所有等于目标值 x 的元素下标按顺序存入数组 ids。
# 这样第 k 次（1-indexed）出现的 x 的下标就是 ids[k - 1]。
# 遍历每个查询 q：若 q - 1 < len(ids) 则返回 ids[q - 1]，否则说明 x 出现次数不足，返回 -1。
#
# 【图示推演】
# 以 nums = [1, 3, 1, 7], x = 1, queries = [1, 3, 2, 4] 为例：
#   预处理得到 ids = [0, 2]（共出现 2 次）
#   查询 1 -> ids[0] = 0
#   查询 3 -> 2 >= len(ids) -> -1
#   查询 2 -> ids[1] = 2；查询 4 -> -1，最终返回 [0, -1, 2, -1]。
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为 nums 长度，m 为 queries 长度。
# 空间复杂度：O(n)，最坏情况下所有元素均为 x，ids 长度为 n。
# ============================================================================

class Solution:
    def occurrencesOfElement(
        self, nums: list[int], queries: list[int], x: int
    ) -> list[int]:
        ids = [i for i, v in enumerate(nums) if v == x]
        # 根据预处理的下标列表 ids，O(1) 回答每次查询（越界返回 -1）
        return [ids[i - 1] if i - 1 < len(ids) else -1 for i in queries]
