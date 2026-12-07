// clang-format off
// ============================================================================
// 3424. 将数组变相同的最小代价 - 方法一：贪心 + 排序
//
// 【算法思路】
// 若不使用重排操作，直接按原位置将 arr[i] 调整为 brr[i]，总代价为 c1 = sum(|arr[i] - brr[i]|)。
// 若支付代价 k 执行一次重排（可视为切分成 n 个单元素子数组任意重排），由排序不等式可知，将 arr 与 brr 各自升序排序后按位配对可使元素差值之和最小，总代价为 c2 = k + sum(|sorted_arr[i] - sorted_brr[i]|)。
// 最终取 min(c1, c2) 即可。
//
// 【图示推演】
// 示例: arr = [-7, 9, 5], brr = [7, -2, -5], k = 2
//   不重排 c1 = |-7-7| + |9-(-2)| + |5-(-5)| = 14 + 11 + 10 = 35
//   排序后: arr = [-7, 5, 9], brr = [-5, -2, 7]
//   重排后 c2 = 2 + |-7-(-5)| + |5-(-2)| + |9-7| = 2 + 2 + 7 + 2 = 13
// 答案: min(35, 13) = 13
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)。
// 空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minCost(vector<int>& arr, vector<int>& brr, long long k) {
        // 计算两数组按当前顺序逐位对齐的绝对差值之和
        auto calc = [&](vector<int>& arr, vector<int>& brr) {
            long long ans = 0;
            for (int i = 0; i < arr.size(); ++i) {
                ans += abs(arr[i] - brr[i]);
            }
            return ans;
        };
        // 方案一：不重排直接逐位调整的代价 c1
        long long c1 = calc(arr, brr);
        ranges::sort(arr);
        ranges::sort(brr);
        // 方案二：支付重排代价 k 后各自排序再逐位对齐的代价 c2
        long long c2 = calc(arr, brr) + k;
        return min(c1, c2);
    }
};
