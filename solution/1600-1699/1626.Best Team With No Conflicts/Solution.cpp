// clang-format off
// ============================================================================
// 1626. 无矛盾的最佳球队 - 方法一：排序 + 动态规划
// 【算法思路】
// 无矛盾要求不能出现年龄较小者得分严格大于年龄较大者。将球员按 (score, age) 升序排序后，靠后的球员得分不低于靠前的球员，因此只需保证所选子序列的年龄单调不降即可无矛盾。
// 定义 f[i] 表示以第 i 名球员结尾的无矛盾球队最大总分：枚举 j < i，若 age[i] >= age[j] 则用 f[j] 更新 f[i]，最后加上 score[i]，答案为 max(f)。
// 【图示推演】
// 以 scores = [4,5,6,5], ages = [2,1,2,1] 为例，按 (score, age) 排序：
// arr = [(4,2), (5,1), (5,1), (6,2)]
// f[0]=4; f[1]=5（age 1<2 不能接 0）; f[2]=f[1]+5=10; f[3]=max(f[0],f[1],f[2])+6=16
// 最大得分 max(f) = 16
// 【复杂度分析】
// 时间复杂度：O(n^2)，排序 O(n log n)，两层循环 DP 耗时 O(n^2)。
// 空间复杂度：O(n)，存储排序数组与 DP 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int bestTeamScore(vector<int>& scores, vector<int>& ages) {
        int n = ages.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {scores[i], ages[i]};
        }
        // 按 (score, age) 升序排序，消除得分维度的约束
        sort(arr.begin(), arr.end());
        vector<int> f(n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 年龄不降时无矛盾，可从 f[j] 转移
                if (arr[i].second >= arr[j].second) {
                    f[i] = max(f[i], f[j]);
                }
            }
            // 加上当前球员自身得分
            f[i] += arr[i].first;
        }
        return *max_element(f.begin(), f.end());
    }
};