// clang-format off
// ============================================================================
// 1561. 你可以获得的最大硬币数目 - 方法一：贪心 + 排序
// 【算法思路】
// 1. 每轮三人各取 1 堆，Bob 拿最小堆；为最大化我们的收益，贪心地把最小的 n 堆全部留给 Bob。
// 2. 剩余最大的 2n 堆中，Alice 与我们交替从大到小各取 1 堆（每次 Alice 拿最大，我们拿次大）。
// 3. 将数组升序排序后，跳过前 piles.length / 3 堆，从该位置起每隔 1 个累加即得最大硬币数。
// 【图示推演】
// 以 piles = [2, 4, 1, 2, 7, 8] 为例：
//   升序排序：[1, 2, | 2, 4, 7, 8]
//   前 2 堆 [1, 2] 留给 Bob
//   后 4 堆配对：(7, 8) 我拿 7，(2, 4) 我拿 2 -> 总计 2 + 7 = 9
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)，其中 n 为硬币堆数。
// ============================================================================
// clang-format on

int compare(const void* a, const void* b) {
    return (*(int*) a - *(int*) b);
}

int maxCoins(int* piles, int pilesSize) {
    // 升序排序，便于跳过最小的 1/3 堆
    qsort(piles, pilesSize, sizeof(int), compare);
    int ans = 0;
    // 从下标 pilesSize / 3 起每隔 1 个累加次大堆
    for (int i = pilesSize / 3; i < pilesSize; i += 2) {
        ans += piles[i];
    }
    return ans;
}
