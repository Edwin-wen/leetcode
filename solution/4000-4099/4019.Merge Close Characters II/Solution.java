// clang-format off
// ============================================================================
// 4019. 合并靠近字符 II - 方法一：哈希表
// 【算法思路】
// 每次合并总是删除靠右的相同字符并保持左侧字符不动，因此从左到右构造答案串时，当前字符若与答案中上一次相同字符的距离 <= k，则必然被合并删除。
// 用哈希表 last 记录每个字符在答案串中最近一次出现的下标；遍历 s，若 cur - last[c] <= k 则跳过，否则追加到答案并更新 last[c] = cur。
// 【图示推演】
// s = 「aabca」, k = 2
// c='a': cur=0 -> 保留 ans=「a」, last['a']=0
// c='a': cur=1, 1-0 <= 2 -> 合并删除
// c='b': cur=1 -> 保留 ans=「ab」, last['b']=1
// c='c': cur=2 -> 保留 ans=「abc」, last['c']=2
// c='a': cur=3, 3-0 = 3 > 2 -> 保留 ans=「abca」
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(|Σ|)，|Σ| = 26 为字符集大小。
// ============================================================================
// clang-format on

class Solution {
    public String mergeCharacters(String s, int k) {
        Map<Character, Integer> last = new HashMap<>();
        StringBuilder ans = new StringBuilder();
        for (char c : s.toCharArray()) {
            int cur = ans.length();
            // 与答案中上次出现的同字符距离不超过 k，直接合并跳过
            if (last.containsKey(c) && cur - last.get(c) <= k) {
                continue;
            }
            ans.append(c);
            // 保留该字符并更新其在答案串中的最新下标
            last.put(c, cur);
        }
        return ans.toString();
    }
}
