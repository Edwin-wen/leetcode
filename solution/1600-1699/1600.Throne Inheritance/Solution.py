# ============================================================================
# 1600. 王位继承顺序 - 方法一：多叉树的前序遍历
#
# 【算法思路】
# 题目定义的 Successor 递推规则本质上是家族多叉树的前序遍历：先访问当前节点，再按出生先后顺序依次遍历其所有子女子树。
# 死亡操作不会改变家族树的结构，只需在输出继承顺序时跳过已去世成员。因此用哈希表 g 按出生顺序存储每个人的子女列表，用哈希集合 dead 记录去世成员。
# birth 和 death 操作均为 O(1)；调用 getInheritanceOrder 时从国王 king 出发做一次递归前序 DFS，将所有不在 dead 中的节点依次加入答案。
#
# 【图示推演】
# 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，且 Alice 已去世：
#        king
#       ╱    ╲
#    Alice*   Bob
#     │
#    Jack
#   前序遍历顺序: king -> Alice(跳过) -> Jack -> Bob
#   返回继承顺序: [「king」, 「Jack」, 「Bob」]。
#
# 【复杂度分析】
# 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，其中 n 为家族总人数。
# 空间复杂度：O(n)，用于存储邻接表 g、死亡集合 dead 以及递归调用栈。
# ============================================================================

class ThroneInheritance:

    def __init__(self, kingName: str):
        self.king = kingName
        self.dead = set()
        self.g = defaultdict(list)

    def birth(self, parentName: str, childName: str) -> None:
        # 按出生顺序将孩子加入父节点列表
        self.g[parentName].append(childName)

    def death(self, name: str) -> None:
        # 将去世成员加入集合 dead
        self.dead.add(name)

    def getInheritanceOrder(self) -> list[str]:
        def dfs(x: str):
            # 若 x 仍在世则加入答案列表
            x not in self.dead and ans.append(x)
            # 按出生顺序递归遍历子女
            for y in self.g[x]:
                dfs(y)

        ans = []
        dfs(self.king)
        return ans


# Your ThroneInheritance object will be instantiated and called as such:
# obj = ThroneInheritance(kingName)
# obj.birth(parentName,childName)
# obj.death(name)
# param_3 = obj.getInheritanceOrder()
