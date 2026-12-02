// clang-format off
// ============================================================================
// 2565. 最少得分子序列 - 方法一：前后缀预处理 + 二分查找
//
// 【算法思路】
// 删除下标范围 [left, right] 内的字符得分为 right - left + 1，因此最优方案等价于删除 t 的一个连续子串，
// 使剩余的 t 前缀与 t 后缀能分别作为 s 的不相交前缀子序列与后缀子序列。
// 预处理两个贪心匹配数组：f[j] 表示匹配 t[0..j] 所需的最左 s 结束下标，g[j] 表示匹配 t[j..n-1] 所需的最右 s 起始下标。
// 由于删除长度 len 具有单调性，二分枚举 len：只要存在起点 k 使 f[k-1] < g[k+len]，说明删去 t[k..k+len-1] 可行。
//
// 【图示推演】
// 以 s = 「abacaba」, t = 「bzaa」 为例（m=7, n=4）：
//   前缀匹配 f: t[0]='b'->1, t[1]='z'->inf -> f = [1, inf, inf, inf]
//   后缀匹配 g: t[3]='a'->6, t[2]='a'->4, t[1]='z'->-1 -> g = [-1, -1, 4, 6]
//   二分 len=1: 取 k=1 删去 t[1]='z'，检查 f[0]=1 < g[2]=4 成立 -> 最小得分 1。
//
// 【复杂度分析】
// 时间复杂度：O(m + n log n)，其中 m、n 为 s、t 长度，前后缀预处理 O(m+n)，二分验证 O(n log n)。
// 空间复杂度：O(n)，数组 f 与 g 各占 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumScore(string s, string t) {
        int m = s.size(), n = t.size();
        vector<int> f(n, 1e6);
        vector<int> g(n, -1);
        for (int i = 0, j = 0; i < m && j < n; ++i) {
            if (s[i] == t[j]) {
                f[j] = i;
                // 贪心从左到右匹配 t 的前缀，记录最左结束下标 f[j]
                ++j;
            }
        }
        for (int i = m - 1, j = n - 1; i >= 0 && j >= 0; --i) {
            if (s[i] == t[j]) {
                g[j] = i;
                // 贪心从右到左匹配 t 的后缀，记录最右起始下标 g[j]
                --j;
            }
        }

        auto check = [&](int len) {
            for (int k = 0; k < n; ++k) {
                int i = k - 1, j = k + len;
                int l = i >= 0 ? f[i] : -1;
                int r = j < n ? g[j] : m + 1;
                if (l < r) {
                    return true;
                // 若前缀最左结束位置严格小于后缀最右起始位置，则删除长度 len 可行
                }
            }
            return false;
        };

        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};