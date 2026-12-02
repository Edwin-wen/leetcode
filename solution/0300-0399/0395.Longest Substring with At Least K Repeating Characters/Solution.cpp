// clang-format off
// ============================================================================
// 395. 至少有 K 个重复字符的最长子串 - 方法一：分治（按低频字符切分）
//
// 【算法思路】
// 对于任意子串 s[l..r]，如果其中存在某个出现过的字符 split，其出现次数严格小于 k，
// 那么任何跨越或包含该字符 split 的子串都必然无法满足「每个字符至少出现 k 次」的要求。
// 因此，以 split 作为天然分隔符，把当前区间 [l, r] 切分成若干个不含 split 的连续极长子段，递归求解各子段取最大值即可。
// 若当前区间内所有出现过的字符频次均 >= k（找不到任何 split），则整个区间 [l, r] 合法，直接返回长度 r - l + 1。
// 由于每深入一层递归至少会彻底剔除一种字母，字符集大小 C <= 26 决定了递归树深度不超过 26 层。
//
// 【图示推演】
// 示例 s = 「ababbc」, k = 2：
//   区间 [0, 5] 「ababbc」：统计得 a:2, b:3, c:1 -> 'c' 频次 1 < 2，选 split = 'c'
//   按 'c' 切分为左段 [0, 4] 「ababb」
//   递归 [0, 4] 「ababb」：统计得 a:2, b:3 -> 均 >= 2，无 split -> 返回长度 5。
//
// 【复杂度分析】
// 时间复杂度：O(n * |Sigma|)，其中 n = s.length，|Sigma| = 26，最多递归 26 层且每层总扫描量为 O(n)；空间复杂度：O(|Sigma|^2)，递归栈深度与每层计数数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestSubstring(string s, int k) {
        function<int(int, int)> dfs = [&](int l, int r) -> int {
            int cnt[26] = {0};
            // 统计子串 s[l..r] 中各小写字母的出现次数
            for (int i = l; i <= r; ++i) {
                cnt[s[i] - 'a']++;
            }
            char split = 0;
            for (int i = 0; i < 26; ++i) {
                // 寻找首个出现过但次数不足 k 的字符作为分治切分点 split
                if (cnt[i] > 0 && cnt[i] < k) {
                    split = 'a' + i;
                    break;
                }
            }
            // 若所有出现字符均不少于 k 次，当前子串整体合法
            if (split == 0) {
                return r - l + 1;
            }
            int i = l;
            int ans = 0;
            // 跳过所有分割字符 split，对每个不含 split 的连续子段递归求解并取最大值
            while (i <= r) {
                while (i <= r && s[i] == split) {
                    ++i;
                }
                if (i >= r) {
                    break;
                }
                int j = i;
                while (j <= r && s[j] != split) {
                    ++j;
                }
                int t = dfs(i, j - 1);
                ans = max(ans, t);
                i = j;
            }
            return ans;
        };
        return dfs(0, s.size() - 1);
    }
};