// clang-format off
// ============================================================================
// 3365. 重排子字符串以形成目标字符串 - 方法一：哈希表
//
// 【算法思路】
// 将长度为 n 的字符串 s 和 t 均等分为 k 段，每段长度为 m = n / k。
// 能否通过重排 s 的 k 个子串得到 t，等价于 s 切分出的子串多重集与 t 切分出的子串多重集完全相同。
// 使用哈希表 cnt 统计每个长度为 m 的子串在 s 与 t 中的出现次数之差：对 s 的每段 +1，对 t 的每段 -1，最后检查所有计数是否均为 0。
//
// 【图示推演】
// 示例：s = 「abcd」, t = 「cdab」, k = 2 -> 每段长度 m = 2
// i = 0: s[0..2)=「ab」(+1), t[0..2)=「cd」(-1) -> cnt={「ab」:1, 「cd」:-1}
// i = 2: s[2..4)=「cd」(+1), t[2..4)=「ab」(-1) -> cnt={「ab」:0, 「cd」:0}
// 所有计数均为 0 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，切分与哈希统计总耗时线性。
// 空间复杂度：O(n)，哈希表最多存储 2k 个长度为 n/k 的子串。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        Map<String, Integer> cnt = new HashMap<>(k);
        int n = s.length();
        // 计算等分后每个子串的长度 m
        int m = n / k;
        for (int i = 0; i < n; i += m) {
            // 统计 s 与 t 对应分段子串的出现频次之差
            cnt.merge(s.substring(i, i + m), 1, Integer::sum);
            cnt.merge(t.substring(i, i + m), -1, Integer::sum);
        }
        // 若存在任意子串频次差不为 0，则无法重排得到 t
        for (int v : cnt.values()) {
            if (v != 0) {
                return false;
            }
        }
        return true;
    }
}
