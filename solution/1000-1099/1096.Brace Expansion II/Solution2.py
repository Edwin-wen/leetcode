# ============================================================================
# 1096. 花括号展开 II - 方法二：语法分析
#
# 【题目描述】
# 如果你熟悉 Shell 编程，那么一定了解过花括号展开，它可以用来生成任意字符串。
#
# 花括号展开的表达式可以看作一个由 花括号、逗号 和 小写英文字母 组成的字符串，定义下面几条语法规则：
#
# - 如果只给出单一的元素 x，那么表达式表示的字符串就只有 "x"。R(x) = {x}
#
# - 例如，表达式 "a" 表示字符串 "a"。
#
# - 而表达式 "w" 就表示字符串 "w"。
#
# - 当两个或多个表达式并列，以逗号分隔，我们取这些表达式中元素的并集。R({e_1,e_2,...}) = R(e_1) ∪ R(e_2) ∪ ...
#
# - 例如，表达式 "{a,b,c}" 表示字符串 "a","b","c"。
#
# - 而表达式 "{{a,b},{b,c}}" 也可以表示字符串 "a","b","c"。
#
# - 要是两个或多个表达式相接，中间没有隔开时，我们从这些表达式中各取一个元素依次连接形成字符串。R(e_1 + e_2) = {a + b for (a, b) in R(e_1) × R(e_2)}
#
# - 例如，表达式 "{a,b}{c,d}" 表示字符串 "ac","ad","bc","bd"。
#
# - 表达式之间允许嵌套，单一元素与表达式的连接也是允许的。
#
# - 例如，表达式 "a{b,c,d}" 表示字符串 "ab","ac","ad"。
#
# - 例如，表达式 "a{b,c}{d,e}f{g,h}" 可以表示字符串 "abdfg", "abdfh", "abefg", "abefh", "acdfg", "acdfh", "acefg", "acefh"。
#
# 给出表示基于给定语法规则的表达式 expression，返回它所表示的所有字符串组成的有序列表。
#
# 假如你希望以「集合」的概念了解此题，也可以通过点击 “显示英文描述” 获取详情。
#
# 示例 1：
#
# 输入：expression = "{a,b}{c,{d,e}}"
# 输出：["ac","ad","ae","bc","bd","be"]
#
# 示例 2：
#
# 输入：expression = "{{a,z},a{b,c},{ab,z}}"
# 输出：["a","ab","ac","z"]
# 解释：输出中 不应 出现重复的组合结果。
#
# 提示：
#
# - 1 <= expression.length <= 60
#
# - expression[i] 由 '{'，'}'，',' 或小写英文字母组成
#
# - 给出的表达式 expression 用以表示一组基于题目描述中语法构造的字符串
#
# 【算法思路】
# 为避免方法一重复拼接并扫描后缀的开销，采用递归下降语法分析直接按文法从左到右一次求值：
# expr() 解析由逗号分隔的若干 term 并取并集；term() 解析连续小写字母或花括号子表达式 '{' expr '}' 构成的因子，并与当前集合做笛卡尔积连接。最后将顶层结果排序即可。
#
# 【图示推演】
# expression = 「a{b,c}{d,e}」
#   term() 从左到右读取因子并做笛卡尔积：
#   初始 res = {「」}
#   × 因子「a」      -> {「a」}
#   × 因子「{b,c}」  -> {「ab」, 「ac」}
#   × 因子「{d,e}」  -> {「abd」, 「abe」, 「acd」, 「ace」}
# 排序后返回有序列表。
#
# 【复杂度分析】
# 时间复杂度 O(n^2 * 3^(n/7))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
# ============================================================================

class Solution:
    def braceExpansionII(self, expression: str) -> list[str]:
        # 解析并集 expr：用 |= 合并以逗号分隔的各个 term
        def expr(i: int):
            res, i = term(i)
            while i < len(expression) and expression[i] == ',':
                other, i = term(i + 1)
                res |= other
            return res, i

        # 解析连接 term：依次读取花括号子表达式或连续小写字母段
        def term(i: int):
            res = {''}
            while i < len(expression) and expression[i] not in ',}':
                if expression[i] == '{':
                    cur, i = expr(i + 1)
                    i += 1
                else:
                    j = i + 1
                    while j < len(expression) and expression[j].islower():
                        j += 1
                    cur = {expression[i:j]}
                    i = j
                # 通过集合推导式计算当前结果集与因子集合的笛卡尔积
                res = {a + b for a in res for b in cur}
            return res, i

        ans, _ = expr(0)
        return sorted(ans)
