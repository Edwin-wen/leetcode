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

function bestHand(ranks: number[], suits: string[]): string {
    // 检查全部花色是否一致，满足则返回同花
    if (suits.every(v => v === suits[0])) {
        return 'Flush';
    }
    const count = new Array(14).fill(0);
    let isPair = false;
    for (const v of ranks) {
        // 统计点数频次，达到 3 立即返回三条
        if (++count[v] === 3) {
            return 'Three of a Kind';
        }
        // 标记是否存在对子，用于最终返回对子或高牌
        isPair = isPair || count[v] === 2;
    }
    if (isPair) {
        return 'Pair';
    }
    return 'High Card';
}
