# ============================================================================
# 2418. 按身高排序 - 方法一：下标数组排序
# 【算法思路】
# 创建一个长度为 n 的下标数组 idx（idx[i] = i），以对应的身高 heights[i] 为关键字对下标数组进行降序排序。
# 排序完成后，依次遍历 idx 中的下标 i，将 names[i] 收集到结果数组中即可。
# 【图示推演】
# 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
#   初始下标：idx = [0, 1, 2]
#   按 heights 降序排列 idx：idx = [0(180), 2(170), 1(165)]
#   按 idx 取姓名：[「Mary」, 「Emma」, 「John」]
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序下标数组耗时 O(n log n)。
# 空间复杂度：O(n)，用于存储下标数组 idx。
# ============================================================================

class Solution:
    def sortPeople(self, names: list[str], heights: list[int]) -> list[str]:
        idx = list(range(len(heights)))
        # 按身高的相反数升序（即身高降序）对下标排序
        idx.sort(key=lambda i: -heights[i])
        return [names[i] for i in idx]
