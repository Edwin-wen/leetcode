// clang-format off
// ============================================================================
// 2135. 统计追加字母可以获得的单词数 - 方法一：哈希表 + 位运算
// 【算法思路】
// 每个单词仅包含互不相同的小写字母，且转换操作允许任意重排，因此只需关心单词包含的字母集合，可用一个 26 位二进制掩码表示。
// 先将 startWords 中所有单词的掩码存入哈希集合 s；再对 targetWords 中的每个单词计算掩码 x，枚举删除其中的每一个字母（即异或对应比特位），若结果在 s 中则说明可由 startWords 转换得到。
// 【图示推演】
// 以 startWords = [「ant」, 「act」, 「tack」], targetWords = [「tack」, 「act」, 「acti」] 为例：
//   start 掩码集合 s = {mask(ant), mask(act), mask(tack)}
//   「tack」 删去 k -> mask(tac) == mask(act) 在 s 中 -> 计数 +1
//   「act」  删任一字母均不在 s 中 -> 不计数
//   「acti」 删去 i -> mask(act) 在 s 中 -> 计数 +1，最终返回 2
// 【复杂度分析】
// 时间复杂度：O((n + m) * |Σ|)，空间复杂度：O(n)，其中 n、m 分别为 startWords 和 targetWords 的长度，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public int wordCount(String[] startWords, String[] targetWords) {
        Set<Integer> s = new HashSet<>();
        for (var w : startWords) {
            int x = 0;
            for (var c : w.toCharArray()) {
                // 将 startWords 中的每个单词压缩为 26 位字母掩码
                x |= 1 << (c - 'a');
            }
            s.add(x);
        }
        int ans = 0;
        for (var w : targetWords) {
            int x = 0;
            for (var c : w.toCharArray()) {
                // 计算目标单词的 26 位字母掩码 x
                x |= 1 << (c - 'a');
            }
            for (var c : w.toCharArray()) {
                // 枚举删去目标单词中的一个字母，检查剩余掩码是否在集合 s 中
                if (s.contains(x ^ (1 << (c - 'a')))) {
                    ++ans;
                    break;
                }
            }
        }
        return ans;
    }
}