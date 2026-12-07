// ============================================================================
// 567. 字符串的排列 - 方法一：滑动窗口
//
// 【题目描述】
// 给你两个字符串 s1 和 s2 ，写一个函数来判断 s2 是否包含 s1 的 排列。如果是，返回 true ；否则，返回 false 。
//
// 换句话说，s1 的排列之一是 s2 的 子串 。
//
// 示例 1：
//
// 输入：s1 = "ab" s2 = "eidbaooo"
// 输出：true
// 解释：s2 包含 s1 的排列之一 ("ba").
//
// 示例 2：
//
// 输入：s1= "ab" s2 = "eidboaoo"
// 输出：false
//
// 提示：
//
// - 1 <= s1.length, s2.length <= 10^4
//
// - s1 和 s2 仅包含小写字母
//
// 【算法思路】
// s2 包含 s1 的排列等价于 s2 存在长度等于 |s1| 的子串与 s1 的各字符频次完全一致。
// 用频次差数组 cnt 记录 s1 还需匹配的字符数，并用 need 记录尚未对齐（差额非 0）的字符种类数；
// 固定长度窗口右移时，右侧字符计入使差额减 1、左侧滑出字符使差额加 1，当 need == 0 时返回 true。
//
// 【图示推演】
//   s1 = 「ab」 (need=2, cnt[a]=1, cnt[b]=1),  s2 = 「eidbaooo」, m=2
//   i=0 ('e'): cnt[e]=-1, need=2       i=1 ('i'): cnt[i]=-1, need=2
//   i=2 ('d'): 右入 d 差-1, 左出 e 归0  i=3 ('b'): 右入 b->cnt[b]=0(need=1), 左出 i
//   i=4 ('a'): 右入 a->cnt[a]=0(need=0), 左出 d  => need==0, 找到排列「ba」返回 true
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(|Σ|)（|Σ|=26），其中 m、n 分别为 s1 和 s2 的长度。
// ============================================================================

public class Solution {
    public bool CheckInclusion(string s1, string s2) {
        int need = 0;
        int[] cnt = new int[26];

        foreach (char c in s1) {
            // 初始化 s1 中每种字符的待匹配数量与种类数 need
            if (++cnt[c - 'a'] == 1) {
                need++;
            }
        }

        int m = s1.Length, n = s2.Length;
        for (int i = 0; i < n; i++) {
            int c = s2[i] - 'a';
            // 右侧新字符并入窗口，满足一种字符需求后递减 need
            if (--cnt[c] == 0) {
                need--;
            }

            if (i >= m) {
                // 左侧字符移出长度为 m 的窗口，恢复其待匹配计数
                c = s2[i - m] - 'a';
                if (++cnt[c] == 1) {
                    need++;
                }
            }

            if (need == 0) {
                return true;
            }
        }
        return false;
    }
}
