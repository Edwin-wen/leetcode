// clang-format off
// ============================================================================
// 395. 至少有 K 个重复字符的最长子串 - 方法一：分治（按低频字符切分）
//
// 【题目描述】
// 给你一个字符串 s 和一个整数 k ，请你找出 s 中的最长子串， 要求该子串中的每一字符出现次数都不少于 k 。返回这一子串的长度。
//
// 如果不存在这样的子字符串，则返回 0。
//
// 示例 1：
//
// 输入：s = "aaabb", k = 3
// 输出：3
// 解释：最长子串为 "aaa" ，其中 'a' 重复了 3 次。
//
// 示例 2：
//
// 输入：s = "ababbc", k = 2
// 输出：5
// 解释：最长子串为 "ababb" ，其中 'a' 重复了 2 次， 'b' 重复了 3 次。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 仅由小写英文字母组成
//
// - 1 <= k <= 10^5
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
    private String s;
    private int k;

    public int longestSubstring(String s, int k) {
        this.s = s;
        this.k = k;
        return dfs(0, s.length() - 1);
    }

    private int dfs(int l, int r) {
        int[] cnt = new int[26];
        // 统计子区间 s[l..r] 内 26 个字母的出现频次
        for (int i = l; i <= r; ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        char split = 0;
        for (int i = 0; i < 26; ++i) {
            // 定位任一出现次数小于 k 的字符，作为分治断点
            if (cnt[i] > 0 && cnt[i] < k) {
                split = (char) (i + 'a');
                break;
            }
        }
        // 区间内全部字符都达标时直接返回区间长度 r - l + 1
        if (split == 0) {
            return r - l + 1;
        }
        int i = l;
        int ans = 0;
        // 跳过 split 后提取每一段不含 split 的子串递归并更新最大值
        while (i <= r) {
            while (i <= r && s.charAt(i) == split) {
                ++i;
            }
            if (i > r) {
                break;
            }
            int j = i;
            while (j <= r && s.charAt(j) != split) {
                ++j;
            }
            int t = dfs(i, j - 1);
            ans = Math.max(ans, t);
            i = j;
        }
        return ans;
    }
}