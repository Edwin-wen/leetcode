# ============================================================================
# 1087. 花括号展开 - 方法一：分段解析 + 回溯展开 + 排序
# 【算法思路】
# 题目保证不存在嵌套花括号，因此整个字符串可依次拆分为若干段：花括号内的逗号分隔选项列表，或花括号外的固定字符段。
# 先通过 convert 递归将字符串解析为选项数组列表 items，再用 dfs 回溯计算各段的笛卡尔积生成所有单词，最后对结果按字典序排序。
# 【图示推演】
# 以 s = 「{a,b}c{d,e}f」 为例：
#   convert 解析分段 -> items = [[a,b], [c], [d,e], [f]]
#   dfs 逐段选字符组合：
#     a -> c -> d -> f (「acdf」), a -> c -> e -> f (「acef」)
#     b -> c -> d -> f (「bcdf」), b -> c -> e -> f (「bcef」)
# 【复杂度分析】
# 时间复杂度：O(k * m log m)，m 为展开后的单词总数，k 为单个单词长度；空间复杂度：O(k * m)。
# ============================================================================

class Solution:
    def expand(self, s: str) -> list[str]:
        def convert(s):
            if not s:
                return
            if s[0] == '{':
                j = s.find('}')
                # 解析花括号内的逗号分隔选项列表，并递归处理后续子串
                items.append(s[1:j].split(','))
                convert(s[j + 1 :])
            else:
                j = s.find('{')
                if j != -1:
                    items.append(s[:j].split(','))
                    convert(s[j:])
                else:
                    items.append(s.split(','))

        def dfs(i, t):
            if i == len(items):
                ans.append(''.join(t))
                return
            for c in items[i]:
                t.append(c)
                # 枚举当前分段的可选字符并递归构造后续分段，随后弹出回溯
                dfs(i + 1, t)
                t.pop()

        items = []
        convert(s)
        ans = []
        dfs(0, [])
        # 按题目要求将所有展开结果按字典序排序
        ans.sort()
        return ans
