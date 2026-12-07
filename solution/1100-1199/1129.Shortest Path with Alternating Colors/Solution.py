# ============================================================================
# 1129. 颜色交替的最短路径 - 方法一：分层 BFS（最短路）
#
# 【题目描述】
# 给定一个整数 n，即有向图中的节点数，其中节点标记为 0 到 n - 1。图中的每条边为红色或者蓝色，并且可能存在自环或平行边。
#
# 给定两个数组 redEdges 和 blueEdges，其中：
#
# - redEdges[i] = [a_i, b_i] 表示图中存在一条从节点 a_i 到节点 b_i 的红色有向边，
#
# - blueEdges[j] = [u_j, v_j] 表示图中存在一条从节点 u_j 到节点 v_j 的蓝色有向边。
#
# 返回长度为 n 的数组 answer，其中 answer[X] 是从节点 0 到节点 X 的红色边和蓝色边交替出现的最短路径的长度。如果不存在这样的路径，那么 answer[x] = -1。
#
# 示例 1：
#
# 输入：n = 3, red_edges = [[0,1],[1,2]], blue_edges = []
# 输出：[0,1,-1]
#
# 示例 2：
#
# 输入：n = 3, red_edges = [[0,1]], blue_edges = [[2,1]]
# 输出：[0,1,-1]
#
# 提示：
#
# - 1 <= n <= 100
#
# - 0 <= redEdges.length, blueEdges.length <= 400
#
# - redEdges[i].length == blueEdges[j].length == 2
#
# - 0 <= a_i, b_i, u_j, v_j < n
#
# 【算法思路】
# 有向图中存在红(0)、蓝(1)两种颜色的边，且可能含自环与平行边，路径要求相邻边颜色交替。
# 由于到达同一节点 u 的最后一条边颜色不同会影响后续可选边，需将状态扩展为二元组 (节点 i, 上一条边颜色 c)。
# 先按颜色分别建立邻接表 g[0] 与 g[1]，然后从起点 (0, 0) 和 (0, 1) 同时出发进行分层 BFS；首次访问节点 i 时的层数 d 即为从 0 到 i 的交替最短路长度。
#
# 【图示推演】
# 示例：n = 3, redEdges = [[0,1],[1,2]], blueEdges = []
# 邻接表：g[0][0]=[1], g[0][1]=[2], g[1]=空
# d=0: 队列=[(0,0),(0,1)] -> ans[0]=0; 翻转颜色扩展:
#      (0,0) 下一边蓝(1): 无边; (0,1) 下一边红(0): (1,0) 入队
# d=1: 队列=[(1,0)] -> ans[1]=1; 翻转颜色为蓝(1), g[1][1] 无边
# 队列为空，未达节点 2 保持 -1 -> 返回 [0, 1, -1]
#
# 【复杂度分析】
# - 时间复杂度：O(n + m)，其中 n 为节点数，m 为红蓝边总数，每个状态 (i, c) 至多入队扩展一次。
# - 空间复杂度：O(n + m)，用于存储双色邻接表、vis 状态表与 BFS 队列。
#
# 【语言实现说明】
# 使用 defaultdict(list) 构建双色邻接表，并用集合 vis 存储已访问的 (节点, 颜色) 元组。
# ============================================================================

class Solution:
    def shortestAlternatingPaths(
        self, n: int, redEdges: list[list[int]], blueEdges: list[list[int]]
    ) -> list[int]:
        # 使用字典邻接表分别存储红色边 g[0] 与蓝色边 g[1]
        g = [defaultdict(list), defaultdict(list)]
        for i, j in redEdges:
            g[0][i].append(j)
        for i, j in blueEdges:
            g[1][i].append(j)
        ans = [-1] * n
        vis = set()
        # 队列初始化为起点 0 的红、蓝两种虚拟到达状态
        q = deque([(0, 0), (0, 1)])
        d = 0
        while q:
            for _ in range(len(q)):
                i, c = q.popleft()
                # 首次出队到达节点 i 时记录当前层数 d
                if ans[i] == -1:
                    ans[i] = d
                vis.add((i, c))
                # 颜色取反后遍历异色邻接点，未访问状态加入队列
                c ^= 1
                for j in g[c][i]:
                    if (j, c) not in vis:
                        q.append((j, c))
            d += 1
        return ans
