# ============================================================================
# 736. Lisp 语法解析 - 方法一：递归下降 + 变量作用域栈
#
# 【算法思路】
# 使用全局或闭包游标 i 顺序扫描表达式字符串，并通过哈希表 scope 为每个变量名维护一个值栈，从而自然实现内层 let 覆盖外层、退出作用域后恢复外层值。
# 递归函数 eval() 每次解析一个完整子表达式：
# 1. 若首字符不是 '('，则根据首字符是否为小写字母判断是变量求值（取 scope[var] 栈顶）还是整数解析。
# 2. 若为 '(let ...)'，循环读取变量名 var：若紧跟 ')' 说明已到达末尾求值表达式（单变量名），直接取值；否则绑定 scope[var].push(eval()) 并记入局部列表 vars；当下一项不再以小写字母开头时说明是结尾表达式（整数或括号表达式），调用 eval() 得出返回值。最后把 vars 中所有变量弹栈以撤回本层作用域。
# 3. 若为 '(add e1 e2)' 或 '(mult e1 e2)'，递归求得两个子表达式的值并相加或相乘，最后跳过右括号 ')'。
#
# 【图示推演】
# expression = 「(let x 2 (mult x (let x 3 y 4 (add x y))))」
# 外层 let: scope[x] = [2], 进入内层 (mult x ...)
#   读取第一个参数 x -> 取 scope[x].top = 2
#   内层 let: scope[x] = [2, 3], scope[y] = [4], 计算 (add x y) = 3 + 4 = 7
#   退出内层 let: 弹出 x, y -> scope[x] = [2], scope[y] = []
#   mult 返回 2 * 7 = 14 -> 退出外层 let 弹出 x, 最终返回 14
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为表达式字符串长度（每个字符仅被游标 i 访问常数次）。
# ============================================================================

class Solution:
    def evaluate(self, expression: str) -> int:
        def parseVar():
            nonlocal i
            j = i
            while i < n and expression[i] not in " )":
                i += 1
            return expression[j:i]

        def parseInt():
            nonlocal i
            sign, v = 1, 0
            if expression[i] == "-":
                sign = -1
                i += 1
            while i < n and expression[i].isdigit():
                v = v * 10 + int(expression[i])
                i += 1
            return sign * v

        def eval():
            nonlocal i
            if expression[i] != "(":
                # 无左括号时直接处理变量引用或整型字面量
                return scope[parseVar()][-1] if expression[i].islower() else parseInt()
            i += 1
            if expression[i] == "l":
                i += 4
                vars = []
                while 1:
                    var = parseVar()
                    # 若变量名后立即遇到 「)」，说明该变量即 let 块的最终返回值
                    if expression[i] == ")":
                        ans = scope[var][-1]
                        break
                    vars.append(var)
                    i += 1
                    # 将当前变量赋值压入作用域栈，同时暂存变量名到 vars
                    scope[var].append(eval())
                    i += 1
                    # 遇到非小写字母开头的 token，说明已进入 let 末尾的求值表达式
                    if not expression[i].islower():
                        ans = eval()
                        break
                # 退出 let 作用域后弹出本层绑定的变量，还原外层作用域
                for v in vars:
                    scope[v].pop()
            else:
                add = expression[i] == "a"
                i += 4 if add else 5
                a = eval()
                i += 1
                b = eval()
                ans = a + b if add else a * b
            i += 1
            return ans

        i, n = 0, len(expression)
        scope = defaultdict(list)
        return eval()
