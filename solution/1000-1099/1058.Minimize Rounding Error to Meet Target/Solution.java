// clang-format off
// ============================================================================
// 1058. 最小化舍入误差以满足目标 - 方法一：贪心 + 排序
//
// 【算法思路】
// 设每个价格 p 的整数部分之和为 mi，非零小数部分组成的数组为 arr。将全部价格向下取整时总和为 mi；若将其中若干小数非零项改为向上取整，每次总和增加 1，故可达目标范围为 [mi, mi + len(arr)]。
// 当 target 在可达区间内时，需要选择 d = target - mi 个元素向上取整（误差 1 - x），其余元素向下取整（误差 x）。将两种操作合写，总误差为 d - sum(上取整的小数) + sum(下取整的小数)。
// 为使总误差最小，应当优先对小数部分最大的 d 个价格执行向上取整，将 arr 降序排序后分别累加即可。
//
// 【图示推演】
// prices = [「0.700」, 「2.800」, 「4.900」], target = 8
// 下取整之和 mi = 0 + 2 + 4 = 6, 小数部分 arr = [0.7, 0.8, 0.9]
// 可达区间 [6, 9] 包含 8, 需上取整个数 d = 8 - 6 = 2
// arr 降序: [0.9, 0.8, 0.7] -> 前 2 个上取整(0.1+0.2), 第 3 个下取整(0.7)
// 总误差 ans = 2 - (0.9 + 0.8) + 0.7 = 1.000
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序小数数组为主；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String minimizeError(String[] prices, int target) {
        int mi = 0;
        List<Double> arr = new ArrayList<>();
        for (String p : prices) {
            double price = Double.valueOf(p);
            // 累加每个价格的整数下界到 mi
            mi += (int) price;
            double d = price - (int) price;
            if (d > 0) {
                arr.add(d);
            }
        }
        // target 不在 [mi, mi + arr.size()] 内时无法凑出
        if (target < mi || target > mi + arr.size()) {
            return "-1";
        }
        int d = target - mi;
        // 按小数部分从大到小排序，贪心挑选 d 个上取整以最小化误差
        arr.sort(Collections.reverseOrder());
        double ans = d;
        for (int i = 0; i < d; ++i) {
            ans -= arr.get(i);
        }
        for (int i = d; i < arr.size(); ++i) {
            ans += arr.get(i);
        }
        // 使用 DecimalFormat 保留三位小数输出
        DecimalFormat df = new DecimalFormat("#0.000");
        return df.format(ans);
    }
}