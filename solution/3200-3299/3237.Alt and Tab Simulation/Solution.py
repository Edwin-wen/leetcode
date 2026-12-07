# ============================================================================
# 3237. Alt 和 Tab 模拟 - 方法一：哈希表 + 逆序遍历
# 【算法思路】
# 越晚被查询的窗口最终排在越前面，因此从后往前逆序遍历 queries，用布尔数组或哈希集合 s 去重，首次遇到的窗口依次加入答案数组。
# 最后正序遍历初始数组 windows，将从未出现在 queries 中的窗口按原相对顺序追加到答案末尾。
# 【图示推演】
# 示例: windows = [1, 2, 3], queries = [3, 3, 2]
# 逆序扫 queries: q=2 (未见) -> ans=[2]; q=3 (未见) -> ans=[2, 3]; q=3 (已见跳过)
# 正序扫 windows: w=1 (未见) -> ans=[2, 3, 1]; w=2,3 (已见跳过)
# 最终状态: [2, 3, 1]
# 【复杂度分析】
# 时间复杂度 O(n + m)，空间复杂度 O(n)，其中 n 和 m 分别为 windows 和 queries 的长度。
# ============================================================================

class Solution:
    def simulationResult(self, windows: list[int], queries: list[int]) -> list[int]:
        s = set()
        ans = []
        # 逆序遍历查询并去重，确定被切换窗口的最终靠前顺序
        for q in queries[::-1]:
            if q not in s:
                ans.append(q)
                s.add(q)
        # 将从未被查询过的窗口按初始顺序追加到末尾
        for w in windows:
            if w not in s:
                ans.append(w)
        return ans
