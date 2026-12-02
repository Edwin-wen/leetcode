// clang-format off
// ============================================================================
// 1178. 猜字谜 - 方法一：状态压缩 + 哈希表 + 子集枚举
// 【算法思路】
// 合法谜底 word 只需满足其字符集合是谜面 puzzle 字符集合的子集，且包含 puzzle 的首字母。因此可将每个单词压缩为 26 位二进制掩码 mask，并用哈希表 cnt 统计各掩码出现次数。
// 由于每个谜面长度固定为 7，枚举其二进制掩码 mask 的所有非空子集 j（利用 j = (j - 1) & mask），若 j 包含谜面首字母则累加 cnt[j]。
// 【图示推演】
// 以 puzzle = 「abslute」（首字母 'a'，第 0 位）为例：
//   1. 计算 puzzle 的位掩码 mask（含 7 个 1 位）
//   2. 沿 j = (j - 1) & mask 枚举 mask 的 2^7 - 1 个非空子集
//   3. 仅当 (j >> 0) & 1 == 1 时，将 cnt[j] 累加到当前谜面答案。
// 【复杂度分析】
// 时间复杂度：O(m|w| + n * 2^|p|)，|p| = 7 故每谜面枚举 128 次；空间复杂度：O(m)。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> cnt = new HashMap<>(words.length);
        for (var w : words) {
            int mask = 0;
            for (int i = 0; i < w.length(); ++i) {
                // 用位掩码表示单词出现的字母集合并存入哈希表
                mask |= 1 << (w.charAt(i) - 'a');
            }
            cnt.merge(mask, 1, Integer::sum);
        }
        List<Integer> ans = new ArrayList<>();
        for (var p : puzzles) {
            int mask = 0;
            for (int i = 0; i < p.length(); ++i) {
                mask |= 1 << (p.charAt(i) - 'a');
            }
            int x = 0;
            int i = p.charAt(0) - 'a';
            // 利用 (j - 1) & mask 枚举谜面掩码的所有非空子集
            for (int j = mask; j > 0; j = (j - 1) & mask) {
                // 若子集包含谜面首字母，则累加对应单词个数
                if ((j >> i & 1) == 1) {
                    x += cnt.getOrDefault(j, 0);
                }
            }
            ans.add(x);
        }
        return ans;
    }
}