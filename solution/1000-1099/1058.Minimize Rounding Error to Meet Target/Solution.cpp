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
public:
    string minimizeError(vector<string>& prices, int target) {
        int mi = 0;
        vector<double> arr;
        for (auto& p : prices) {
            double price = stod(p);
            // 累加所有价格向下取整后的总和 mi
            mi += (int) price;
            double d = price - (int) price;
            if (d > 0) {
                arr.push_back(d);
            }
        }
        // 若 target 超出全下取整与全上取整构成的闭区间，无解返回 「-1」
        if (target < mi || target > mi + arr.size()) {
            return "-1";
        }
        int d = target - mi;
        // 将非零小数部分降序排列，优先把较大的小数向上进位以减少总误差
        sort(arr.rbegin(), arr.rend());
        double ans = d;
        for (int i = 0; i < d; ++i) {
            // 上取整项的误差为 1 - arr[i]，初始 ans 已预置 d 个 1
            ans -= arr[i];
        }
        for (int i = d; i < arr.size(); ++i) {
            ans += arr[i];
        }
        string s = to_string(ans);
        return s.substr(0, s.find('.') + 4);
    }
};