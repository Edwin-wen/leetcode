# ============================================================================
# 699. 掉落的方块 - 方法一：动态开点线段树（区间覆盖 + 区间最大值）
#
# 【题目描述】
# 在二维平面上的 x 轴上，放置着一些方块。
#
# 给你一个二维整数数组 positions ，其中 positions[i] = [left_i, sideLength_i] 表示：第 i 个方块边长为 sideLength_i ，其左侧边与 x 轴上坐标点 left_i 对齐。
#
# 每个方块都从一个比目前所有的落地方块更高的高度掉落而下。方块沿 y 轴负方向下落，直到着陆到 另一个正方形的顶边 或者是 x 轴上 。一个方块仅仅是擦过另一个方块的左侧边或右侧边不算着陆。一旦着陆，它就会固定在原地，无法移动。
#
# 在每个方块掉落后，你必须记录目前所有已经落稳的 方块堆叠的最高高度 。
#
# 返回一个整数数组 ans ，其中 ans[i] 表示在第 i 块方块掉落后堆叠的最高高度。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：positions = [[1,2],[2,3],[6,1]]
# 输出：[2,5,5]
# 解释：
# 第 1 个方块掉落后，最高的堆叠由方块 1 组成，堆叠的最高高度为 2 。
# 第 2 个方块掉落后，最高的堆叠由方块 1 和 2 组成，堆叠的最高高度为 5 。
# 第 3 个方块掉落后，最高的堆叠仍然由方块 1 和 2 组成，堆叠的最高高度为 5 。
# 因此，返回 [2, 5, 5] 作为答案。
#
# 示例 2：
#
# 输入：positions = [[100,100],[200,100]]
# 输出：[100,100]
# 解释：
# 第 1 个方块掉落后，最高的堆叠由方块 1 组成，堆叠的最高高度为 100 。
# 第 2 个方块掉落后，最高的堆叠可以由方块 1 组成也可以由方块 2 组成，堆叠的最高高度为 100 。
# 因此，返回 [100, 100] 作为答案。
# 注意，方块 2 擦过方块 1 的右侧边，但不会算作在方块 1 上着陆。
#
# 提示：
#
# - 1 <= positions.length <= 1000
#
# - 1 <= left_i <= 10^8
#
# - 1 <= sideLength_i <= 10^6
#
# 【算法思路】
# 方块 [l, w] 占据水平闭区间 [l, l + w - 1]（注意右端点减 1：题目规定仅擦过侧边不算着陆，因此 [1, 2] 与 [3, 4] 相邻但不重叠）。
# 由于坐标范围可达 10^8 + 10^6（约 10^9），无法直接建立静态线段树数组，因此采用「动态开点线段树 + 懒标记」维护区间最大高度。
# 每当方块 [l, w] 下落时：
# 1) 查询区间 [l, r]（r = l + w - 1）内的当前最高高度，加上自身边长 w 得到该方块落稳后的顶面高度 h；
# 2) 用 h 更新全局最大高度 mx 并记入答案；
# 3) 将区间 [l, r] 整体区间赋值为 h（通过懒标记 add 延迟下传）。
#
# 【图示推演】
# 示例：positions = [[1, 2], [2, 3], [6, 1]]
# 1) 方块 [1, 2] -> 闭区间 [1, 2]：查询 [1, 2]=0 -> h=2 -> 更新 [1, 2]=2, mx=2
# 2) 方块 [2, 3] -> 闭区间 [2, 4]：查询 [2, 4]=2 -> h=2+3=5 -> 更新 [2, 4]=5, mx=5
# 3) 方块 [6, 1] -> 闭区间 [6, 6]：查询 [6, 6]=0 -> h=1 -> 更新 [6, 6]=1, mx=5
# 结果返回：[2, 5, 5]
#
# 【复杂度分析】
# - 时间复杂度：O(n log C)，其中 n 为方块数量，C = 10^9 为值域上界，每次查询与覆盖各需 O(log C) 时间。
# - 空间复杂度：O(n log C)，每次操作至多动态创建 O(log C) 个线段树节点。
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
        self.root = Node(1, int(1e9))

    def modify(self, l, r, v, node=None):
        if l > r:
            return
        if node is None:
            node = self.root
        # 当前节点区间完全在目标区间内，更新高度与懒标记后返回
        if node.l >= l and node.r <= r:
            node.v = v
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
        # 完全命中查询区间时直接返回区间最大高度
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v = max(v, self.query(l, r, node.left))
        if r > node.mid:
            v = max(v, self.query(l, r, node.right))
        return v

    def pushup(self, node):
        node.v = max(node.left.v, node.right.v)

    def pushdown(self, node):
        # 动态开点创建左右孩子并下传区间赋值懒标记
        if node.left is None:
            node.left = Node(node.l, node.mid)
        if node.right is None:
            node.right = Node(node.mid + 1, node.r)
        if node.add:
            node.left.v = node.add
            node.right.v = node.add
            node.left.add = node.add
            node.right.add = node.add
            node.add = 0


class Solution:
    def fallingSquares(self, positions: list[list[int]]) -> list[int]:
        ans = []
        mx = 0
        tree = SegmentTree()
        for l, w in positions:
            # 使用闭区间 [l, l + w - 1] 进行查询与覆盖，排除纯侧边接触
            r = l + w - 1
            h = tree.query(l, r) + w
            mx = max(mx, h)
            ans.append(mx)
            tree.modify(l, r, h)
        return ans
