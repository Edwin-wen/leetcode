// clang-format off
// ============================================================================
// 2611. 老鼠和奶酪 - 方法一：贪心 + 排序
// 【算法思路】
// 先假设全部奶酪都由第二只老鼠吃掉，再从中选出 k 块改由第一只老鼠吃掉。
// 第 i 块奶酪改分给第一只老鼠时，总得分的增量为 reward1[i] - reward2[i]。
// 为使总得分最大，将所有下标按 reward1[i] - reward2[i] 降序排序，前 k 个取 reward1，其余取 reward2 即可。
// 【图示推演】
// reward1 = [1, 1, 3, 4], reward2 = [4, 4, 1, 1], k = 2：
//   差值 diff = [-3, -3, 2, 3]
//   按差值降序排列下标 idx = [3, 2, 0, 1]
//   前 k=2 块由老鼠 1 吃: 4 + 3 = 7；其余由老鼠 2 吃: 4 + 4 = 8 -> 总分 15
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为奶酪数量。
// 空间复杂度：O(n)，用于存储下标数组及排序栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int miceAndCheese(vector<int>& reward1, vector<int>& reward2, int k) {
        int n = reward1.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        // 按下标对应的收益差 reward1[i] - reward2[i] 降序排序
        sort(idx.begin(), idx.end(), [&](int i, int j) { return reward1[j] - reward2[j] < reward1[i] - reward2[i]; });
        int ans = 0;
        for (int i = 0; i < k; ++i) {
            // 前 k 块收益差最大的奶酪分给第一只老鼠
            ans += reward1[idx[i]];
        }
        for (int i = k; i < n; ++i) {
            // 其余奶酪分给第二只老鼠
            ans += reward2[idx[i]];
        }
        return ans;
    }
};