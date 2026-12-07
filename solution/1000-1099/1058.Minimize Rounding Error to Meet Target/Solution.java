// clang-format off
// ============================================================================
// 1058. 最小化舍入误差以满足目标 - 方法一：贪心 + 排序
//
// 【题目描述】
// 给定一系列价格 [p_1,p_2...,p_n] 和一个目标 target，将每个价格 p_i 舍入为 Round_i(p_i) 以使得舍入数组 [Round_1(p_1),Round_2(p_2)...,Round_n(p_n)] 之和达到给定的目标值 target。每次舍入操作 Round_i(p_i) 可以是向下舍 Floor(p_i) 也可以是向上入 Ceil(p_i)。
//
// 如果舍入数组之和无论如何都无法达到目标值 target，就返回字符串 "-1"。否则，以保留到小数点后三位的字符串格式返回最小的舍入误差，其定义为 Σ |Round_i(p_i) - (p_i)|（ i 从 1 到 n ）。
//
// 示例 1：
//
// 输入：prices = ["0.700","2.800","4.900"], target = 8
// 输出："1.000"
// 解释：
// 使用 Floor，Ceil 和 Ceil 操作得到 (0.7 - 0) + (3 - 2.8) + (5 - 4.9) = 0.7 + 0.2 + 0.1 = 1.0 。
//
// 示例 2：
//
// 输入：prices = ["1.500","2.500","3.500"], target = 10
// 输出："-1"
// 解释：
// 达到目标是不可能的。
//
// 示例 3：
//
// 输入：prices = ["1.500","2.500","3.500"], target = 9
// 输出："1.500"
//
// 提示：
//
// - 1 <= prices.length <= 500
//
// - 表示价格的每个字符串 prices[i] 都代表一个介于 [0.0, 1000.0] 之间的实数，并且正好有 3 个小数位。
//
// - target 介于 0 和 1000000 之间。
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