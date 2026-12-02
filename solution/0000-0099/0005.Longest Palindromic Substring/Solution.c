// clang-format off
// ============================================================================
// 5. 最长回文子串 - 方法一：动态规划
//
// 【算法思路】
// 设 f[i][j] 表示子串 s[i..j] 是否为回文串。所有长度 <= 1 的子串均为回文，因此可先将表整体初始化为 true（包含 i >= j 的情况）。
// 对于 i < j，当且仅当 s[i] == s[j] 且内层区间 f[i + 1][j - 1] 为 true 时，f[i][j] 为 true。
// 由于状态转移依赖左下方的 f[i + 1][j - 1]，外层需从大到小枚举左端点 i，内层从小到大枚举右端点 j，同时实时记录最长回文子串的起始位置与长度。
//
// 【图示推演】
// 示例：s = 「babad」
// i=3 (a): j=4(d) s[3]!=s[4] -> f[3][4]=F
// i=2 (b): j=3(a) F, j=4(d) F
// i=1 (a): j=3(a) s[1]==s[3] 且 f[2][2]=T -> f[1][3]=T (「aba」, len=3)
// i=0 (b): j=2(b) s[0]==s[2] 且 f[1][1]=T -> f[0][2]=T (「bab」, len=3)
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，需填充二维状态表的上三角部分，n 为字符串长度。
// - 空间复杂度：O(n^2)，用于存储状态数组 f。
// ============================================================================
// clang-format on

char* longestPalindrome(char* s) {
    int n = strlen(s);
    // 二维布尔数组 f[i][j] 表示 s[i..j] 是否回文，初始化为 true 覆盖单字符及空区间
    bool** f = (bool**) malloc(n * sizeof(bool*));
    for (int i = 0; i < n; ++i) {
        f[i] = (bool*) malloc(n * sizeof(bool));
        for (int j = 0; j < n; ++j) {
            f[i][j] = true;
        }
    }
    int k = 0, mx = 1;
    // 倒序枚举左端点 i，确保计算 f[i][j] 时 f[i+1][j-1] 已完成计算
    for (int i = n - 2; ~i; --i) {
        for (int j = i + 1; j < n; ++j) {
            f[i][j] = false;
            // 两端字符相等时，状态继承自内层子串 f[i+1][j-1]
            if (s[i] == s[j]) {
                f[i][j] = f[i + 1][j - 1];
                // 若当前子串回文且长度更优，更新最长起点 k 与长度 mx
                if (f[i][j] && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
    }
    char* res = (char*) malloc((mx + 1) * sizeof(char));
    strncpy(res, s + k, mx);
    res[mx] = '\0';
    for (int i = 0; i < n; ++i) {
        free(f[i]);
    }
    free(f);
    return res;
}
