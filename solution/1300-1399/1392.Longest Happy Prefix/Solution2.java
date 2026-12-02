// clang-format off
// ============================================================================
// 1392. 最长快乐前缀 - 方法二：KMP 算法
// 【算法思路】
// KMP 算法的 next 数组天然记录每个位置之前子串的「最长相等真前后缀」长度。
// 在原串 s 末尾追加哨兵字符 '#' 构成长度 n + 1 的新串，按 KMP 失配回退规则线性构建 next 数组；最终 next[n]（即末位 next 值）就是原串 s 的最长快乐前缀长度。
// 【图示推演】
// 以 s = 「ababab」 追加 '#' -> 「ababab#」 为例：
// 下标 i : 0  1  2  3  4  5  6
// 字符   : a  b  a  b  a  b  #
// next[i]:-1  0  0  1  2  3  4
// 末位 next[6] = 4 -> 返回 s[0..4) = 「abab」
// 【复杂度分析】
// 时间复杂度：O(n)，指针 i 与 j 总移动次数为线性；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String longestPrefix(String s) {
        // 末尾追加哨兵 '#' 以便直接读取原串整体的 next 值
        s += "#";
        int n = s.length();
        int[] next = new int[n];
        next[0] = -1;
        for (int i = 2, j = 0; i < n;) {
            if (s.charAt(i - 1) == s.charAt(j)) {
                // 当前字符匹配，最长相等前后缀长度加 1
                next[i++] = ++j;
            } else if (j > 0) {
                // 失配且 j > 0 时按 next 数组回退
                j = next[j];
            } else {
                next[i++] = 0;
            }
        }
        // 末位 next[n-1] 即为最长快乐前缀长度
        return s.substring(0, next[n - 1]);
    }
}
