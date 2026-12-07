# ============================================================================
# 316. 去除重复字母 - 方法二：单调栈 + 剩余频次计数
#
# 【题目描述】
# 给你一个字符串 s ，请你去除字符串中重复的字母，使得每个字母只出现一次。必须保留未删除字母的相对顺序。需保证 返回结果的字典序最小（要求不能打乱其他字符的相对位置）。
#
# 示例 1：
#
# 输入：s = "bcabc"
# 输出："abc"
#
# 示例 2：
#
# 输入：s = "cbacdcbc"
# 输出："acdb"
#
# 提示：
#
# - 1 <= s.length <= 10^4
#
# - s 由小写英文字母组成
#
# 注意：该题与 1081 https://leetcode.cn/problems/smallest-subsequence-of-distinct-characters 相同
#
# 【算法思路】
# 与方法一相同的单调栈贪心策略，区别在于判断「栈顶字符后面是否还会出现」的方式不同：
# 方法一记录每个字符的最后下标 last[c]，方法二则先统计每个字符在串中的总出现次数 count[c]。
# 在扫描过程中每经过一个字符 c 就将其剩余次数 count[c] 减 1；若 c 尚未在栈中，则只要栈顶字符 top > c 且其剩余可用次数 count[top] > 0，就弹出 top 并取消入栈标记，随后将 c 压栈。
#
# 【图示推演】
# 示例：s = 「bcabc」, 初始计数 count = {'a':1, 'b':2, 'c':2}
# 读 'b': count['b']=1 -> 栈=['b']
# 读 'c': count['c']=1 -> 栈=['b','c']
# 读 'a': count['a']=0 -> 'c'>'a'且count['c']=1>0 弹'c'; 'b'>'a'且count['b']=1>0 弹'b' -> 栈=['a']
# 读 'b','c' -> 栈=['a','b','c'] -> 返回 「abc」
#
# 【复杂度分析】
# - 时间复杂度：O(n)，预处理频次与单调栈扫描均线性完成。
# - 空间复杂度：O(|Σ|)，计数数组、栈与入栈标记均为字符集大小。
# ============================================================================

class Solution:
    def removeDuplicateLetters(self, s: str) -> str:
        count, in_stack = [0] * 128, [False] * 128
        stack = []
        for c in s:
            # 预先统计各字符频次
            count[ord(c)] += 1
        for c in s:
            # 每访问一个字符就扣减其剩余出现次数
            count[ord(c)] -= 1
            if in_stack[ord(c)]:
                continue
            # 栈顶字符更大且剩余次数大于 0 时弹出，否则终止弹栈并压入当前字符
            while len(stack) and stack[-1] > c:
                peek = stack[-1]
                if count[ord(peek)] < 1:
                    break
                in_stack[ord(peek)] = False
                stack.pop()
            stack.append(c)
            in_stack[ord(c)] = True
        return ''.join(stack)
