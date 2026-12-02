# ============================================================================
# 300. 最长递增子序列 - 方法二：离散化 + 树状数组维护前缀最大值
#
# 【算法思路】
# 方法一的瓶颈在于每次需要 O(n) 扫描左侧所有小于 nums[i] 的元素。如果把数组元素排序去重后离散化为 1..m 的整数秩，则「查询左侧所有比 x 小的元素的最大 DP 值」等价于查询树状数组上的前缀最大值 query(rank(x) - 1)。
# 树状数组（Binary Indexed Tree）每个节点维护区间最大值：update(x, v) 沿 x += lowbit(x) 向上更新最大值；query(x) 沿 x -= lowbit(x) 向前合并最大值。
# 按原数组顺序遍历每个 x：先查询 t = tree.query(rank - 1) + 1，再执行 tree.update(rank, t) 写入当前值，最终 tree.query(m) 即为全局最长递增子序列长度。
#
# 【图示推演】
# 示例：nums = [10, 9, 2, 5, 3, 7]
# 排序去重 s = [2, 3, 5, 7, 9, 10] -> 离散化秩依次为 1..6
# 遍历 nums：
#   10(秩6) -> query(5)+1=1 -> update(6, 1)
#    9(秩5) -> query(4)+1=1 -> update(5, 1)
#    2(秩1) -> query(0)+1=1 -> update(1, 1)
#    5(秩3) -> query(2)+1=2 -> update(3, 2)
#    3(秩2) -> query(1)+1=2 -> update(2, 2)
#    7(秩4) -> query(3)+1=3 -> update(4, 3) -> query(6)=3
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，离散化排序 O(n log n)，每个元素执行一次二分与树状数组查询更新各 O(log n)。
# - 空间复杂度：O(n)，离散化数组 s 与树状数组 c 均为线性空间。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            # 向父节点方向更新树状数组维护的最大值
            self.c[x] = max(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        mx = 0
        while x:
            # 沿 lowbit 向下跳转求解前缀 [1, x] 最大值
            mx = max(mx, self.c[x])
            x -= x & -x
        return mx


class Solution:
    def lengthOfLIS(self, nums: list[int]) -> int:
        # 排序去重完成离散化，对每个元素先查询前驱再更新树状数组
        s = sorted(set(nums))
        m = len(s)
        tree = BinaryIndexedTree(m)
        for x in nums:
            x = bisect_left(s, x) + 1
            t = tree.query(x - 1) + 1
            tree.update(x, t)
        return tree.query(m)
