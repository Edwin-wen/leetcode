// clang-format off
// ============================================================================
// 5. 最长回文子串 - 方法二：枚举回文中间点
//
// 【算法思路】
// 回文串关于中心对称，长度为 n 的字符串共有 2n - 1 个中心（单个字符中心 i 对应奇数长度回文，双字符间隙 (i, i + 1) 对应偶数长度回文）。
// 枚举每个位置 i，分别以 (i, i) 和 (i, i + 1) 作为中心向两侧扩展，直到越界或左右字符不再相等，返回扩展得到的最长回文长度 t。
// 若 t 超过当前最大长度 mx，则更新 mx = t，并根据中心位置反推左起点 start = i - ((t - 1) >> 1)。
//
// 【图示推演】
// 示例：s = 「cbbd」
// i=0: f(0,0)=1, f(0,1)=0
// i=1: f(1,1)=1, f(1,2) 向外扩 s[1]==s[2]=='b' -> len=2, start = 1 - (1>>1) = 1 (「bb」)
// i=2: f(2,2)=1, f(2,3)=0 -> 最终返回 「bb」
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，共枚举 O(n) 个中心，每次中心扩展最多耗时 O(n)。
// - 空间复杂度：O(1)，仅使用常数级指针与变量。
// ============================================================================
// clang-format on

class Solution {
    private String s;
    private int n;

    public String longestPalindrome(String s) {
        this.s = s;
        n = s.length();
        int start = 0, mx = 1;
        // 枚举每个下标 i，分别尝试单中心和双中心扩展
        for (int i = 0; i < n; ++i) {
            int a = f(i, i);
            int b = f(i, i + 1);
            int t = Math.max(a, b);
            // 出现更长回文时更新最大长度 mx 与起始索引 start
            if (mx < t) {
                mx = t;
                // 统一通过 (t - 1) >> 1 从中心推算左起点
                start = i - ((t - 1) >> 1);
            }
        }
        return s.substring(start, start + mx);
    }

    private int f(int l, int r) {
        // 当两端字符相等时持续向左右延伸
        while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
            --l;
            ++r;
        }
        return r - l - 1;
    }
}