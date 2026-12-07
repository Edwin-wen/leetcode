# ============================================================================
# 3749. 计算有效表达式 - 方法一：递归下降解析
#
# 【算法思路】
# 表达式满足递归文法：expr := integer | op(expr,expr)，采用递归下降函数 parse(i) 解析从下标 i 开始的子表达式，
# 返回 (计算结果, 下一个未处理的下标)。
# 若当前字符是数字或负号 '-'，向后扫描完整整数并返回；
# 否则读取到 '(' 之前的操作符 op，跳过 '(' 后递归解析左操作数 val1、跳过 ',' 后递归解析右操作数 val2、跳过 ')'，
# 最后按 add/sub/mul/div 计算结果并返回。
#
# 【图示推演】
# 以 expression = 「mul(4,sub(9,5))」 为例：
# parse(0): 读取 op = 「mul」，跳过 '(' ->
#   ├─ 左参数 parse(4): 解析整数 4，返回 (4, 5)，跳过 ','
#   └─ 右参数 parse(6): 读取 op = 「sub」，递归得 9 和 5 -> 返回 (4, 14)，跳过 ')'
# 计算 4 * 4 = 16 -> 返回 16。
#
# 【复杂度分析】
# 时间复杂度：O(n)，字符串中的每个字符仅被扫描一次。
# 空间复杂度：O(n)，递归调用栈深度最坏为 O(n)。
# ============================================================================

class Solution:
    def evaluateExpression(self, expression: str) -> int:
        def parse(i: int) -> (int, int):
            # 当前为数字或负号时解析整数字面量
            if expression[i].isdigit() or expression[i] == "-":
                j = i
                if expression[j] == "-":
                    j += 1
                while j < len(expression) and expression[j].isdigit():
                    j += 1
                return int(expression[i:j]), j

            j = i
            while expression[j] != "(":
                j += 1
            # 提取操作符并跳过左括号
            op = expression[i:j]
            j += 1
            # 递归解析左右子表达式并跳过分隔符
            val1, j = parse(j)

            j += 1
            val2, j = parse(j)
            j += 1
            res = 0
            # 按操作符计算结果并返回新的游标位置
            match op:
                case "add":
                    res = val1 + val2
                case "sub":
                    res = val1 - val2
                case "mul":
                    res = val1 * val2
                case "div":
                    res = val1 // val2
            return res, j

        return parse(0)[0]
