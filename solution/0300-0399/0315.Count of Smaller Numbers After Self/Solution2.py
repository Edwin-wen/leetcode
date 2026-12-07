# ============================================================================
# 315. 计算右侧小于当前元素的个数 - 方法二：离散化 + 线段树
#
# 【题目描述】
# 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
#
# 示例 1：
#
# 输入：nums = [5,2,6,1]
# 输出：[2,1,1,0]
# 解释：
# 5 的右侧有 2 个更小的元素 (2 和 1)
# 2 的右侧仅有 1 个更小的元素 (1)
# 6 的右侧有 1 个更小的元素 (1)
# 1 的右侧有 0 个更小的元素
#
# 示例 2：
#
# 输入：nums = [-1]
# 输出：[0]
#
# 示例 3：
#
# 输入：nums = [-1,-1]
# 输出：[0,0]
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - -10^4 <= nums[i] <= 10^4
#
# 【算法思路】
# 与方法一相同，先将原数组去重并排序得到 1..k 的离散化值域映射。
# 在值域 [1, k] 上建立一棵线段树维护各排名出现频次之和。从右向左逆序遍历 nums，设当前元素排名为 x：
# 查询区间 [1, x - 1] 的节点频次和即为右侧严格小于 nums[i] 的元素数量，同时将排名 x 处的计数加 1（tree.modify(1, x, 1)）。
#
# 【图示推演】
# 示例：nums = [5, 2, 6, 1]，离散化值域 [1, 4]
# i=3 (1->1): 改位置1为1, 查[1,0]=0 -> ans[3]=0
# i=2 (6->4): 改位置4为1, 查[1,3]=1 -> ans[2]=1
# i=1 (2->2): 改位置2为1, 查[1,1]=1 -> ans[1]=1
# i=0 (5->3): 改位置3为1, 查[1,2]=2 -> ans[0]=2
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，离散化排序与 n 次线段树单点加 1、区间求和均为 O(n log n)。
# - 空间复杂度：O(n)，4n 大小的线段树及离散化结构占线性空间。
# ============================================================================

class Node:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTree:
    def __init__(self, n):
        self.tr = [Node() for _ in range(n << 2)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        # 单点累加频次并向上维护节点和
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v += v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def query(self, u, l, r):
        # 区间完全命中则直接返回，否则拆分为左右子树查询
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v += self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v


class Solution:
    def countSmaller(self, nums: list[int]) -> list[int]:
        s = sorted(set(nums))
        m = {v: i for i, v in enumerate(s, 1)}
        tree = SegmentTree(len(s))
        ans = []
        # 倒序先查严格小于当前排名的数量，再将当前排名计数加 1
        for v in nums[::-1]:
            x = m[v]
            ans.append(tree.query(1, 1, x - 1))
            tree.modify(1, x, 1)
        return ans[::-1]
