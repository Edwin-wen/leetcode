// clang-format off
// ============================================================================
// 2736. 最大和查询 - 方法二：离线排序 + 单调栈 + 二分查找
//
// 【算法思路】
// 将查询按 x 降序、点对按 nums1 降序离线扫描；处理每个查询 (x, y) 前，将所有 nums1 >= x 的点对加入单调结构。
// 维护按 nums2 升序且 (nums1 + nums2) 严格递减的单调栈（若新点 nums2 更大且和更大，则弹出栈顶被支配的旧点）；查询时在栈上二分查找首个 nums2 >= y 的位置，其对应的和即为最大和。
//
// 【图示推演】
// 按 nums1 降序插入 (4,2,和6), (3,4,和7), (2,5,和7), (1,9,和10)：
//   插入(4,2,6) -> 栈: [(2,6)]
//   插入(3,4,7) -> 弹出(2,6), 栈: [(4,7)]
//   插入(2,5,7) -> 弹出(4,7), 栈: [(5,7)]
//   插入(1,9,10) -> 弹出(5,7), 栈: [(9,10)]
//   查询 y=3 -> 二分首项 nums2>=3 为 (9,10) -> 返回 10
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)（最坏插入退化时取决于容器实现）。
// 空间复杂度：O(n + m)，排序数组与单调栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> maximumSumQueries(vector<int>& nums1, vector<int>& nums2, vector<vector<int>>& queries) {
        vector<int> maxValues(queries.size(), -1);

        vector<vector<int>> queriesIndices;
        for (int idx = 0; idx < queries.size(); idx++)
            queriesIndices.push_back({queries[idx][0], queries[idx][1], idx});

        // Process queries by descending x threshold and y threshold.
        // Sort ascendingly and later pop from the back.
        sort(queriesIndices.begin(), queriesIndices.end());

        vector<pair<int, int>> numsPairs; // Format: {num 1, num 2}.
        for (int idx = 0; idx < nums2.size(); idx++)
            numsPairs.push_back({nums1[idx], nums2[idx]});

        // Process queries by descending num 1 and num 2.
        // Sort by ascending num 1 and num 2 to pop from the back.
        sort(numsPairs.begin(), numsPairs.end());

        deque<pair<int, int>> stack; // Format: {num 2, sum}.

        while (!queriesIndices.empty()) {
            int queryOne = queriesIndices.back()[0];
            int queryTwo = queriesIndices.back()[1];
            int queryIdx = queriesIndices.back()[2];
            queriesIndices.pop_back();

            // Pair's num 1 >= x threshold.
            // 将所有满足 nums1 >= x 的点对出队并维护单调栈
            while (!numsPairs.empty() && numsPairs.back().first >= queryOne) {
                auto [numOne, numTwo] = numsPairs.back();
                numsPairs.pop_back();
                int numsSum = numOne + numTwo;

                // 弹出栈顶 nums2 更小且和也不更优的无效候选
                while (!stack.empty() and stack.back().first < numTwo and stack.back().second <= numsSum)
                    stack.pop_back(); // Stack top isn't better than popped pair.

                pair<int, int> targetPair = {numTwo, numsSum};
                int insertion_idx = lower_bound(stack.begin(), stack.end(), targetPair) - stack.begin();

                if (insertion_idx == stack.size())
                    stack.insert(stack.begin() + insertion_idx, targetPair);

                else if (stack[insertion_idx].second < numsSum)
                    stack.insert(stack.begin() + insertion_idx, targetPair);
            }

            pair<int, int> queryNumTwoPair = {queryTwo, 0};

            // 二分查找首个 nums2 >= y 的候选点，其和即为最大和
            int search_idx = lower_bound(stack.begin(), stack.end(), queryNumTwoPair) - stack.begin();
            if (search_idx < stack.size())
                maxValues[queryIdx] = stack[search_idx].second;
        }

        return maxValues;
    }
};