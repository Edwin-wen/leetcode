# ============================================================================
# 315. 计算右侧小于当前元素的个数 - 方法三：归并排序统计右侧较小元素
#
# 【题目描述】
# 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
#
# 示例 1：
#
# 输入：nums = [5,2,6,1]
# 输出：[2,1,1,0]
# 解释：
# 5 的右侧有 2 个更小的元素 (2 和 1)
# 2 的右侧仅有 1 个更小的元素 (1)
# 6 的右侧有 1 个更小的元素 (1)
# 1 的右侧有 0 个更小的元素
#
# 示例 2：
#
# 输入：nums = [-1]
# 输出：[0]
#
# 示例 3：
#
# 输入：nums = [-1,-1]
# 输出：[0,0]
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - -10^4 <= nums[i] <= 10^4
#
# 【算法思路】
# 将原数组每个元素包装为 (数值, 原始下标) 二元组，执行升序归并排序。在合并左右两个有序子区间时：
# 设 leftIdx 指向左半有序段，rightIdx 指向右半有序段（右半段起点为 splitIdx 或 mid + 1）。
# 每当左半段当前元素不大于右半段当前元素（或右半段已全部并入缓冲）而将左半段元素放入结果时，右半段中「已经提前并入缓冲的那部分元素」均严格小于该左侧元素，且原位置都在它的右侧，因此将这些右侧已消耗元素个数累加到该左侧元素原始下标对应的计数中。
#
# 【图示推演】
# 示例：[(5,0), (2,1), (6,2), (1,3)]
# 分治左 [(5,0),(2,1)] -> 合并时 2<5 先入缓冲，随后 5 入缓冲时右侧已消耗 1 个 -> cnt[0]+=1 -> 序为 [(2,1),(5,0)]
# 分治右 [(6,2),(1,3)] -> 合并时 1<6 先入缓冲，随后 6 入缓冲时右侧已消耗 1 个 -> cnt[2]+=1 -> 序为 [(1,3),(6,2)]
# 总合并 [(2,1),(5,0)] 与 [(1,3),(6,2)]: 1 先入; 2 入时右已消耗 1 -> cnt[1]+=1; 5 入时右已消耗 1 -> cnt[0]+=1 -> 最终 [2,1,1,0]
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，标准归并排序时间复杂度。
# - 空间复杂度：O(n)，归并辅助缓存数组与递归栈占线性空间。
#
# 【语言实现说明】
# Python 版本在每层归并时通过切片构造新列表返回，而非像 C++╱Go 那样复用全局预分配缓冲区。
# ============================================================================

class Solution:
    def countSmaller(self, nums: list[int]) -> list[int]:
        self.right_smaller_counts = [0] * len(nums)

        nums_indices = [(num, idx) for idx, num in enumerate(nums)]
        self.merge_sort(nums_indices)

        return self.right_smaller_counts

    def combine_arrays(
        self,
        left_nums_indices: list[tuple[int, int]],
        right_nums_indices: list[tuple[int, int]],
    ) -> list[tuple[int, int]]:
        merged_nums_indices: list[tuple[int, int]] = []
        left_idx, right_idx = 0, 0

        while left_idx < len(left_nums_indices) and right_idx < len(right_nums_indices):
            # 左侧元素不大于右侧元素时，右侧已归并的 right_idx 个元素均严格小于它
            if left_nums_indices[left_idx][0] <= right_nums_indices[right_idx][0]:
                # Iterated left side element finalizes its right smaller count.
                left_num_idx = left_nums_indices[left_idx][1]
                self.right_smaller_counts[left_num_idx] += right_idx

                merged_nums_indices.append(left_nums_indices[left_idx])
                left_idx += 1
                continue

            merged_nums_indices.append(right_nums_indices[right_idx])
            right_idx += 1

        while left_idx < len(left_nums_indices):
            # Iterated left side element finalizes its right smaller count.
            left_num_idx = left_nums_indices[left_idx][1]
            # 右侧已全部归并完毕，剩余左侧元素对整个右子数组长度产生贡献
            self.right_smaller_counts[left_num_idx] += len(right_nums_indices)

            merged_nums_indices.append(left_nums_indices[left_idx])
            left_idx += 1

        while right_idx < len(right_nums_indices):
            merged_nums_indices.append(right_nums_indices[right_idx])
            right_idx += 1

        return merged_nums_indices

    def merge_sort(self, nums_indices: list[tuple[int, int]]) -> list[tuple[int, int]]:
        if len(nums_indices) == 1:
            return nums_indices  # Single element.

        split_idx = len(nums_indices) // 2

        # 二分拆分子数组递归排序并统计逆序贡献
        left_nums_indices = self.merge_sort(nums_indices[:split_idx])
        right_nums_indices = self.merge_sort(nums_indices[split_idx:])

        return self.combine_arrays(left_nums_indices, right_nums_indices)
