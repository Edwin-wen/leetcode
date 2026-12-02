# ============================================================================
# 756. 金字塔转换矩阵 - 方法一：记忆化搜索
# 【算法思路】
# 将 allowed 中的所有三元组预处理为映射关系：任意相邻两块 (a, b) 对应其上方可放置的候选字符集合。从底层 bottom 开始自底向上递归构建上一层，当当前层长度缩减至 1 时说明成功到达金字塔顶，返回 true。
# 由于不同构建路径可能生成相同的中间层字符串或中间构造状态，使用记忆化哈希表缓存已搜索过的状态结果，避免重复递归同一子问题。
# 【图示推演】
# 以 bottom = 「BCD」, allowed = [「BCC」, 「CDE」, 「CEA」, 「FFF」] 为例：
#   底层 「BCD」：相邻对 (B,C)->{C}, (C,D)->{E}，生成下一层 「CE」
#   二层 「CE」 ：相邻对 (C,E)->{A}，生成顶层 「A」
#   顶层 「A」 长度为 1，递归返回 true。
# 【复杂度分析】
# 时间复杂度：O(A^n)，其中 A <= 7 为字符集大小，n 为 bottom 长度（n <= 6），记忆化剪枝后实际状态远少于上界。
# 空间复杂度：O(A^n)，用于存储记忆化缓存与递归调用栈。
#
# 【语言实现说明】
# 使用哈希表 defaultdict(list) 存储候选字符列表，借助 itertools.product 一次性生成上一层所有可能字符串，并用 @cache 对整层字符串 s 进行记忆化。
# ============================================================================

class Solution:
    def pyramidTransition(self, bottom: str, allowed: list[str]) -> bool:
        # 对整层字符串 s 做记忆化，避免重复搜索相同层
        @cache
        def dfs(s: str) -> bool:
            if len(s) == 1:
                return True
            t = []
            # 收集当前层每对相邻字符对应的候选顶部字符列表
            for a, b in pairwise(s):
                cs = d[a, b]
                if not cs:
                    return False
                t.append(cs)
            # 通过笛卡尔积枚举所有合法的上一层字符串并递归
            return any(dfs("".join(nxt)) for nxt in product(*t))

        d = defaultdict(list)
        for a, b, c in allowed:
            d[a, b].append(c)
        return dfs(bottom)
