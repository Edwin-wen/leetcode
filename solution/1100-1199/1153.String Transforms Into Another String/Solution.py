# ============================================================================
# 1153. 字符串转化 - 方法一：哈希表
# 【算法思路】
# 每次操作将某字符的全部出现替换为另一字符，因此 str1 到 str2 必须是单值映射（同一字符不能映射到两个不同目标字符）。
# 若 str1 == str2 直接返回 true；否则若 str2 用满了全部 26 个小写字母，则没有空闲字符作为临时中转桶，无法打破字符替换环，必然返回 false。
# 【图示推演】
# 例 1：str1 = 「aabcc」, str2 = 「ccdee」
#   映射关系：a->c, b->d, c->e（无冲突），且 str2 仅用 3 种字母 < 26
#   按逆拓扑序 c->e, b->d, a->c 即可完成转化 -> true。
# 例 2：str1 = 「ab...z」, str2 = 「bc...a」
#   str2 用满 26 个字母，无空闲字符打破环 -> false。
# 【复杂度分析】
# 时间复杂度：O(n)，线性扫描字符串校验映射；空间复杂度：O(C)，字符集大小 C = 26。
# ============================================================================

class Solution:
    def canConvert(self, str1: str, str2: str) -> bool:
        if str1 == str2:
            return True
        # str2 包含全部 26 个字母时无空闲字符中转
        if len(set(str2)) == 26:
            return False
        d = {}
        for a, b in zip(str1, str2):
            # 校验 str1 到 str2 是否满足一对一/多对一的函数映射
            if a not in d:
                d[a] = b
            elif d[a] != b:
                return False
        return True
