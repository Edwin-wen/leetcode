// clang-format off
// ============================================================================
// 1040. 移动石子直到连续 II - 方法一：排序 + 分类讨论 + 双指针
//
// 【算法思路】
// 先对 stones 升序排序。最大步数 mx：第一步只能移动最左或最右端点石子，会永久损失 stones[0]~stones[1] 或 stones[n-2]~stones[n-1] 之间的空位，此后每次可恰好消耗 1 个空位，故 mx = max(stones[n-1]-stones[1]+1, stones[n-2]-stones[0]+1) - (n-1)。
// 最小步数 mi：用滑动窗口 [i, j] 维护跨度不超过 n 的区间（stones[j] - stones[i] + 1 <= n），窗口外剩余 n - (j - i + 1) 颗石子需移入；特判窗口内已有 n-1 颗连续石子且外部仅剩 1 颗时，因不能移到端点位置，必须移动 2 步。
//
// 【图示推演】
// 示例：stones = [6, 5, 4, 3, 10] -> 排序 [3, 4, 5, 6, 10], n=5
// 最大步数：max(10-4+1, 6-3+1) - 4 = 7 - 4 = 3
// 滑窗 [3,4,5,6]：窗口含 n-1=4 颗且跨度 6-3=3=n-2（连续），特判需 2 步
// 故返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序耗时 O(n log n)，双指针滑动窗口耗时 O(n)。
// - 空间复杂度：O(log n)，排序递归栈所需空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> numMovesStonesII(vector<int>& stones) {
        sort(stones.begin(), stones.end());
        int n = stones.size();
        int mi = n;
        // 最大移动次数：首次放弃左右两侧较小的端点空隙，其余空位逐一填满
        int mx = max(stones[n - 1] - stones[1] + 1, stones[n - 2] - stones[0] + 1) - (n - 1);
        for (int i = 0, j = 0; j < n; ++j) {
            // 维护跨度不超过 n 的滑动窗口 [i, j]
            while (stones[j] - stones[i] + 1 > n) {
                ++i;
            }
            // 特判：已有 n-1 颗石子连续，最后 1 颗无法一步就位，至少需 2 步
            if (j - i + 1 == n - 1 && stones[j] - stones[i] == n - 2) {
                mi = min(mi, 2);
            } else {
                mi = min(mi, n - (j - i + 1));
            }
        }
        return {mi, mx};
    }
};