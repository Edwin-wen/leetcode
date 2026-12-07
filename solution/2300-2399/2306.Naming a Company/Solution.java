// clang-format off
// ============================================================================
// 2306. 公司命名 - 方法一：枚举计数
// 【题目描述】
// 给你一个字符串数组 ideas 表示在公司命名过程中使用的名字列表。公司命名流程如下：
//
// - 从 ideas 中选择 2 个 不同 名字，称为 idea_A 和 idea_B 。
//
// - 交换 idea_A 和 idea_B 的首字母。
//
// - 如果得到的两个新名字 都 不在 ideas 中，那么 idea_A idea_B（串联 idea_A 和 idea_B ，中间用一个空格分隔）是一个有效的公司名字。
//
// - 否则，不是一个有效的名字。
//
// 返回 不同 且有效的公司名字的数目。
//
// 示例 1：
//
// 输入：ideas = ["coffee","donuts","time","toffee"]
// 输出：6
// 解释：下面列出一些有效的选择方案：
// - ("coffee", "donuts")：对应的公司名字是 "doffee conuts" 。
// - ("donuts", "coffee")：对应的公司名字是 "conuts doffee" 。
// - ("donuts", "time")：对应的公司名字是 "tonuts dime" 。
// - ("donuts", "toffee")：对应的公司名字是 "tonuts doffee" 。
// - ("time", "donuts")：对应的公司名字是 "dime tonuts" 。
// - ("toffee", "donuts")：对应的公司名字是 "doffee tonuts" 。
// 因此，总共有 6 个不同的公司名字。
//
// 下面列出一些无效的选择方案：
// - ("coffee", "time")：在原数组中存在交换后形成的名字 "toffee" 。
// - ("time", "toffee")：在原数组中存在交换后形成的两个名字。
// - ("coffee", "toffee")：在原数组中存在交换后形成的两个名字。
//
// 示例 2：
//
// 输入：ideas = ["lack","back"]
// 输出：0
// 解释：不存在有效的选择方案。因此，返回 0 。
//
// 提示：
//
// - 2 <= ideas.length <= 5 * 10^4
//
// - 1 <= ideas[i].length <= 10
//
// - ideas[i] 由小写英文字母组成
//
// - ideas 中的所有字符串 互不相同
//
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
    public long distinctNames(String[] ideas) {
        // 用哈希集合 s 存储所有原始名字以便 O(1) 查询
        Set<String> s = new HashSet<>();
        for (String v : ideas) {
            s.add(v);
        }
        int[][] f = new int[26][26];
        for (String v : ideas) {
            char[] t = v.toCharArray();
            int i = t[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                t[0] = (char) (j + 'a');
                if (!s.contains(String.valueOf(t))) {
                    // 统计原首字母 i 替换为 j 后不在 s 中的名字数
                    ++f[i][j];
                }
            }
        }
        long ans = 0;
        for (String v : ideas) {
            char[] t = v.toCharArray();
            int i = t[0] - 'a';
            for (int j = 0; j < 26; ++j) {
                t[0] = (char) (j + 'a');
                if (!s.contains(String.valueOf(t))) {
                    // 若替换后合法，则累加可配对的 f[j][i] 到答案
                    ans += f[j][i];
                }
            }
        }
        return ans;
    }
}