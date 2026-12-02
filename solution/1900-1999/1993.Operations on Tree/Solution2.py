# ============================================================================
# 1993. 树上的操作 - 方法二：邻接表 + 显式栈迭代
#
# 【算法思路】
# 1. 当树退化为深度达 2000 的长链时，递归 DFS 在部分语言（如 Python 默认递归上限 1000）可能触发栈溢出。
# 2. upgrade 中检查完祖先均未上锁后，改用显式栈 stk 迭代遍历 num 的所有子孙：将 children[num] 入栈，每次弹出节点 x，若已上锁则解锁并置 find = true，再将其子节点压栈。
# 3. 若至少解锁了一个子孙，则给 num 上锁并返回 true。
#
# 【图示推演】
# 显式栈解锁子孙：
#   stk = children[num], find = false
#   while stk 非空: 弹出 x -> 若已锁则解锁且 find = true -> 压入 children[x]
#   若 find 为真，locked[num] = user
#
# 【复杂度分析】
# 时间复杂度：初始化与 upgrade 为 O(n)，lock 与 unlock 为 O(1)。
# 空间复杂度：O(n)，用于存储 locked、children 邻接表及显式栈。
# ============================================================================

class LockingTree:
    def __init__(self, parent: list[int]):
        n = len(parent)
        self.locked = [-1] * n
        self.parent = parent
        self.children = [[] for _ in range(n)]
        for son, fa in enumerate(parent[1:], 1):
            self.children[fa].append(son)

    def lock(self, num: int, user: int) -> bool:
        if self.locked[num] == -1:
            self.locked[num] = user
            return True
        return False

    def unlock(self, num: int, user: int) -> bool:
        if self.locked[num] == user:
            self.locked[num] = -1
            return True
        return False

    def upgrade(self, num: int, user: int) -> bool:
        x = num
        # 沿父节点指针向上检查自身及所有祖先是否均未上锁
        while x != -1:
            if self.locked[x] != -1:
                return False
            x = self.parent[x]

        find = False
        stk = list(self.children[num])
        while stk:
            x = stk.pop()
            # 显式栈迭代遍历子孙，解锁所有已上锁子孙并记录 find
            if self.locked[x] != -1:
                self.locked[x] = -1
                find = True
            for y in self.children[x]:
                stk.append(y)
        if not find:
            return False
        # 满足全部三个条件，给当前节点 num 上锁
        self.locked[num] = user
        return True


# Your LockingTree object will be instantiated and called as such:
# obj = LockingTree(parent)
# param_1 = obj.lock(num,user)
# param_2 = obj.unlock(num,user)
# param_3 = obj.upgrade(num,user)
