# ============================================================================
# 1096. 花括号展开 II - 方法二：语法分析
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
