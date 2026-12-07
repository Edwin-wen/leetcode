// clang-format off
// ============================================================================
// 1023. 驼峰式匹配 - 方法一：双指针
//
// 【题目描述】
// 给你一个字符串数组 queries，和一个表示模式的字符串 pattern，请你返回一个布尔数组 answer 。只有在待查项 queries[i] 与模式串 pattern 匹配时， answer[i] 才为 true，否则为 false。
//
// 如果可以将 小写字母 插入模式串 pattern 得到待查询项 queries[i]，那么待查询项与给定模式串匹配。您可以在模式串中的任何位置插入字符，也可以选择不插入任何字符。
//
// 示例 1：
//
// 输入：queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FB"
// 输出：[true,false,true,true,false]
// 示例：
// "FooBar" 可以这样生成："F" + "oo" + "B" + "ar"。
// "FootBall" 可以这样生成："F" + "oot" + "B" + "all".
// "FrameBuffer" 可以这样生成："F" + "rame" + "B" + "uffer".
//
// 示例 2：
//
// 输入：queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBa"
// 输出：[true,false,true,false,false]
// 解释：
// "FooBar" 可以这样生成："Fo" + "o" + "Ba" + "r".
// "FootBall" 可以这样生成："Fo" + "ot" + "Ba" + "ll".
//
// 示例 3：
//
// 输入：queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBaT"
// 输出：[false,true,false,false,false]
// 解释：
// "FooBarTest" 可以这样生成："Fo" + "o" + "Ba" + "r" + "T" + "est".
//
// 提示：
//
// - 1 <= pattern.length, queries.length <= 100
//
// - 1 <= queries[i].length <= 100
//
// - queries[i] 和 pattern 由英文字母组成
//
// 【算法思路】
// 待查串 s 与模式串 t 匹配，等价于 t 是 s 的子序列，且 s 中未被匹配到的其余字符全为小写字母。
// 使用双指针 i、j 分别扫描 s 和 t：当 s[i] != t[j] 且 s[i] 为小写字母时跳过 s[i]；若无法匹配则返回 false；t 匹配完后检查 s 剩余字符是否全为小写。
//
// 【图示推演】
// 示例：s = 「FooBar」, t = 「FB」
// j=0('F'): s[0]='F' 匹配 -> i=1, j=1
// j=1('B'): 跳过小写 'o','o' -> s[3]='B' 匹配 -> i=4, j=2
// t 遍历完毕，跳过 s 剩余小写 'a','r' -> i==m，返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(nm)，其中 n 为 queries 长度，m 为查询字符串的平均长度。
// - 空间复杂度：O(1)，不计返回值空间，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> ans = new ArrayList<>();
        for (var q : queries) {
            ans.add(check(q, pattern));
        }
        return ans;
    }

    private boolean check(String s, String t) {
        int m = s.length(), n = t.length();
        int i = 0, j = 0;
        for (; j < n; ++i, ++j) {
            // 失配且当前字符为小写时，作为插入字符跳过
            while (i < m && s.charAt(i) != t.charAt(j) && Character.isLowerCase(s.charAt(i))) {
                ++i;
            }
            // s 耗尽或遇到不匹配的大写字母，匹配失败
            if (i == m || s.charAt(i) != t.charAt(j)) {
                return false;
            }
        }
        // 模式串匹配完毕后，检查 s 剩余字符是否全为小写
        while (i < m && Character.isLowerCase(s.charAt(i))) {
            ++i;
        }
        return i == m;
    }
}