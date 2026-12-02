// clang-format off
// ============================================================================
// 1023. 驼峰式匹配 - 方法一：双指针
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