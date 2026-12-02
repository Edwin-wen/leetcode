# ============================================================================
# 1993. 树上的操作 - 方法一：邻接表 + 递归 DFS
#
# 【算法思路】
# 1. 用数组 locked[i] 记录节点 i 的上锁用户（-1 表示未上锁），并建 children 邻接表存储每个节点的子节点列表。
# 2. lock / unlock 均为 O(1) 单点状态检查与修改。
# 3. upgrade(num, user)：先沿 parent 指针向上检查 num 及所有祖先是否均未上锁；若满足，再从 num 递归 DFS 遍历所有子孙，解锁遇到的所有上锁子孙并标记 find = true；若 find 为真则给 num 上锁并返回 true。
#
# 【图示推演】
# upgrade(num, user) 流程：
#   1) 沿 parent[x] 向上爬至根 -1：任一节点 locked[x] != -1 -> 返回 false
#   2) dfs(num) 遍历全部子孙：发现 locked[y] != -1 则解锁并置 find = true
#   3) 若 find == true，置 locked[num] = user 并返回 true
#
# 【复杂度分析】
# 时间复杂度：初始化与 upgrade 为 O(n)，lock 与 unlock 为 O(1)。
# 空间复杂度：O(n)，用于存储 locked、children 邻接表及递归栈。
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
        def dfs(x: int):
            nonlocal find
            for y in self.children[x]:
                # 递归遍历子孙节点，解锁所有已上锁子孙并记录 find
                if self.locked[y] != -1:
                    self.locked[y] = -1
                    find = True
                dfs(y)

        x = num
        # 沿父节点指针向上检查自身及所有祖先是否均未上锁
        while x != -1:
            if self.locked[x] != -1:
                return False
            x = self.parent[x]

        find = False
        dfs(num)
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
