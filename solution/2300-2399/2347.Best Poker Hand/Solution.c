// clang-format off
// ============================================================================
// 2347. 最好的扑克手牌 - 方法一：计数
//
// 【题目描述】
// 给你一个整数数组 ranks 和一个字符数组 suit 。你有 5 张扑克牌，第 i 张牌大小为 ranks[i] ，花色为 suits[i] 。
//
// 下述是从好到坏你可能持有的 手牌类型 ：
//
// - "Flush"：同花，五张相同花色的扑克牌。
//
// - "Three of a Kind"：三条，有 3 张大小相同的扑克牌。
//
// - "Pair"：对子，两张大小一样的扑克牌。
//
// - "High Card"：高牌，五张大小互不相同的扑克牌。
//
// 请你返回一个字符串，表示给定的 5 张牌中，你能组成的 最好手牌类型 。
//
// 注意：返回的字符串 大小写 需与题目描述相同。
//
// 示例 1：
//
// 输入：ranks = [13,2,3,1,9], suits = ["a","a","a","a","a"]
// 输出："Flush"
// 解释：5 张扑克牌的花色相同，所以返回 "Flush" 。
//
// 示例 2：
//
// 输入：ranks = [4,4,2,4,4], suits = ["d","a","a","b","c"]
// 输出："Three of a Kind"
// 解释：第一、二和四张牌组成三张相同大小的扑克牌，所以得到 "Three of a Kind" 。
// 注意我们也可以得到 "Pair" ，但是 "Three of a Kind" 是更好的手牌类型。
// 有其他的 3 张牌也可以组成 "Three of a Kind" 手牌类型。
//
// 示例 3：
//
// 输入：ranks = [10,10,2,12,9], suits = ["a","b","c","a","d"]
// 输出："Pair"
// 解释：第一和第二张牌大小相同，所以得到 "Pair" 。
// 我们无法得到 "Flush" 或者 "Three of a Kind" 。
//
// 提示：
//
// - ranks.length == suits.length == 5
//
// - 1 <= ranks[i] <= 13
//
// - 'a' <= suits[i] <= 'd'
//
// - 任意两张扑克牌不会同时有相同的大小和花色。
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

char* bestHand(int* ranks, int ranksSize, char* suits, int suitsSize) {
    bool isFlush = true;
    for (int i = 1; i < suitsSize; i++) {
        // 只要存在花色与第一张不同，即不可能构成同花
        if (suits[0] != suits[i]) {
            isFlush = false;
            break;
        }
    }
    if (isFlush) {
        return "Flush";
    }
    int count[14] = {0};
    bool isPair = false;
    for (int i = 0; i < ranksSize; i++) {
        // 点数计数达到 3 时直接返回三条（优先级高于对子）
        if (++count[ranks[i]] == 3) {
            return "Three of a Kind";
        }
        // 记录是否出现过至少一个对子
        isPair = isPair || count[ranks[i]] == 2;
    }
    if (isPair) {
        return "Pair";
    }
    return "High Card";
}