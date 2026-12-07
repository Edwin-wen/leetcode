// clang-format off
// ============================================================================
// 3696. 不同单词间的最大距离 I - 方法一：一次遍历
//
// 【算法思路】
// 1. 最优的不同单词下标对 (i, j) 中，必然至少有一个端点位于数组首部 0 或尾部 n - 1（否则若 0 < i < j < n - 1，要么 words[0] != words[j] 距离更大，要么 words[0] == words[j] != words[i]，此时若 words[n-1] != words[i] 距离更大，否则 words[0] != words[n-1] 距离为 n 更大，均矛盾）。
// 2. 因此只需一次遍历数组，对每个位置 i 分别与首元素 words[0]（距离 i + 1）和尾元素 words[n - 1]（距离 n - i）比较，不同时更新最大距离。
//
// 【图示推演】
// 示例: words = [「a」, 「b」, 「c」, 「a」, 「a」], n = 5
//   i=0 (「a」): 与首尾均相同
//   i=1 (「b」): != words[0] -> ans=max(0, 2)=2; != words[4] -> ans=max(2, 5-1)=4
//   i=2 (「c」): != words[0] -> ans=max(4, 3)=4; != words[4] -> ans=max(4, 5-2)=4
//   最终返回 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(n * L)，其中 n 为数组长度，L 为单词最大长度。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxDistance(vector<string>& words) {
        int n = words.size();
        int ans = 0;
        // 遍历每个位置，分别与数组首尾元素比较
        for (int i = 0; i < n; ++i) {
            // 与首元素不同时，距离为 i - 0 + 1 = i + 1
            if (words[i] != words[0]) {
                ans = max(ans, i + 1);
            }
            // 与尾元素不同时，距离为 (n - 1) - i + 1 = n - i
            if (words[i] != words[n - 1]) {
                ans = max(ans, n - i);
            }
        }
        return ans;
    }
};
