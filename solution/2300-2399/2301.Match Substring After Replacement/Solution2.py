# ============================================================================
# 2301. 替换字符后匹配 - 方法二：数组 + 枚举
#
# 【算法思路】
# 由于字符均为 ASCII 字符（大小写字母与数字），可用 128 x 128 的布尔二维数组 d 替代哈希表，以 O(1) 无散列开销记录 d[old][new] = true。
# 枚举 s 中每个长度为 len(sub) 的子串起点 i，逐位检查 a == b 或 d[b][a] 是否成立，一旦整段匹配即返回 true。
#
# 【图示推演】
# 以 s = 「fool3e7bar」, sub = 「leet」, mappings = [[e,3],[t,7]] 为例：
#   布尔表置 d['e']['3'] = true, d['t']['7'] = true
#   i=3 对齐 「l3e7」 与 「leet」：逐位查表均成立 -> 返回 true。
#
# 【复杂度分析】
# 时间复杂度：O(m * n + |mappings|)，其中 m、n 分别为 s 与 sub 的长度，常数更优。
# 空间复杂度：O(C^2)，其中 C = 128 为 ASCII 字符集大小。
# ============================================================================

class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        d = [[False] * 128 for _ in range(128)]
        for a, b in mappings:
            # 用 128x128 布尔矩阵标记 ASCII 字符替换关系
            d[ord(a)][ord(b)] = True
        for i in range(len(s) - len(sub) + 1):
            # 枚举起点 i，O(1) 查表判断每位是否相等或可替换
            if all(
                a == b or d[ord(b)][ord(a)] for a, b in zip(s[i : i + len(sub)], sub)
            ):
                return True
        return False
