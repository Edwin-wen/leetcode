// clang-format off
// ============================================================================
// 2554. 从一个范围内选择最多整数 I - 方法一：贪心 + 枚举
//
// 【算法思路】
// 要在总和不超过 maxSum 的前提下选择尽可能多的整数，根据贪心策略应优先选择最小的可用正整数。
// 先将 banned 存入哈希集合以便 O(1) 判禁，然后从 1 到 n 从小到大枚举整数 i：
// 若当前和 s + i > maxSum，由于后续整数更大，直接结束循环；否则若 i 不在禁选集合中就选入。
//
// 【图示推演】
// 以 banned = [1, 6, 5], n = 5, maxSum = 6 为例：
//   i=1: 在 banned 中，跳过
//   i=2: 可选，s = 0+2 = 2 <= 6 -> 选 2, ans = 1
//   i=3: 可选，s = 2+3 = 5 <= 6 -> 选 3, ans = 2
//   i=4: s+4 = 9 > 6 -> 超出上限，提前终止，返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 m 为 banned 长度，建表耗时 O(m)，枚举耗时 O(n)。
// 空间复杂度：O(m)，哈希集合存储禁选元素。
//
// 【语言实现说明】
// 本实现不使用哈希集合，而是先对 banned 排序，再在 1..n 的枚举过程中用双指针 j 同步跳过禁选元素及重复项，空间复杂度为 O(log m)。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(int*) a - *(int*) b;
}

int maxCount(int* banned, int bannedSize, int n, int maxSum) {
    // 对禁选数组升序排序以便双指针跳过
    qsort(banned, bannedSize, sizeof(int), cmp);
    int sum = 0;
    int ans = 0;
    for (int i = 1, j = 0; i <= n; i++) {
        // 贪心从小到大枚举，一旦超限即可提前终止
        if (sum + i > maxSum) {
            break;
        }
        if (j < bannedSize && i == banned[j]) {
            while (j < bannedSize && i == banned[j]) {
                // 跳过所有等于当前数 i 的禁选元素（含重复值）
                j++;
            }
        } else {
            sum += i;
            ans++;
        }
    }
    return ans;
}