// clang-format off
// ============================================================================
// 768. 最多能完成排序的块 II - 方法二：前缀最大值 + 后缀最小值
//
// 【题目描述】
// 给你一个整数数组 arr 。
//
// 将 arr 分割成若干 块 ，并将这些块分别进行排序。之后再连接起来，使得连接的结果和按升序排序后的原数组相同。
//
// 返回能将数组分成的最多块数？
//
// 示例 1：
//
// 输入：arr = [5,4,3,2,1]
// 输出：1
// 解释：
// 将数组分成2块或者更多块，都无法得到所需的结果。
// 例如，分成 [5, 4], [3, 2, 1] 的结果是 [4, 5, 1, 2, 3]，这不是有序的数组。
//
// 示例 2：
//
// 输入：arr = [2,1,3,4,4]
// 输出：4
// 解释：
// 可以把它分成两块，例如 [2, 1], [3, 4, 4]。
// 然而，分成 [2, 1], [3], [4], [4] 可以得到最多的块数。
//
// 提示：
//
// - 1 <= arr.length <= 2000
//
// - 0 <= arr[i] <= 10^8
//
// 【算法思路】
// 在索引 idx (1 <= idx < n) 处切分数组为左右两部分，当且仅当左侧最大值 <= 右侧最小值，即 prefixMaxs[idx - 1] <= suffixMin[idx]。
// 先从左到右预处理前缀最大值数组 prefixMaxs，再从右到左滚动维护后缀最小值 suffixMin。
// 整段数组至少构成 1 块，因此初始块数为 1，每遇到一个满足 prefixMaxs[idx - 1] <= suffixMin[idx] 的合法切点就将答案加 1。
//
// 【图示推演】
// 示例：arr = [2, 1, 3, 4, 4]
// prefixMaxs = [2, 2, 3, 4, 4]
// 从右向左扫 idx = 4..1 维护 suffixMin：
// idx=4: suffixMin=4, prefixMaxs[3]=4 <= 4 -> 切点+1 (chunks=2)
// idx=3: suffixMin=4, prefixMaxs[2]=3 <= 4 -> 切点+1 (chunks=3)
// idx=2: suffixMin=3, prefixMaxs[1]=2 <= 3 -> 切点+1 (chunks=4)
// idx=1: suffixMin=1, prefixMaxs[0]=2 > 1  -> 不可切 -> 最终返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(n)，前后各一次线性遍历。
// - 空间复杂度：O(n)，需要存储长度为 n 的前缀最大值数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxChunksToSorted(vector<int>& arr) {
        // 预处理前缀最大值数组 prefixMaxs[i] = max(arr[0..i])
        vector<int> prefixMaxs; // Max of each arr[:i + 1]. 0 <= i < arr.size().

        for (const auto& num : arr) {
            if (prefixMaxs.empty()) {
                prefixMaxs.push_back(num);
                continue;
            }

            prefixMaxs.push_back(max(prefixMaxs.back(), num));
        }

        // 整个数组至少为 1 块，并从右向左滚动维护后缀最小值 suffixMin
        int maxChunks = 1; // Base case.
        int suffixMin = arr.back(); // Min of arr[i:]. 0 <= i < arr.size().

        for (int idx = arr.size() - 1; idx >= 1; idx--) {
            if (arr[idx] < suffixMin)
                suffixMin = arr[idx];

            // 若 idx 左侧最大值不大于右侧最小值，则 idx 是一个合法分割点
            if (prefixMaxs[idx - 1] <= suffixMin)
                maxChunks++;
        }

        return maxChunks;
    }
};