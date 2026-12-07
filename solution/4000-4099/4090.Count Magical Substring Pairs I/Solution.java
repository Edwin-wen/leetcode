// clang-format off
// ============================================================================
// 4090. 统计神奇子字符串对 I - 方法一：枚举分割点
// 【算法思路】
// 枚举分割点 j（0 <= j < n - 1），将三元组 (i, j, k) 拆分为以 j 结尾的左串 s[i..j] 和以 j + 1 开头的右串 s[j+1..k]。
// 先从 j 向左扩展统计每种不同字符数对应的左端点个数存入数组 cnt[1..26]，再从 j + 1 向右扩展，每一步将当前不同字符数对应的 cnt 值累加进答案。
// 【图示推演】
// 以 s = 「aba」 为例：
// j=0: 左侧 「a」-> cnt[1]=1; 右侧 「b」(1种) ans+=1, 「ba」(2种) ans+=0
// j=1: 左侧 「b」(1种), 「ab」(2种) -> cnt[1]=1, cnt[2]=1; 右侧 「a」(1种) ans+=1
// 总计 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 O(n) 个分割点，每个分割点向左右各扫描一次。
// 空间复杂度：O(|Σ|)，字符集大小 |Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public int countMagicalPairs(String s) {
        int n = s.length();
        int ans = 0;
        // 枚举左右子串的分界下标 j
        for (int j = 0; j < n - 1; j++) {
            Map<Character, Integer> cnt1 = new HashMap<>();
            int[] cnt = new int[27];
            for (int i = j; i >= 0; i--) {
                cnt1.merge(s.charAt(i), 1, Integer::sum);
                // 按不同字符数统计左侧合法左端点数量
                cnt[cnt1.size()]++;
            }
            Map<Character, Integer> cnt2 = new HashMap<>();
            for (int k = j + 1; k < n; k++) {
                cnt2.merge(s.charAt(k), 1, Integer::sum);
                // 将左侧与当前右串不同字符数相同的方案数累加进答案
                ans += cnt[cnt2.size()];
            }
        }
        return ans;
    }
}