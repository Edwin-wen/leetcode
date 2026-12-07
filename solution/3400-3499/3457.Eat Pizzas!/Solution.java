// clang-format off
// ============================================================================
// 3457. 吃披萨 - 方法一：贪心 + 排序
//
// 【算法思路】
// 总共吃 days = n / 4 天，其中奇数天 odd = (days + 1) / 2 天，偶数天 even = days - odd 天。
// 奇数天收益为 4 块中的最大值 Z，因此贪心地将排序后最大的 odd 块披萨分配给奇数天（每块配 3 块最小披萨）。
// 偶数天收益为次大值 Y，必须用 1 块更大的披萨做陪衬，因此从剩余最大端开始每隔 1 块取 1 块（共取 even 块）作为偶数天收益。
//
// 【图示推演】
// 示例: pizzas = [1, 2, 3, 4, 5, 6, 7, 8], days = 2 -> odd = 1, even = 1
//   奇数天取最大 1 块: pizzas[7] = 8
//   偶数天从剩余 [1..7] 隔一取一: 舍弃 7，取次大 pizzas[5] = 6
// 总增重 = 8 + 6 = 14
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)。
// 空间复杂度：O(log n)，排序栈空间。
// ============================================================================
// clang-format on

class Solution {
    public long maxWeight(int[] pizzas) {
        int n = pizzas.length;
        int days = n / 4;
        // 按重量升序排序，便于从大端贪心选取
        Arrays.sort(pizzas);
        int odd = (days + 1) / 2;
        int even = days / 2;
        long ans = 0;
        // 奇数天直接累加最大的 odd 块披萨重量
        for (int i = n - odd; i < n; ++i) {
            ans += pizzas[i];
        }
        // 偶数天从剩余最大端每隔一块取次大值，共取 even 次
        for (int i = n - odd - 2; even > 0; --even) {
            ans += pizzas[i];
            i -= 2;
        }
        return ans;
    }
}
