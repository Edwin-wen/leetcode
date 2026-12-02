# ============================================================================
# 591. 标签验证器 - 方法一：栈模拟
#
# 【算法思路】
# 用栈维护当前尚未闭合的起始标签名，并从左到右扫描字符串 code：
# 1. 若 i > 0 且栈已空，说明存在顶层闭合标签之外的多余内容，直接返回 false；
# 2. 若遇到 <![CDATA[ 则直接跳到首个配对的 ]]> 之后；若遇到 </TAG> 则校验标签名合法（1~9 个大写字母）且与栈顶一致后弹栈；若遇到 <TAG> 则校验合法后入栈。
# 扫描结束时当且仅当栈为空才返回 true。
#
# 【图示推演】
#   code = 「<DIV>This is <![CDATA[<div>]]></DIV>」
#   <DIV> -> 合法, stk=[「DIV」];  普通文本跳过
#   <![CDATA[...]]> -> 查找 ]]> 并整体跳过内部 <div>
#   </DIV> -> 与栈顶「DIV」匹配弹栈 -> 结束时 stk=[] 返回 true
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为代码片段字符串长度。
# ============================================================================

class Solution:
    def isValid(self, code: str) -> bool:
        def check(tag):
            return 1 <= len(tag) <= 9 and all(c.isupper() for c in tag)

        stk = []
        i, n = 0, len(code)
        while i < n:
            # 首字符之后若栈已空，说明顶层标签外还有内容，直接判假
            if i and not stk:
                return False
            # 遇到 CDATA 起始标记，定位 ]]> 并跳转下标跳过其内容
            if code[i : i + 9] == '<![CDATA[':
                i = code.find(']]>', i + 9)
                if i < 0:
                    return False
                i += 2
            # 遇到结束标签时校验名称并确认与栈顶起始标签一致
            elif code[i : i + 2] == '</':
                j = i + 2
                i = code.find('>', j)
                if i < 0:
                    return False
                t = code[j:i]
                if not check(t) or not stk or stk.pop() != t:
                    return False
            elif code[i] == '<':
                j = i + 1
                i = code.find('>', j)
                if i < 0:
                    return False
                t = code[j:i]
                if not check(t):
                    return False
                stk.append(t)
            i += 1
        return not stk
