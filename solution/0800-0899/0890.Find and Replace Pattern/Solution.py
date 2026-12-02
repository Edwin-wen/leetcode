# ============================================================================
# 890. 查找和替换模式 - 方法一：哈希表
#
# 【算法思路】
# 判断单词 word 与模式串 pattern 是否匹配，等价于判断两者之间是否存在字母到字母的双射（一一对应，不能多对一或一对多）。
# 对每个候选单词同步扫描 word 与 pattern，分别用两张映射表 m1、m2 记录双方字符上次出现的下标位置编号。
# 若当前位置 word[i] 与 pattern[i] 此前记录的映射编号不相等，说明违反双射关系，直接判为不匹配；否则同步更新两者的最新位置编号。
#
# 【图示推演】
# 以 pattern = 「abb」 为例检验 word = 「mee」 与 「ccc」：
# 1) word = 「mee」, pattern = 「abb」:
#    i=0: m1['m']=0 == m2['a']=0 -> 更新 m1['m']=1, m2['a']=1
#    i=1: m1['e']=0 == m2['b']=0 -> 更新 m1['e']=2, m2['b']=2
#    i=2: m1['e']=2 == m2['b']=2 -> 更新 m1['e']=3, m2['b']=3  ==> 匹配成功
# 2) word = 「ccc」, pattern = 「abb」:
#    i=0: m1['c']=0 == m2['a']=0 -> 更新 m1['c']=1, m2['a']=1
#    i=1: m1['c']=1 != m2['b']=0 -> 冲突（'c' 既对应 'a' 又对应 'b'） ==> 匹配失败
#
# 【复杂度分析】
# 时间复杂度 O(nk)，空间复杂度 O(k)（若使用定长 ASCII 数组则辅助空间为 O(|Σ|) = O(128)），其中 n 为 words 长度、k 为单词长度。
# ============================================================================

class Solution:
    def findAndReplacePattern(self, words: list[str], pattern: str) -> list[str]:
        def match(s, t):
            # m1、m2 初始化为 128 长度数组，记录字符最近一次出现的 1-based 下标
            m1, m2 = [0] * 128, [0] * 128
            for i, (a, b) in enumerate(zip(s, t), 1):
                # 两字符上次出现的位置编号不等则破坏一一映射
                if m1[ord(a)] != m2[ord(b)]:
                    return False
                # 同步更新当前字符对的出现编号 i
                m1[ord(a)] = m2[ord(b)] = i
            return True

        # 列表推导保留所有匹配模式的单词
        return [word for word in words if match(word, pattern)]
