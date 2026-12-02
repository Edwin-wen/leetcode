# ============================================================================
# 1896. 反转表达式值的最少操作次数 - 方法一：双栈表达式求值 + 动态规划
#
# 【算法思路】
# 将每个子表达式表示为二元组 (val, cost)：当前布尔值 val，以及将其反转成 1 - val 所需的最少操作次数 cost。单个数字 '0'/'1' 对应 (0/1, 1)。
# 由于 '&' 与 '|' 优先级相同且左结合、括号优先，使用操作数栈 nums 和运算符栈 ops 解析：遇到 '&'/'|' 时先归约栈顶已有的同级运算符，遇到 ')' 时一直归约到对应的 '('。
# 归约 (v1, c1) op (v2, c2) 时按 op 与 (v1, v2) 分类转移：例如 '&' 下 (1,1) 改任一侧代价 min(c1,c2)；(0,0) 可两侧都改 c1+c2 或改运算符加改一侧 1+min(c1,c2)；一 0 一 1 可改 0 侧或改运算符代价 min(c_zero, 1)。'|' 情况完全对偶。
#
# 【图示推演】
# 示例: expression = 「1&(0|1)」
# 解析 '1' -> nums=[(1,1)], 遇 '&' -> ops=['&'], 遇 '(' -> ops=['&','(']
# 括号内 (0,1) | (1,1): 一0一1且为'|' -> val=1, cost=min(c2=1, 1)=1 -> nums=[(1,1),(1,1)]
# 归约 '&': (1,1) & (1,1) -> val=1, cost=min(1,1)=1 -> 最终返回 1
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个字符入栈和出栈各最多一次，n 为表达式长度。
# - 空间复杂度：O(n)，操作数栈与运算符栈的空间开销。
# ============================================================================

class Solution:
    def minOperationsToFlip(self, expression: str) -> int:
        def merge(a, b, op):
            v1, c1 = a
            v2, c2 = b
            # 归约 '&' 运算：分 (1,1)、(0,0)、异号三种情况求最小反转代价
            if op == '&':
                val = v1 & v2
                if v1 == 1 and v2 == 1:
                    cost = min(c1, c2)
                elif v1 == 0 and v2 == 0:
                    cost = min(c1 + c2, 1 + min(c1, c2))
                else:
                    cost = min(c1 if v1 == 0 else c2, 1)
            else:
                # 归约 '|' 运算：与 '&' 转移逻辑完全对偶
                val = v1 | v2
                if v1 == 0 and v2 == 0:
                    cost = min(c1, c2)
                elif v1 == 1 and v2 == 1:
                    cost = min(c1 + c2, 1 + min(c1, c2))
                else:
                    cost = min(c1 if v1 == 1 else c2, 1)
            return val, cost

        nums = []
        ops = []

        def apply():
            b = nums.pop()
            a = nums.pop()
            nums.append(merge(a, b, ops.pop()))

        for c in expression:
            if c == '(':
                ops.append(c)
            elif c in '01':
                nums.append((int(c), 1))
            elif c in '&|':
                # '&' 和 '|' 优先级相同，遇新运算符前先归约栈顶同级运算
                while ops and ops[-1] in '&|':
                    apply()
                ops.append(c)
            else:
                while ops[-1] != '(':
                    apply()
                ops.pop()
        while ops:
            apply()
        return nums[-1][1]
