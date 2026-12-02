// clang-format off
// ============================================================================
// 2347. 最好的扑克手牌 - 方法一：计数
//
// 【算法思路】
// 按手牌优先级从高到低依次判断：先检查 5 张牌花色是否全部相同，若相同直接返回「Flush」。
// 否则统计各点数出现频次：若存在点数出现次数达到 3，立即返回「Three of a Kind」；若存在出现次数为 2 的点数则返回「Pair」；否则返回「High Card」。
//
// 【图示推演】
// 示例：ranks = [4, 4, 2, 4, 4], suits = ['d', 'a', 'a', 'b', 'c']
// 1. 检查花色：'d' != 'a' -> 非同花
// 2. 统计点数频次：cnt[4] 依次变为 1 -> 2 -> 3（达到 3，直接返回 Three of a Kind）
// 3. 若最大频次为 2 返回 Pair，全为 1 返回 High Card
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = 5 为手牌张数，可视为 O(1)。
// 空间复杂度：O(1)，点数范围固定为 1~13。
// ============================================================================
// clang-format on

class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        boolean flush = true;
        for (int i = 1; i < 5 && flush; ++i) {
            // 判断所有手牌花色是否一致
            flush = suits[i] == suits[i - 1];
        }
        if (flush) {
            return "Flush";
        }
        int[] cnt = new int[14];
        boolean pair = false;
        for (int x : ranks) {
            // 累加点数频次，达到 3 立即返回三条
            if (++cnt[x] == 3) {
                return "Three of a Kind";
            }
            // 标记是否至少存在一对相同点数
            pair = pair || cnt[x] == 2;
        }
        return pair ? "Pair" : "High Card";
    }
}