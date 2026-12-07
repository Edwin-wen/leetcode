// clang-format off
// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法三：归并排序统计右侧较小元素
//
// 【题目描述】
// 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
//
// 示例 1：
//
// 输入：nums = [5,2,6,1]
// 输出：[2,1,1,0]
// 解释：
// 5 的右侧有 2 个更小的元素 (2 和 1)
// 2 的右侧仅有 1 个更小的元素 (1)
// 6 的右侧有 1 个更小的元素 (1)
// 1 的右侧有 0 个更小的元素
//
// 示例 2：
//
// 输入：nums = [-1]
// 输出：[0]
//
// 示例 3：
//
// 输入：nums = [-1,-1]
// 输出：[0,0]
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 将原数组每个元素包装为 (数值, 原始下标) 二元组，执行升序归并排序。在合并左右两个有序子区间时：
// 设 leftIdx 指向左半有序段，rightIdx 指向右半有序段（右半段起点为 splitIdx 或 mid + 1）。
// 每当左半段当前元素不大于右半段当前元素（或右半段已全部并入缓冲）而将左半段元素放入结果时，右半段中「已经提前并入缓冲的那部分元素」均严格小于该左侧元素，且原位置都在它的右侧，因此将这些右侧已消耗元素个数累加到该左侧元素原始下标对应的计数中。
//
// 【图示推演】
// 示例：[(5,0), (2,1), (6,2), (1,3)]
// 分治左 [(5,0),(2,1)] -> 合并时 2<5 先入缓冲，随后 5 入缓冲时右侧已消耗 1 个 -> cnt[0]+=1 -> 序为 [(2,1),(5,0)]
// 分治右 [(6,2),(1,3)] -> 合并时 1<6 先入缓冲，随后 6 入缓冲时右侧已消耗 1 个 -> cnt[2]+=1 -> 序为 [(1,3),(6,2)]
// 总合并 [(2,1),(5,0)] 与 [(1,3),(6,2)]: 1 先入; 2 入时右已消耗 1 -> cnt[1]+=1; 5 入时右已消耗 1 -> cnt[0]+=1 -> 最终 [2,1,1,0]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，标准归并排序时间复杂度。
// - 空间复杂度：O(n)，归并辅助缓存数组与递归栈占线性空间。
// ============================================================================
// clang-format on

class Solution {
private:
    vector<int> rightSmallerCounts;
    vector<pair<int, int>> buffer;

    void combineArrays(
        vector<pair<int, int>>& numsIndices, int leftBound, int splitIdx, int rightBound) {
        // Left side array = numsIndices[leftBound: splitIdx].
        // Right side array = numsIndices[splitIdx: rightBound + 1].
        int leftIdx = leftBound, rightIdx = splitIdx;
        int bufferIdx = leftBound;

        while (leftIdx < splitIdx && rightIdx <= rightBound) {
            // 左侧元素不大于右侧元素时，右侧已并入缓冲的元素均严格更小且位于原数组右侧
            if (numsIndices[leftIdx].first <= numsIndices[rightIdx].first) {
                // Iterated left side element finalizes its right smaller count.
                int leftNumIdx = numsIndices[leftIdx].second;
                rightSmallerCounts[leftNumIdx] += rightIdx - splitIdx;

                buffer[bufferIdx++] = numsIndices[leftIdx++];
            }

            else
                buffer[bufferIdx++] = numsIndices[rightIdx++];
        }

        while (leftIdx < splitIdx) {
            // Iterated left side element finalizes its right smaller count.
            int leftNumIdx = numsIndices[leftIdx].second;
            // 右侧耗尽后剩余左侧元素都大于整个右子数组，累加全部右子数组长度
            rightSmallerCounts[leftNumIdx] += rightIdx - splitIdx;

            buffer[bufferIdx++] = numsIndices[leftIdx++];
        }

        while (rightIdx <= rightBound)
            buffer[bufferIdx++] = numsIndices[rightIdx++];

        for (int idx = leftBound; idx <= rightBound; idx++)
            numsIndices[idx] = buffer[idx]; // Put buffer data back to original array.
    }

    void mergeSort(vector<pair<int, int>>& numsIndices, int leftBound, int rightBound) {
        if (leftBound == rightBound) return; // Single element.

        // Plus 1: ensure splitIdx > leftBound.
        int splitIdx = (leftBound + rightBound + 1) / 2;

        mergeSort(numsIndices, leftBound, splitIdx - 1);
        mergeSort(numsIndices, splitIdx, rightBound);

        combineArrays(numsIndices, leftBound, splitIdx, rightBound);
    }

public:
    vector<int> countSmaller(vector<int>& nums) {
        // 预分配全局归并缓冲 buffer，避免递归过程频繁申请内存
        buffer.resize(nums.size()); // Against memory explosions.

        vector<pair<int, int>> numsIndices(nums.size());
        for (int idx = 0; idx < nums.size(); idx++)
            numsIndices[idx] = {nums[idx], idx};

        rightSmallerCounts.assign(nums.size(), 0);
        mergeSort(numsIndices, 0, nums.size() - 1);
        return rightSmallerCounts;
    }
};