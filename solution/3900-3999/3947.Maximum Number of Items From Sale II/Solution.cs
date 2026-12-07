// ============================================================================
// 3947. 购买最多物品数目 II - 方法一：贪心
//
// 【算法思路】
// 每购买 1 件因子为 f 的物品，最多可免费获得 1 件因子是 f 的倍数且非自身的物品，且每种有序对最多使用一次。通过倍数枚举预处理 divCount[f]，可知该物品最多可触发 gain = divCount[f] - 1 次「买一送一」。
// 买一送一花 price 得 2 件物品，只有当 price < 2 * minPrice 时才比直接买 2 件最便宜物品更划算。按 price 升序贪心购买这些高性价比的买一送一额度，一旦当前额度买不满（余额不足）即停止，将剩余预算全部购买单价为 minPrice 的物品。
//
// 【图示推演】
// 示例：items = [[1,6], [2,4], [3,5]], budget = 19, minPrice = 4, limit = 8
// 倍数统计：divCount[1]=3(gain=2), divCount[2]=1(gain=0), divCount[3]=1(gain=0)
// 按单价排序：[(4,0), (5,0), (6,2)]
//   (6,2): price=6 < 8, 买 2 件花 12 得 4 件, rem = 7
// 剩余预算 7 买单价 4 的物品：floor(7/4) = 1 件 => 总计 4 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，倍数枚举由调和级数知为 O(n log n)，排序为 O(n log n)。
// 空间复杂度：O(n)，用于存储频次数组、倍数计数数组与排序列表。
// ============================================================================

public class Solution {
    public int MaximumSaleItems(int[][] items, int budget) {
        int n = items.Length;
        int[] freq = new int[n + 1];
        int minPrice = int.MaxValue;

        foreach (var item in items) {
            freq[item[0]]++;
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        int[] divCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) {
                continue;
            }
            // 倍数枚举统计每个因子能整除的物品总数
            for (int m = f; m <= n; m += f) {
                divCount[f] += freq[m];
            }
        }

        var sortedItems = new (int price, int gain)[n];
        for (int i = 0; i < n; i++) {
            sortedItems[i] = (items[i][1], divCount[items[i][0]] - 1);
        }

        Array.Sort(sortedItems, (a, b) => a.price.CompareTo(b.price));

        long rem = budget;
        long ans = 0;
        long limit = 2L * minPrice;

        foreach (var (price, gain) in sortedItems) {
            // 单价不低于 2 倍最低价时停止贪心
            if (price >= limit) {
                break;
            }
            if (gain <= 0) {
                continue;
            }

            // 尽量买满当前买一送一额度，余额不足时提前退出
            long canBuy = Math.Min((long)gain, rem / price);
            ans += canBuy * 2;
            rem -= canBuy * price;

            if (canBuy < gain) {
                break;
            }
        }

        // 剩余预算全部购买最低单价物品
        ans += rem / minPrice;
        return (int)ans;
    }
}