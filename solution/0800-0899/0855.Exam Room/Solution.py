# ============================================================================
# 855. 考场就座 - 方法一：有序集合 + 哈希表
# 【题目描述】
# 在考场里，有 n 个座位排成一行，编号为 0 到 n - 1。
#
# 当学生进入考场后，他必须坐在离最近的人最远的座位上。如果有多个这样的座位，他会坐在编号最小的座位上。(另外，如果考场里没有人，那么学生就坐在 0 号座位上。)
#
# 设计一个模拟所述考场的类。
#
# 实现 ExamRoom 类：
#
# - ExamRoom(int n) 用座位的数量 n 初始化考场对象。
#
# - int seat() 返回下一个学生将会入座的座位编号。
#
# - void leave(int p) 指定坐在座位 p 的学生将离开教室。保证座位 p 上会有一位学生。
#
# 示例 1：
#
# 输入：
# ["ExamRoom", "seat", "seat", "seat", "seat", "leave", "seat"]
# [[10], [], [], [], [], [4], []]
# 输出：
# [null, 0, 9, 4, 2, null, 5]
# 解释：
# ExamRoom examRoom = new ExamRoom(10);
# examRoom.seat(); // 返回 0，房间里没有人，学生坐在 0 号座位。
# examRoom.seat(); // 返回 9，学生最后坐在 9 号座位。
# examRoom.seat(); // 返回 4，学生最后坐在 4 号座位。
# examRoom.seat(); // 返回 2，学生最后坐在 2 号座位。
# examRoom.leave(4);
# examRoom.seat(); // 返回 5，学生最后坐在 5 号座位。
#
# 提示：
#
# - 1 <= n <= 10^9
#
# - 保证有学生正坐在座位 p 上。
#
# - seat 和 leave 最多被调用 10^4 次。
#
# 【算法思路】
# 用区间 (l, r) 表示座位 l 与 r 之间（不含端点）的连续空座位，利用虚拟边界 -1 和 n 统一处理首尾端点的空段，初始插入 (-1, n)。
# 将所有空区间存入有序集合，排序关键字为「入座该区间能得到的最大最近距离」降序、其次「区间左端点 l」升序（距离相同时取编号更小座位）。
# seat() 取出最优区间 (l, r) 计算落座位置 p，删除旧区间并分裂为 (l, p) 与 (p, r)；leave(p) 借助哈希表 left[p]、right[p] 查出左右相邻已坐座位 l、r，删除 (l, p) 和 (p, r) 并合并回 (l, r)。
#
# 【图示推演】
# n = 10, 初始区间集合: {(-1, 10)}
# seat(): 取 (-1, 10) ─> 坐 p=0 ─> 分裂为 (-1, 0), (0, 10) ─> 返回 0
# seat(): 最优 (0, 10) ─> 坐 p=9 ─> 分裂为 (0, 9), (9, 10) ─> 返回 9
# seat(): 最优 (0, 9)  ─> 坐 p=4 ─> 分裂为 (0, 4), (4, 9) ─> 返回 4
# seat(): (0,4) 与 (4,9) 距离均为 2，取左端点更小的 (0,4) ─> 坐 p=2 ─> 返回 2
# leave(4): left[4]=2, right[4]=9 ─> 删 (2,4),(4,9) 合并为 (2,9)
#
# 【复杂度分析】
# 时间复杂度：单次 seat() 与 leave(p) 均为 O(log S)，其中 S 为当前已就座人数。
# 空间复杂度：O(S)，有序集合与哈希表最多存储与学生数同阶的区间。
# ============================================================================

class ExamRoom:
    def __init__(self, n: int):
        def dist(x):
            l, r = x
            # 含虚拟哨兵 -1 或 n 的区间距离为 r-l-1，其余内部区间为 (r-l)//2
            return r - l - 1 if l == -1 or r == n else (r - l) >> 1

        self.n = n
        self.ts = SortedList(key=lambda x: (-dist(x), x[0]))
        self.left = {}
        self.right = {}
        self.add((-1, n))

    def seat(self) -> int:
        # 取出 SortedList 首元素（距离最大且最靠左的区间）确定入座点 p
        s = self.ts[0]
        p = (s[0] + s[1]) >> 1
        if s[0] == -1:
            p = 0
        elif s[1] == self.n:
            p = self.n - 1
        self.delete(s)
        self.add((s[0], p))
        self.add((p, s[1]))
        return p

    def leave(self, p: int) -> None:
        # 查表获得 p 的左右邻居，移除相邻两段并插回合并后的区间
        l, r = self.left[p], self.right[p]
        self.delete((l, p))
        self.delete((p, r))
        self.add((l, r))

    def add(self, s):
        self.ts.add(s)
        self.left[s[1]] = s[0]
        self.right[s[0]] = s[1]

    def delete(self, s):
        self.ts.remove(s)
        self.left.pop(s[1])
        self.right.pop(s[0])


# Your ExamRoom object will be instantiated and called as such:
# obj = ExamRoom(n)
# param_1 = obj.seat()
# obj.leave(p)
