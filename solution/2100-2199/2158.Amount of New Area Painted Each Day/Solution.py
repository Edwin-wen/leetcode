# ============================================================================
# 2158. 每天绘制新区域的数量 - 方法一：线段树
#
# 【题目描述】
# 有一幅细长的画，可以用数轴来表示。 给你一个长度为 n 、下标从 0 开始的二维整数数组 paint ，其中 paint[i] = [start_i, end_i] 表示在第 i 天你需要绘制 start_i 和 end_i 之间的区域。
#
# 多次绘制同一区域会导致不均匀，因此每个区域最多只能绘制 一次 。
#
# 返回一个长度为 n 的整数数组 worklog，其中 worklog[i] 是你在第 i 天绘制的 新 区域的数量。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：paint = [[1,4],[4,7],[5,8]]
# 输出：[3,3,1]
# 解释：
# 在第 0 天，绘制 1 到 4 之间的所有内容。
# 第 0 天绘制的新区域数量为 4 - 1 = 3 。
# 在第 1 天，绘制 4 到 7 之间的所有内容。
# 第 1 天绘制的新区域数量为 7 - 4 = 3 。
# 在第 2 天，绘制 7 到 8 之间的所有内容。
# 5 到 7 之间的所有内容都已在第 1 天绘制完毕。
# 第 2 天绘制的新区域数量为 8 - 7 = 1 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：paint = [[1,4],[5,8],[4,7]]
# 输出：[3,3,1]
# 解释：
# 在第 0 天，绘制 1 到 4 之间的所有内容。
# 第 0 天绘制的新区域数量为 4 - 1 = 3 。
# 第 1 天，绘制 5 到 8 之间的所有内容。
# 第 1 天绘制的新区域数量为 8 - 5 = 3 。
# 在第 2 天，绘制 4 到 5 之间的所有内容。
# 5 到 7 之间的所有内容都已在第 1 天绘制完毕。
# 第 2 天绘制的新区域数量为 5 - 4 = 1 。
#
# 示例 3：
#
# [图示见题面]
#
# 输入：paint = [[1,5],[2,4]]
# 输出：[4,0]
# 解释：
# 在第 0 天，绘制 1 到 5 之间的所有内容。
# 第 0 天绘制的新区域数量为 5 - 1 = 4 。
# 在第 1 天，什么都不画，因为第 0 天已经画了 2 到 4 之间的所有内容。
# 第 1 天绘制的新区域数量为 0 。
#
# 提示：
#
# - 1 <= paint.length <= 10^5
#
# - paint[i].length == 2
#
# - 0 <= start_i < end_i <= 5 * 10^4
#
# 【算法思路】
# 将每天绘制的半开区间 [start, end) 平移映射为闭区间 [start + 1, end]，使用动态开点线段树维护每个区间内已绘制的单位长度总数 v，以及区间全覆盖懒标记 add。
# 对每一天的区间 [l, r]，先查询当前已绘制的长度 v = query(l, r)，当天新绘制区域即为 (r - l + 1) - v，再调用 modify(l, r, 1) 将整段标记为已绘制。
#
# 【图示推演】
# 以 paint = [[1,4], [4,7], [5,8]] 为例（平移为闭区间 [2,4], [5,7], [6,8]）：
#   第0天 [2,4]：query(2,4)=0 -> 新增 3-0=3 -> modify(2,4,1)
#   第1天 [5,7]：query(5,7)=0 -> 新增 3-0=3 -> modify(5,7,1)
#   第2天 [6,8]：query(6,8)=2 ([6,7]已涂) -> 新增 3-2=1 -> modify(6,8,1)
#   返回 worklog = [3, 3, 1]
#
# 【复杂度分析】
# - 时间复杂度：O(n log M)，其中 n 为绘制天数，M <= 10^5 为坐标值域上限，每次查询与修改均为 O(log M)。
# - 空间复杂度：O(n log M)，动态开点线段树按需创建节点。
# ============================================================================

class Node:
    def __init__(self, l, r):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) >> 1
        self.v = 0
        self.add = 0


class SegmentTree:
    def __init__(self):
        self.root = Node(1, 10**5 + 10)

    def modify(self, l, r, v, node=None):
        if l > r:
            return
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            # 节点区间被完全包含时，整段标记为已涂并设置懒标记
            node.v = node.r - node.l + 1
            node.add = v
            return
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, v, node.left)
        if r > node.mid:
            self.modify(l, r, v, node.right)
        self.pushup(node)

    def query(self, l, r, node=None):
        if l > r:
            return 0
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v += self.query(l, r, node.left)
        if r > node.mid:
            v += self.query(l, r, node.right)
        return v

    def pushup(self, node):
        node.v = node.left.v + node.right.v

    def pushdown(self, node):
        if node.left is None:
            node.left = Node(node.l, node.mid)
        if node.right is None:
            node.right = Node(node.mid + 1, node.r)
        # 动态创建左右子节点并在存在懒标记时下推覆盖状态
        if node.add:
            left, right = node.left, node.right
            left.v = left.r - left.l + 1
            right.v = right.r - right.l + 1
            left.add = node.add
            right.add = node.add
            node.add = 0


class Solution:
    def amountPainted(self, paint: list[list[int]]) -> list[int]:
        tree = SegmentTree()
        ans = []
        for i, (start, end) in enumerate(paint):
            l, r = start + 1, end
            v = tree.query(l, r)
            # 计算当天新绘制面积，随后将该区间标记为已绘制
            ans.append(r - l + 1 - v)
            tree.modify(l, r, 1)
        return ans
