// clang-format off
// ============================================================================
// 1153. 字符串转化 - 方法一：哈希表
// 【题目描述】
// 给出两个长度相同的字符串 str1 和 str2。请你帮忙判断字符串 str1 能不能在 零次 或 多次 转化 后变成字符串 str2。
//
// 每一次转化时，你可以将 str1 中出现的 所有 相同字母变成其他 任何 小写英文字母。
//
// 只有在字符串 str1 能够通过上述方式顺利转化为字符串 str2 时才能返回 true 。
//
// 示例 1：
//
// 输入：str1 = "aabcc", str2 = "ccdee"
// 输出：true
// 解释：将 'c' 变成 'e'，然后把 'b' 变成 'd'，接着再把 'a' 变成 'c'。注意，转化的顺序也很重要。
//
// 示例 2：
//
// 输入：str1 = "leetcode", str2 = "codeleet"
// 输出：false
// 解释：我们没有办法能够把 str1 转化为 str2。
//
// 提示：
//
// - 1 <= str1.length == str2.length <= 10^4
//
// - str1 和 str2 中都只会出现小写英文字母
//
// 【算法思路】
// 每次操作将某字符的全部出现替换为另一字符，因此 str1 到 str2 必须是单值映射（同一字符不能映射到两个不同目标字符）。
// 若 str1 == str2 直接返回 true；否则若 str2 用满了全部 26 个小写字母，则没有空闲字符作为临时中转桶，无法打破字符替换环，必然返回 false。
// 【图示推演】
// 例 1：str1 = 「aabcc」, str2 = 「ccdee」
//   映射关系：a->c, b->d, c->e（无冲突），且 str2 仅用 3 种字母 < 26
//   按逆拓扑序 c->e, b->d, a->c 即可完成转化 -> true。
// 例 2：str1 = 「ab...z」, str2 = 「bc...a」
//   str2 用满 26 个字母，无空闲字符打破环 -> false。
// 【复杂度分析】
// 时间复杂度：O(n)，线性扫描字符串校验映射；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Solution {
    public boolean canConvert(String str1, String str2) {
        // 两字符串相等则直接返回 true
        if (str1.equals(str2)) {
            return true;
        }
        int m = 0;
        int[] cnt = new int[26];
        int n = str1.length();
        for (int i = 0; i < n; ++i) {
            if (++cnt[str2.charAt(i) - 'a'] == 1) {
                ++m;
            }
        }
        // str2 用满 26 种字母时无法借助空闲字符破环
        if (m == 26) {
            return false;
        }
        int[] d = new int[26];
        for (int i = 0; i < n; ++i) {
            int a = str1.charAt(i) - 'a';
            int b = str2.charAt(i) - 'a';
            // 用数组记录单值映射，冲突则返回 false
            if (d[a] == 0) {
                d[a] = b + 1;
            } else if (d[a] != b + 1) {
                return false;
            }
        }
        return true;
    }
}