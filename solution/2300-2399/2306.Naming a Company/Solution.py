# ============================================================================
# 2306. 公司命名 - 方法一：枚举计数
# 【算法思路】
# 将所有名字存入哈希集合 s 以便 O(1) 判重，并用二维数组 f[i][j] 统计「原首字母为 i、替换为 j 后不在 s 中」的名字个数。
# 第一遍遍历所有名字并枚举 26 个目标首字母，填充计数表 f[i][j]。
# 第二遍再次遍历所有名字，若原首字母为 i 的名字替换为 j 后不在 s 中，则它可与所有 f[j][i] 个名字合法互换首字母，累加 f[j][i] 即得答案。
# 【图示推演】
# ideas = [「coffee」, 「donuts」, 「time」, 「toffee」]
# 「coffee」(c): 换 d->「doffee」不在s -> f[c][d]+=1; 换 t->「toffee」在s(跳过)
# 「donuts」(d): 换 c->「conuts」不在s -> f[d][c]+=1; 换 t->「tonuts」不在s -> f[d][t]+=1
# 「time」(t)  : 换 d->「dime」不在s -> f[t][d]+=1
# 「toffee」(t): 换 d->「doffee」不在s -> f[t][d]+=1
# 配对累加: (c,d)双向=2, (d,t)双向=4 => 总计 6 种有效公司名
# 【复杂度分析】
# 时间复杂度：O(n * m * |Σ|)，n 为字符串数，m 为最大长度，|Σ|=26。
# 空间复杂度：O(n * m + |Σ|^2)，哈希集合存储所有字符串，计数表占 26*26。
# ============================================================================

class Solution:
    def distinctNames(self, ideas: list[str]) -> int:
        # 将 ideas 转为集合 s 以支持快速成员查询
        s = set(ideas)
        f = [[0] * 26 for _ in range(26)]
        for v in ideas:
            i = ord(v[0]) - ord('a')
            t = list(v)
            for j in range(26):
                t[0] = chr(ord('a') + j)
                if ''.join(t) not in s:
                    # 累加首字母 i 换为 j 后不在集合中的计数 f[i][j]
                    f[i][j] += 1
        ans = 0
        for v in ideas:
            i = ord(v[0]) - ord('a')
            t = list(v)
            for j in range(26):
                t[0] = chr(ord('a') + j)
                if ''.join(t) not in s:
                    # 累加所有能与当前名字双向合法互换首字母的 f[j][i]
                    ans += f[j][i]
        return ans
