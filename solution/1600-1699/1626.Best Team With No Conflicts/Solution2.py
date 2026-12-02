# ============================================================================
# 1626. 无矛盾的最佳球队 - 方法二：排序 + 树状数组
# 【算法思路】
# 与方法一相同，先将球员按 (score, age) 升序排序，问题转化为求年龄不超过当前球员 age 的历史最大总分，再加上当前 score。
# 利用树状数组（BIT）按年龄下标维护前缀最大值：对每位球员，先查询 query(age) 得到年龄 <= age 的最大得分，再加上 score 后通过 update(age, val) 更新树状数组，最终返回 query(max_age)。
# 【图示推演】
# 以排序后 arr = [(4,2), (5,1), (5,1), (6,2)] 为例：
# (4,2): query(2)=0 -> update(2, 4)
# (5,1): query(1)=0 -> update(1, 5)；(5,1): query(1)=5 -> update(1, 10)
# (6,2): query(2)=10 -> update(2, 16) -> 最终 query(2) = 16
# 【复杂度分析】
# 时间复杂度：O(n (log n + log m))，其中 m 为最大年龄，每次查询与更新耗时 O(log m)。
# 空间复杂度：O(n + m)，存储排序数组与树状数组。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x, val):
        while x <= self.n:
            # 树状数组更新前缀最大值
            self.c[x] = max(self.c[x], val)
            x += x & -x

    def query(self, x):
        s = 0
        while x:
            # 查询年龄不超过 x 的最大总分
            s = max(s, self.c[x])
            x -= x & -x
        return s


class Solution:
    def bestTeamScore(self, scores: list[int], ages: list[int]) -> int:
        m = max(ages)
        tree = BinaryIndexedTree(m)
        for score, age in sorted(zip(scores, ages)):
            # 按 (score, age) 升序遍历，以 O(log m) 完成 DP 转移
            tree.update(age, score + tree.query(age))
        return tree.query(m)
