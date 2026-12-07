# ============================================================================
# 2736. 最大和查询 - 方法二：离线排序 + 单调栈 + 二分查找
#
# 【题目描述】
# 给你两个长度为 n 、下标从 0 开始的整数数组 nums1 和 nums2 ，另给你一个下标从 1 开始的二维数组 queries ，其中 queries[i] = [x_i, y_i] 。
#
# 对于第 i 个查询，在所有满足 nums1[j] >= x_i 且 nums2[j] >= y_i 的下标 j (0 <= j < n) 中，找出 nums1[j] + nums2[j] 的 最大值 ，如果不存在满足条件的 j 则返回 -1 。
#
# 返回数组 answer ，其中 answer[i] 是第 i 个查询的答案。
#
# 示例 1：
#
# 输入：nums1 = [4,3,1,2], nums2 = [2,4,9,5], queries = [[4,1],[1,3],[2,5]]
# 输出：[6,10,7]
# 解释：
# 对于第 1 个查询：x_i = 4 且 y_i = 1 ，可以选择下标 j = 0 ，此时 nums1[j] >= 4 且 nums2[j] >= 1 。nums1[j] + nums2[j] 等于 6 ，可以证明 6 是可以获得的最大值。
# 对于第 2 个查询：x_i = 1 且 y_i = 3 ，可以选择下标 j = 2 ，此时 nums1[j] >= 1 且 nums2[j] >= 3 。nums1[j] + nums2[j] 等于 10 ，可以证明 10 是可以获得的最大值。
# 对于第 3 个查询：x_i = 2 且 y_i = 5 ，可以选择下标 j = 3 ，此时 nums1[j] >= 2 且 nums2[j] >= 5 。nums1[j] + nums2[j] 等于 7 ，可以证明 7 是可以获得的最大值。
# 因此，我们返回 [6,10,7] 。
#
# 示例 2：
#
# 输入：nums1 = [3,2,5], nums2 = [2,3,4], queries = [[4,4],[3,2],[1,1]]
# 输出：[9,9,9]
# 解释：对于这个示例，我们可以选择下标 j = 2 ，该下标可以满足每个查询的限制。
#
# 示例 3：
#
# 输入：nums1 = [2,1], nums2 = [2,3], queries = [[3,3]]
# 输出：[-1]
# 解释：示例中的查询 x_i = 3 且 y_i = 3 。对于每个下标 j ，都只满足 nums1[j] < x_i 或者 nums2[j] < y_i 。因此，不存在答案。
#
# 提示：
#
# - nums1.length == nums2.length
#
# - n == nums1.length
#
# - 1 <= n <= 10^5
#
# - 1 <= nums1[i], nums2[i] <= 10^9
#
# - 1 <= queries.length <= 10^5
#
# - queries[i].length == 2
#
# - x_i == queries[i][1]
#
# - y_i == queries[i][2]
#
# - 1 <= x_i, y_i <= 10^9
#
# 【算法思路】
# 将查询按 x 降序、点对按 nums1 降序离线扫描；处理每个查询 (x, y) 前，将所有 nums1 >= x 的点对加入单调结构。
# 维护按 nums2 升序且 (nums1 + nums2) 严格递减的单调栈（若新点 nums2 更大且和更大，则弹出栈顶被支配的旧点）；查询时在栈上二分查找首个 nums2 >= y 的位置，其对应的和即为最大和。
#
# 【图示推演】
# 按 nums1 降序插入 (4,2,和6), (3,4,和7), (2,5,和7), (1,9,和10)：
#   插入(4,2,6) -> 栈: [(2,6)]
#   插入(3,4,7) -> 弹出(2,6), 栈: [(4,7)]
#   插入(2,5,7) -> 弹出(4,7), 栈: [(5,7)]
#   插入(1,9,10) -> 弹出(5,7), 栈: [(9,10)]
#   查询 y=3 -> 二分首项 nums2>=3 为 (9,10) -> 返回 10
#
# 【复杂度分析】
# 时间复杂度：O((n + m) log n + m log m)（最坏插入退化时取决于容器实现）。
# 空间复杂度：O(n + m)，排序数组与单调栈空间。
# ============================================================================

class Solution:
    def maximumSumQueries(
        self, nums1: list[int], nums2: list[int], queries: list[list[int]]
    ) -> list[int]:
        max_values = [-1] * len(queries)

        queries = [(query[0], query[1], idx) for idx, query in enumerate(queries)]
        # Process queries by descending x threshold and y threshold.
        queries.sort(key=lambda x: (-x[0], -x[1]))

        tuples: list[tuple[int, int]] = []  # Format: (num 1, num 2).
        for num_1, num_2 in zip(nums1, nums2):
            tuples.append((num_1, num_2))

        # Process queries by descending num 1 and num 2.
        # Sort by ascending num 1 and num 2 to pop from the back.
        tuples.sort(key=lambda x: (x[0], x[1]))

        stack: list[tuple[int, int]] = []  # Format: (num 2, sum).

        for query_1, query_2, query_idx in queries:
            # 将所有满足 nums1 >= x 的点对出队并维护单调栈
            while tuples and tuples[-1][0] >= query_1:  # Tuple's num 1 >= x threshold.
                num_1, num_2 = tuples.pop(-1)
                nums_sum = num_1 + num_2

                # 弹出栈顶 nums2 更小且和也不更优的无效候选
                while stack and stack[-1][0] < num_2 and stack[-1][1] <= nums_sum:
                    stack.pop(-1)  # Stack top isn't better than popped tuple.

                insertion_idx = bisect_left(stack, (num_2, nums_sum))

                if insertion_idx == len(stack):
                    stack.insert(insertion_idx, (num_2, nums_sum))

                elif stack[insertion_idx][1] < nums_sum:
                    stack.insert(insertion_idx, (num_2, nums_sum))

            # 二分查找首个 nums2 >= y 的候选点，其和即为最大和
            search_idx = bisect_left(stack, (query_2, 0))
            if search_idx < len(stack):
                max_values[query_idx] = stack[search_idx][1]

        return max_values
