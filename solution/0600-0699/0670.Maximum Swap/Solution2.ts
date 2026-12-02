// ============================================================================
// 670. 最大交换 - 方法二：贪心 + 空间优化（单次从右扫描）
//
// 【算法思路】
// 在方法一基础上省去后缀下标数组 d：从右向左（低位到高位）单次扫描字符串 ans，动态维护目前右侧见过的最大数位下标 maybeMax。
// 遍历到位置 i 时：若 ans[i] > ans[maybeMax]，说明 i 是新的右侧最大数位，更新 maybeMax = i（注意严格大于才更新，保证相同最大值时保留最靠右的下标）；反之若 ans[i] < ans[maybeMax]，说明 i 可以与右侧更大的 maybeMax 交换，此时暂存候选交换对 [min, max] = [i, maybeMax]。
// 随着 i 继续向左（向更高位）推进，最后一次更新得到的 [min, max] 自然就是最靠左的可提升高位与其右侧最靠右的最大值下标。扫描结束后执行一次交换即可。
//
// 【图示推演】
// 示例：num = 2736 -> ans = ['2', '7', '3', '6']
// i=3 ('6'): maybeMax = 3
// i=2 ('3'): '3' < '6' -> 候选 [min=2, max=3]
// i=1 ('7'): '7' > '6' -> 更新 maybeMax = 1
// i=0 ('2'): '2' < '7' -> 更新候选 [min=0, max=1] -> 交换下标 0 与 1 得 7236
//
// 【复杂度分析】
// - 时间复杂度：O(log M)，仅需从低位到高位扫描一遍数位。
// - 空间复杂度：O(log M)（仅用于存放数字的字符数组；辅助指针本身为 O(1)）。
// ============================================================================

function maximumSwap(num: number): number {
    const ans = [...String(num)];
    let [min, max, maybeMax, n] = [-1, -1, -1, ans.length];

    for (let i = n - 1; i >= 0; i--) {
        // 严格大于时才刷新右侧最大位 maybeMax，相等时保留靠右位置
        if (ans[i] > (ans[maybeMax] ?? -1)) maybeMax = i;
        // 当前位小于 maybeMax 处数字时不断刷新最靠左的可交换对 [min, max]
        if (i < maybeMax && ans[i] < ans[maybeMax]) {
            [min, max] = [i, maybeMax];
        }
    }

    // 若存在可提升的交换对则执行交换并返回整数
    if (~min && ~max && min < max) {
        [ans[min], ans[max]] = [ans[max], ans[min]];
    }

    return +ans.join('');
}
