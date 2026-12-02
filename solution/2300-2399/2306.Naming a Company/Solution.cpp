// clang-format off
// ============================================================================
// 2306. 公司命名 - 方法一：枚举计数
// 【算法思路】
// 将所有名字存入哈希集合 s 以便 O(1) 判重，并用二维数组 f[i][j] 统计「原首字母为 i、替换为 j 后不在 s 中」的名字个数。
// 第一遍遍历所有名字并枚举 26 个目标首字母，填充计数表 f[i][j]。
// 第二遍再次遍历所有名字，若原首字母为 i 的名字替换为 j 后不在 s 中，则它可与所有 f[j][i] 个名字合法互换首字母，累加 f[j][i] 即得答案。
// 【图示推演】
// ideas = [「coffee」, 「donuts」, 「time」, 「toffee」]
// 「coffee」(c): 换 d->「doffee」不在s -> f[c][d]+=1; 换 t->「toffee」在s(跳过)
// 「donuts」(d): 换 c->「conuts」不在s -> f[d][c]+=1; 换 t->「tonuts」不在s -> f[d][t]+=1
// 「time」(t)  : 换 d->「dime」不在s -> f[t][d]+=1
// 「toffee」(t): 换 d->「doffee」不在s -> f[t][d]+=1
// 配对累加: (c,d)双向=2, (d,t)双向=4 => 总计 6 种有效公司名
// 【复杂度分析】
// 时间复杂度：O(n * m * |Σ|)，n 为字符串数，m 为最大长度，|Σ|=26。
// 空间复杂度：O(n * m + |Σ|^2)，哈希集合存储所有字符串，计数表占 26*26。
// ============================================================================
// clang-format on

class Solution {
public:
    long long distinctNames(vector<string>& ideas) {
        // 将所有原名字存入哈希集合以便快速判重
        unordered_set<string> s(ideas.begin(), ideas.end());
        int f[26][26]{};
        for (auto v : ideas) {
            int i = v[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                v[0] = j + 'a';
                if (!s.count(v)) {
                    // 统计原首字母 i 改为 j 后不在集合中的名字数量
                    ++f[i][j];
                }
            }
        }
        long long ans = 0;
        for (auto& v : ideas) {
            int i = v[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                v[0] = j + 'a';
                if (!s.count(v)) {
                    // 若 i 改 j 合法，则可与 f[j][i] 个 j 改 i 合法的名字配对
                    ans += f[j][i];
                }
            }
        }
        return ans;
    }
};