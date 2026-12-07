// clang-format off
// ============================================================================
// 2611. 老鼠和奶酪 - 方法二：贪心 + 原地排序
// 【算法思路】
// 先累加所有 reward2[i] 作为初始总分，同时将差值 reward1[i] - reward2[i] 原地写回 reward1[i]。
// 随后将 reward1 降序排序，把最大的 k 个差值累加到总分中，省去额外的下标映射数组。
// 【图示推演】
// reward1 = [1, 1, 3, 4], reward2 = [4, 4, 1, 1], k = 2：
//   初始总分 sum(reward2) = 10，原地更新 reward1 = [-3, -3, 2, 3]
//   降序排序后 reward1 = [3, 2, -3, -3]
//   加上前 k=2 个最大差值: 10 + 3 + 2 = 15
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为奶酪数量。
// 空间复杂度：O(log n)，原地排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int miceAndCheese(vector<int>& reward1, vector<int>& reward2, int k) {
        int n = reward1.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 先默认全由第二只老鼠吃，并将差值原地存入 reward1
            ans += reward2[i];
            reward1[i] -= reward2[i];
        }
        // 降序排序差值，累加最大的 k 个差值
        sort(reward1.rbegin(), reward1.rend());
        ans += accumulate(reward1.begin(), reward1.begin() + k, 0);
        return ans;
    }
};