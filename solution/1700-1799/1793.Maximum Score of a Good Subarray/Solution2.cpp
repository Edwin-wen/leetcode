// clang-format off
// ============================================================================
// 1793. 好子数组的最大分数 - 方法二：双指针
//
// 【题目描述】
// 给你一个整数数组 nums （下标从 0 开始）和一个整数 k 。
//
// 一个子数组 (i, j) 的 分数 定义为 min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1) 。一个 好 子数组的两个端点下标需要满足 i <= k <= j 。
//
// 请你返回 好 子数组的最大可能 分数 。
//
// 示例 1：
//
// 输入：nums = [1,4,3,7,4,5], k = 3
// 输出：15
// 解释：最优子数组的左右端点下标是 (1, 5) ，分数为 min(4,3,7,4,5) * (5-1+1) = 3 * 5 = 15 。
//
// 示例 2：
//
// 输入：nums = [5,5,4,5,4,1,1,1], k = 0
// 输出：20
// 解释：最优子数组的左右端点下标是 (0, 4) ，分数为 min(5,5,4,5,4) * (4-0+1) = 4 * 5 = 20 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 2 * 10^4
//
// - 0 <= k < nums.length
//
// 【算法思路】
// 好子数组必须包含下标 k，因此可从初始区间 [k, k] 出发，用双指针 leftIdx、rightIdx 向左右贪心扩展。
// 每次扩展使区间长度加 1，为让区间最小值 minNum 下降得尽可能慢，比较左邻 nums[leftIdx - 1] 与右邻 nums[rightIdx + 1]，优先向值较大的一侧扩展。
// 每扩展一步同步更新 minNum 与当前区间分数 minNum * (rightIdx - leftIdx + 1)，取全局最大值。
//
// 【图示推演】
// 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
//   初始 [3,3]: min=7, score=7
//   比较左邻 3 与右邻 4 -> 向右扩至 [3,4]: min=4, score=8
//   比较左邻 3 与右邻 5 -> 向右扩至 [3,5]: min=4, score=12
//   右边界到头，向左扩至 [2,5]: min=3, score=12 -> 再扩至 [1,5]: min=3, score=15
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针合计最多移动 n - 1 次。
// 空间复杂度：O(1)，仅使用常数级指针与统计变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        int maxScore = nums[k], minNum = nums[k]; // Base case.

        int leftIdx = k, rightIdx = k;

        // 从 [k, k] 出发双指针向两侧贪心扩展直至覆盖全数组
        while (0 < leftIdx || rightIdx < nums.size() - 1) {
            if (leftIdx == 0) { // Can only go right.
                rightIdx++;
                minNum = min(minNum, nums[rightIdx]);
            }

            else if (rightIdx == nums.size() - 1) { // Can only go left.
                leftIdx--;
                minNum = min(minNum, nums[leftIdx]);
            }

            else { // Can go bidirectional.
                // 优先向相邻元素更大的一侧扩展，使区间最小值下降尽可能慢
                if (nums[leftIdx - 1] >= nums[rightIdx + 1]) {
                    leftIdx--;
                    minNum = min(minNum, nums[leftIdx]);
                }

                else {
                    rightIdx++;
                    minNum = min(minNum, nums[rightIdx]);
                }
            }

            // 计算当前窗口得分并更新全局最大分数
            int score = minNum * (rightIdx + 1 - leftIdx);
            maxScore = max(maxScore, score);
        }

        return maxScore;
    }
};