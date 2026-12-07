// clang-format off
// ============================================================================
// 1781. 所有子字符串美丽值之和 - 方法二：枚举 + 频次计数优化
//
// 【题目描述】
// 一个字符串的 美丽值 定义为：出现频率最高字符与出现频率最低字符的出现次数之差。
//
// - 比方说，"abaacc" 的美丽值为 3 - 1 = 2 。
//
// 给你一个字符串 s ，请你返回它所有子字符串的 美丽值 之和。
//
// 示例 1：
//
// 输入：s = "aabcb"
// 输出：5
// 解释：美丽值不为零的字符串包括 ["aab","aabc","aabcb","abcb","bcb"] ，每一个字符串的美丽值都为 1 。
//
// 示例 2：
//
// 输入：s = "aabcbaa"
// 输出：17
//
// 提示：
//
// - 1
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 方法一每扩展一个字符都要扫描 26 个字母求 mi 与 mx；可通过额外维护「频次的频次」表 freq 将内层降至 O(1)。
// 字符 k 频次从 c 增至 c+1 时：freq[c] 减 1，freq[c+1] 加 1。
// 若 c+1 == 1 则 mi = 1；若原最小频次 freq[mi] 归零则 mi 自增 1；若 c+1 > mx 则更新 mx。
//
// 【图示推演】
// 以 s = 「aab」 起点 i=0 为例：
//   j=0('a'): cnt[a]=1, freq={1:1} -> mi=1, mx=1 -> +0
//   j=1('a'): cnt[a]=2, freq={1:0,2:1} -> freq[1]==0 故 mi=2, mx=2 -> +0
//   j=2('b'): cnt[b]=1, freq={1:1,2:1} -> cnt[b]==1 故 mi=1, mx=2 -> +1
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个子串的 mi 与 mx 均在 O(1) 内维护。
// 空间复杂度：O(n + C)，freq 哈希表最多记录 O(n) 种频次。
// ============================================================================
// clang-format on

class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int[] cnt = new int[26];
            Map<Integer, Integer> freq = new HashMap<>();
            int mi = 1, mx = 1;
            for (int j = i; j < n; ++j) {
                int k = s.charAt(j) - 'a';
                // 更新字符频次 cnt[k] 与频次计数表 freq
                freq.merge(cnt[k], -1, Integer::sum);
                ++cnt[k];
                freq.merge(cnt[k], 1, Integer::sum);

                if (cnt[k] == 1) {
                    mi = 1;
                }
                // 若当前最小频次已清空，则将 mi 加 1
                if (freq.getOrDefault(mi, 0) == 0) {
                    ++mi;
                }
                if (cnt[k] > mx) {
                    mx = cnt[k];
                }
                // 累加当前子串美丽值 mx - mi
                ans += mx - mi;
            }
        }
        return ans;
    }
}