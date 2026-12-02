// clang-format off
// ============================================================================
// 1898. 可移除字符的最大数目 - 方法一：二分答案 + 双指针子序列检验
//
// 【算法思路】
// 移除的字符越多，p 越难保持为 s 的子序列，因此合法的 k 具有单调性，可在 [0, removable.length] 范围内二分查找最大可行 k。
// 检验函数 check(k) 将 removable 前 k 个下标标记为已删除，然后用双指针 i、j 扫描 s 与 p，跳过已标记下标，判断能否匹配完整个 p。
//
// 【图示推演】
// 示例: s = 「abcacb」, p = 「ab」, removable = [3, 1, 0], [l=0, r=3]
// mid=2: 移除下标 3,1 得 「a_c_cb」, 双指针匹配 「ab」 成功 -> l=2, [2,3]
// mid=3: 移除下标 3,1,0 得 「__c_cb」, 无法匹配 'a' -> r=2, 结束返回 2
//
// 【复杂度分析】
// - 时间复杂度：O((|s| + |p|) * log |removable|)，每次二分检验线性扫描字符串。
// - 空间复杂度：O(|s|)，用于标记已移除字符的布尔数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumRemovals(string s, string p, vector<int>& removable) {
        int m = s.size(), n = p.size();
        int l = 0, r = removable.size();
        bool rem[m];

        auto check = [&](int k) {
            memset(rem, false, sizeof(rem));
            for (int i = 0; i < k; i++) {
                // 标记 removable 前 k 个下标对应的字符为已移除
                rem[removable[i]] = true;
            }
            int i = 0, j = 0;
            while (i < m && j < n) {
                // 双指针跳过已移除字符，贪心匹配子序列 p
                if (!rem[i] && s[i] == p[j]) {
                    ++j;
                }
                ++i;
            }
            return j == n;
        };
        while (l < r) {
            // 取上中位数二分查找最大可移除数目 k
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
