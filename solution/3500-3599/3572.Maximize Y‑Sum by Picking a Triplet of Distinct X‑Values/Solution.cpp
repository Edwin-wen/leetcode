// clang-format off
// ============================================================================
// 3572. 选择不同 X 值三元组使 Y 值之和最大 - 方法一：排序 + 贪心 + 哈希表
// 【算法思路】
// 要使三个不同 x 值对应的 y 之和最大，贪心地应优先选择 y 值尽可能大的元素。
// 将 (x[i], y[i]) 配对后按 y 降序排序，依次扫描并用哈希集合 vis 记录已选过的 x 值；每遇到未出现过的 x 就将其 y 累加到答案，选满 3 个即返回，遍历结束不足 3 个则返回 -1。
// 【图示推演】
// 以 x = [1, 2, 1, 3, 2], y = [5, 3, 4, 6, 2] 为例：
// 配对并按 y 降序: [(3, 6), (1, 5), (1, 4), (2, 3), (2, 2)]
// 选 (3, 6) -> vis={3}, ans=6；选 (1, 5) -> vis={3, 1}, ans=11
// 跳过 (1, 4)（x=1 已选）；选 (2, 3) -> vis={3, 1, 2}, ans=14，选满 3 个返回 14。
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要开销在按 y 降序排序。
// 空间复杂度：O(n)，用于存储配对数组 arr。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxSumDistinctTriplet(vector<int>& x, vector<int>& y) {
        int n = x.size();
        vector<array<int, 2>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {x[i], y[i]};
        }
        // 将 (x[i], y[i]) 配对后按 y 值降序排序
        ranges::sort(arr, [](auto& a, auto& b) {
            return b[1] < a[1];
        });
        int ans = 0;
        unordered_set<int> vis;
        for (int i = 0; i < n; ++i) {
            int a = arr[i][0], b = arr[i][1];
            // 贪心选取未出现过的 x 对应的最大 y 值
            if (vis.insert(a).second) {
                ans += b;
                // 选满 3 个不同 x 值后立即返回最大和
                if (vis.size() == 3) {
                    return ans;
                }
            }
        }
        return -1;
    }
};
