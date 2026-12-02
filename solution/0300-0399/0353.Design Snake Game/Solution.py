# ============================================================================
# 353. 贪吃蛇 - 方法一：双端队列 + 哈希集合模拟
#
# 【算法思路】
# 用双端队列 q 按顺序存放蛇身占据的网格坐标（队头为蛇头、队尾为蛇尾），并用哈希集合 vis 同步记录蛇身坐标以支持 O(1) 碰撞检测。
# 每次 move(direction) 计算蛇头的新坐标 (x, y)：
# 1）若新坐标越界，直接游戏结束返回 -1；
# 2）若当前食物存在且新坐标恰好命中 food[idx]，则得分与食物下标加 1，蛇尾不动（蛇身变长）；否则必须先弹出队尾蛇尾并从 vis 中移除——注意必须先移尾再判撞身，才能允许蛇头紧贴着旧蛇尾原本的位置移动；
# 3）若新坐标仍在 vis 中，说明咬到自身返回 -1；否则将新蛇头压入队首并加入 vis，返回当前得分。
#
# 【图示推演】
# 以 width=3, height=2, food=[[1,2],[0,1]] 为例：
#   初始: q=[(0,0)], score=0
#   R -> (0,1): 无食物 -> 移尾(0,0), 头入(0,1) -> q=[(0,1)], score=0
#   D -> (1,1): 无食物 -> 移尾(0,1), 头入(1,1) -> q=[(1,1)], score=0
#   R -> (1,2): 吃到食物[1,2] -> 留尾, 头入(1,2) -> q=[(1,2),(1,1)], score=1
#   U -> (0,2): 无食物 -> 移尾(1,1), 头入(0,2) -> q=[(0,2),(1,2)], score=1
#
# 【复杂度分析】
# 时间复杂度：每次 move() 为 O(1)（基于双端队列与哈希集合；若数组头部插入则为 O(L)，L 为蛇长）。
# 空间复杂度：O(F)，其中 F 为食物总数，蛇身最长不超过 F + 1。
#
# 【语言实现说明】
# 直接使用二维坐标元组 (x, y) 存入 deque 与 set，省去一维编码转换。
# ============================================================================

class SnakeGame:
    def __init__(self, width: int, height: int, food: list[list[int]]):
        self.m = height
        self.n = width
        self.food = food
        self.score = 0
        self.idx = 0
        self.q = deque([(0, 0)])
        self.vis = {(0, 0)}

    def move(self, direction: str) -> int:
        i, j = self.q[0]
        x, y = i, j
        match direction:
            case "U":
                x -= 1
            case "D":
                x += 1
            case "L":
                y -= 1
            case "R":
                y += 1
        # 检查蛇头是否超出网格边界
        if x < 0 or x >= self.m or y < 0 or y >= self.n:
            return -1
        # 判断是否吃到当前食物：吃到则加分长身，否则弹出蛇尾
        if (
            self.idx < len(self.food)
            and x == self.food[self.idx][0]
            and y == self.food[self.idx][1]
        ):
            self.score += 1
            self.idx += 1
        else:
            # 未吃到食物时先移除队尾及集合中的旧尾坐标
            self.vis.remove(self.q.pop())
        # 检测蛇头是否与蛇身碰撞
        if (x, y) in self.vis:
            return -1
        # 将新蛇头压入双端队列左端并加入集合
        self.q.appendleft((x, y))
        self.vis.add((x, y))
        return self.score


# Your SnakeGame object will be instantiated and called as such:
# obj = SnakeGame(width, height, food)
# param_1 = obj.move(direction)
