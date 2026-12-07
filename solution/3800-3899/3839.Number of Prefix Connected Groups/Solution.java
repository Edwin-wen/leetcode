// clang-format off
// ============================================================================
// 3839. 前缀连接组的数目 - 方法一：哈希表
//
// 【算法思路】
// 两个长度至少为 k 的单词属于同一前缀连接组，当且仅当它们的前 k 个字符完全相同。
// 使用哈希表 cnt 统计所有长度 >= k 的单词其长度为 k 的前缀 w[0..k-1] 出现的次数；最后统计 cnt 中出现次数大于 1（即至少包含两个单词）的前缀数量即可。
//
// 【图示推演】
// 以 words = [「apple」, 「apply」, 「banana」, 「bandit」], k = 2 为例：
//   提取前 2 个字符并计数:
//     「ap」: 2 (apple, apply)
//     「ba」: 2 (banana, bandit)
//   出现次数 > 1 的前缀共有 2 个 -> 返回 2。
//
// 【复杂度分析】
// - 时间复杂度：O(n * k)，其中 n 为单词数量，截取并哈希每个前缀耗时 O(k)。
// - 空间复杂度：O(n * k)，哈希表最多存储 n 个长度为 k 的前缀。
// ============================================================================
// clang-format on

class Solution {
    public int prefixConnected(String[] words, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        for (var w : words) {
            // 忽略长度小于 k 的单词
            if (w.length() >= k) {
                // 截取长度为 k 的前缀并累加出现次数
                cnt.merge(w.substring(0, k), 1, Integer::sum);
            }
        }
        int ans = 0;
        for (var v : cnt.values()) {
            // 统计包含至少两个单词的前缀连接组数目
            if (v > 1) {
                ++ans;
            }
        }
        return ans;
    }
}
