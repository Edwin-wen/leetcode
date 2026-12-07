// clang-format off
// ============================================================================
// 2800. 包含三个字符串的最短字符串 - 方法二：枚举 + KMP
//
// 【算法思路】
// 与方法一同样枚举 3! = 6 种排列，但用 KMP 前缀函数优化两个字符串的合并过程。
// 若 s 与 t 互不包含，构造拼接串 p = t + '#' + s + '$' 并计算其 next 数组。
// next[n - 1] 即为 t 的前缀与 s 的后缀的最大重合长度，因此合并结果为 s + t[next[n - 1]..]，单次合并降至线性时间。
//
// 【图示推演】
// 合并 s = 「aaabc」, t = 「bca」:
// 构造 p = 「bca#aaabc$」
// 计算 KMP next 数组 -> 末尾 '$' 前的「bc」匹配前缀「bc」，得 next[n-1] = 2
// 拼接结果: s + t[2:] = 「aaabc」 + 「a」 = 「aaabca」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为三个字符串的长度之和。
// ============================================================================
// clang-format on

class Solution {
public:
    string minimumString(string a, string b, string c) {
        vector<string> s = {a, b, c};
        vector<vector<int>> perm = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 1, 0}, {2, 0, 1}};
        string ans = "";
        for (auto& p : perm) {
            int i = p[0], j = p[1], k = p[2];
            // 按当前排列顺序依次使用 KMP 合并三个字符串
            string t = f(f(s[i], s[j]), s[k]);
            if (ans == "" || t.size() < ans.size() || (t.size() == ans.size() && t < ans)) {
                ans = t;
            }
        }
        return ans;
    }

    string f(string s, string t) {
        if (s.find(t) != string::npos) {
            return s;
        }
        if (t.find(s) != string::npos) {
            return t;
        }
        // 构造 t#s$ 用于 KMP 求解 t 前缀与 s 后缀的最长重合
        string p = t + "#" + s + "$";
        int n = p.size();
        int next[n];
        next[0] = -1;
        next[1] = 0;
        for (int i = 2, j = 0; i < n;) {
            if (p[i - 1] == p[j]) {
                next[i++] = ++j;
            } else if (j > 0) {
                j = next[j];
            } else {
                next[i++] = 0;
            }
        }
        // next[n - 1] 即为最长重合长度，截取 t 的剩余部分拼接
        return s + t.substr(next[n - 1]);
    };
};
