// clang-format off
// ============================================================================
// 1178. 猜字谜 - 方法一：状态压缩 + 哈希表 + 子集枚举
// 【题目描述】
// 外国友人仿照中国字谜设计了一个英文版猜字谜小游戏，请你来猜猜看吧。
//
// 字谜的迷面 puzzle 按字符串形式给出，如果一个单词 word 符合下面两个条件，那么它就可以算作谜底：
//
// - 单词 word 中包含谜面 puzzle 的第一个字母。
//
// - 单词 word 中的每一个字母都可以在谜面 puzzle 中找到。
//
// 例如，如果字谜的谜面是 "abcdefg"，那么可以作为谜底的单词有 "faced", "cabbage", 和 "baggage"；而 "beefed"（不含字母 "a"）以及 "based"（其中的 "s" 没有出现在谜面中）都不能作为谜底。
//
// 返回一个答案数组 answer，数组中的每个元素 answer[i] 是在给出的单词列表 words 中可以作为字谜迷面 puzzles[i] 所对应的谜底的单词数目。
//
// 示例：
//
// 输入：
// words = ["aaaa","asas","able","ability","actt","actor","access"],
// puzzles = ["aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"]
// 输出：[1,1,3,2,4,0]
// 解释：
// 1 个单词可以作为 "aboveyz" 的谜底 : "aaaa"
// 1 个单词可以作为 "abrodyz" 的谜底 : "aaaa"
// 3 个单词可以作为 "abslute" 的谜底 : "aaaa", "asas", "able"
// 2 个单词可以作为 "absoryz" 的谜底 : "aaaa", "asas"
// 4 个单词可以作为 "actresz" 的谜底 : "aaaa", "asas", "actt", "access"
// 没有单词可以作为 "gaswxyz" 的谜底，因为列表中的单词都不含字母 'g'。
//
// 提示：
//
// - 1
//
// - 4
//
// - 1
//
// - puzzles[i].length == 7
//
// - words[i][j], puzzles[i][j] 都是小写英文字母。
//
// - 每个 puzzles[i] 所包含的字符都不重复。
//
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