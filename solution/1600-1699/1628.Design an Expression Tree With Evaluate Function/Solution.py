# ============================================================================
# 1628. 设计带解析函数的表达式树 - 方法一：栈建树 + 递归求值
# 【算法思路】
# 后缀表达式中运算符总紧跟在两个操作数之后，因此顺序扫描 postfix 并维护一个节点栈：遇到数字直接构造叶节点入栈；遇到运算符（+、-、*、/）则依次弹出右子节点和左子节点，挂到新运算符节点下后再压栈，最终栈顶即为整棵表达式树的根节点。
# 求值函数 evaluate() 递归计算：若为数字叶节点直接转为整数返回，否则先递归计算左右子树的值，再按当前运算符执行对应四则运算。
# 【图示推演】
# 以 postfix = [「3」,「4」,「+」,「2」,「*」,「7」,「/」] 为例：
# 入栈 3, 4 -> 遇 '+' 弹出 4(右), 3(左) 构造 (3+4) 入栈
# 入栈 2 -> 遇 '*' 构造 ((3+4)*2) 入栈；入栈 7 -> 遇 '/' 构造 (((3+4)*2)/7)
# evaluate() 自底向上求值：3+4=7 -> 7*2=14 -> 14/7=2
# 【复杂度分析】
# 时间复杂度：O(n)，建树与求值均对每个节点访问一次。
# 空间复杂度：O(n)，栈与表达式树共存储 n 个节点。
# ============================================================================

import abc
from abc import ABC, abstractmethod

"""
This is the interface for the expression tree Node.
You should not remove it, and you can define some classes to implement it.
"""


class Node(ABC):
    @abstractmethod
    # define your fields here
    def evaluate(self) -> int:
        pass


class MyNode(Node):
    def __init__(self, val):
        self.val = val
        self.left = None
        self.right = None

    def evaluate(self) -> int:
        x = self.val
        # 数字叶节点直接转整数返回，运算符节点递归求值
        if x.isdigit():
            return int(x)

        left, right = self.left.evaluate(), self.right.evaluate()
        if x == '+':
            return left + right
        if x == '-':
            return left - right
        if x == '*':
            return left * right
        if x == '/':
            return left // right


"""
This is the TreeBuilder class.
You can treat it as the driver code that takes the postinfix input
and returns the expression tree represnting it as a Node.
"""


class TreeBuilder(object):
    def buildTree(self, postfix: list[str]) -> 'Node':
        stk = []
        for s in postfix:
            node = MyNode(s)
            if not s.isdigit():
                # 后缀表达式遇运算符先弹出右孩子、再弹出左孩子
                node.right = stk.pop()
                node.left = stk.pop()
            stk.append(node)
        # 栈底唯一节点即为表达式树根
        return stk[-1]


"""
Your TreeBuilder object will be instantiated and called as such:
obj = TreeBuilder();
expTree = obj.buildTree(postfix);
ans = expTree.evaluate();
"""
