# ============================================================================
# 1600. 王位继承顺序 - 方法二：显式栈前序遍历
#
# 【算法思路】
# 与方法一相同，王位继承顺序对应多叉树的前序遍历，用哈希表 g 记录子女列表、集合 dead 标记去世成员。
# 当家族树退化为极长的单链时，递归 DFS 可能导致栈溢出。改用显式栈 stk 模拟前序遍历：初始将国王压栈，每次弹出栈顶 x，若 x 未去世则加入答案。
# 随后将 x 的子女列表按逆序压入栈中，保证最年长的孩子位于栈顶并优先被弹出访问。
#
# 【图示推演】
# 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，Alice 已去世：
#   初始栈: [king]
#   弹出 king -> 输出 king，逆序压入 Bob, Alice -> 栈: [Bob, Alice]
#   弹出 Alice -> 已去世跳过，压入 Jack -> 栈: [Bob, Jack]
#   弹出 Jack -> 输出 Jack -> 栈: [Bob]
#   弹出 Bob -> 输出 Bob -> 栈空，结果: [「king」, 「Jack」, 「Bob」]。
#
# 【复杂度分析】
# 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，n 为家族总人数。
# 空间复杂度：O(n)，用于存储树结构、死亡集合及显式遍历栈。
# ============================================================================

class ThroneInheritance:

    def __init__(self, kingName: str):
        self.king = kingName
        self.dead = set()
        self.g = defaultdict(list)

    def birth(self, parentName: str, childName: str) -> None:
        self.g[parentName].append(childName)

    def death(self, name: str) -> None:
        self.dead.add(name)

    def getInheritanceOrder(self) -> list[str]:
        ans = []
        # 显式栈初始化为国王
        stk = [self.king]
        while stk:
            x = stk.pop()
            # 弹出节点未去世则写入结果
            if x not in self.dead:
                ans.append(x)
            # 逆序压入子女列表以保证按出生顺序弹出
            for y in reversed(self.g[x]):
                stk.append(y)
        return ans


# Your ThroneInheritance object will be instantiated and called as such:
# obj = ThroneInheritance(kingName)
# obj.birth(parentName,childName)
# obj.death(name)
# param_3 = obj.getInheritanceOrder()
