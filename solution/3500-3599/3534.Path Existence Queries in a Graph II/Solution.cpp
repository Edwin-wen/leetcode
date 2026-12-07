// clang-format off
// ============================================================================
// 3534. 针对图的路径存在性查询 II - 方法一：排序 + 二分倍增
// 【题目描述】
// 给你一个整数 n，表示图中的节点数量，这些节点按从 0 到 n - 1 编号。
//
// 同时给你一个长度为 n 的整数数组 nums，以及一个整数 maxDiff。
//
// 如果满足 |nums[i] - nums[j]| <= maxDiff（即 nums[i] 和 nums[j] 的 绝对差 至多为 maxDiff），则节点 i 和节点 j 之间存在一条 无向边 。
//
// 此外，给你一个二维整数数组 queries。对于每个 queries[i] = [u_i, v_i]，找到节点 u_i 和节点 v_i 之间的 最短距离 。如果两节点之间不存在路径，则返回 -1。
//
// 返回一个数组 answer，其中 answer[i] 是第 i 个查询的结果。
//
// 注意：节点之间的边是无权重（unweighted）的。
//
// 示例 1：
//
// 输入: n = 5, nums = [1,8,3,4,2], maxDiff = 3, queries = [[0,3],[2,4]]
//
// 输出: [1,1]
//
// 解释:
//
// 生成的图如下：
//
// [图示见题面]
//
// | 查询 |
// | 最短路径 |
// | 最短距离 |
//
// | [0, 3] |
// | 0 → 3 |
// | 1 |
//
// | [2, 4] |
// | 2 → 4 |
// | 1 |
//
// 因此，输出为 [1, 1]。
//
// 示例 2：
//
// 输入: n = 5, nums = [5,3,1,9,10], maxDiff = 2, queries = [[0,1],[0,2],[2,3],[4,3]]
//
// 输出: [1,2,-1,1]
//
// 解释:
//
// 生成的图如下：
//
// [图示见题面]
//
// | 查询 |
// | 最短路径 |
// | 最短距离 |
//
// | [0, 1] |
// | 0 → 1 |
// | 1 |
//
// | [0, 2] |
// | 0 → 1 → 2 |
// | 2 |
//
// | [2, 3] |
// | 无 |
// | -1 |
//
// | [4, 3] |
// | 3 → 4 |
// | 1 |
//
// 因此，输出为 [1, 2, -1, 1]。
//
// 示例 3：
//
// 输入: n = 3, nums = [3,6,1], maxDiff = 1, queries = [[0,0],[0,1],[1,2]]
//
// 输出: [0,-1,-1]
//
// 解释:
//
// 由于以下原因，任意两个节点之间都不存在边：
//
// - 节点 0 和节点 1：|nums[0] - nums[1]| = |3 - 6| = 3 > 1
//
// - 节点 0 和节点 2：|nums[0] - nums[2]| = |3 - 1| = 2 > 1
//
// - 节点 1 和节点 2：|nums[1] - nums[2]| = |6 - 1| = 5 > 1
//
// 因此，不存在任何可以到达其他节点的节点，输出为 [0, -1, -1]。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^5
//
// - 0 <= maxDiff <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i] == [u_i, v_i]
//
// - 0 <= u_i, v_i < n
//
// 【算法思路】
// 将节点按值 nums[i] 升序排序后，从值较小的节点出发，每一步贪心跳到差值不超过 maxDiff 且值最大的节点即可得到最短路径。
// 使用双指针从右向左扫描，求出每个节点 i 一步最远能跳到的节点 f[i][0] = j，再通过倍增递推 f[i][k] = f[f[i][k-1]][k-1] 预处理跳 2^k 步到达的节点。
// 查询 (i, j) 时先保证 nums[i] <= nums[j]：若 i == j 返回 0，若 nums[i] == nums[j] 返回 1；否则从高位到低位倍增跳跃，保持 nums[f[i][k]] < nums[j]，最后再跳一步检查是否到达 nums[j]。
// 【图示推演】
// 以 nums = [5, 3, 1, 9, 10], maxDiff = 2 为例，排序后值序列为 (1,2), (3,1), (5,0), (9,3), (10,4)：
// 1. 一步最远跳：f[2][0]=1 (1->3), f[1][0]=0 (3->5), f[0][0]=0 (5->5), f[3][0]=4 (9->10)
// 2. 查询 (0, 2) 交换为 (2, 0)：nums[2]=1 < nums[0]=5
//    倍增跳 2^0=1 步：i=2 -> f[2][0]=1 (nums[1]=3 < 5), d=1
//    再跳 1 步 f[1][0]=0 (nums[0]=5 >= 5) -> 答案为 d + 1 = 2
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，排序与倍增预处理 O(n log n)，单次查询 O(log n)。
// 空间复杂度：O(n log n)，用于存储倍增表 f。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> pathExistenceQueries(int n, vector<int>& nums, int maxDiff, vector<vector<int>>& queries) {
        vector<pair<int, int>> pairs;
        for (int i = 0; i < n; i++) {
            pairs.emplace_back(nums[i], i);
        }
        sort(pairs.begin(), pairs.end());

        int m = 20;
        // f[i][k] 表示从节点 i 贪心跳 2^k 步到达的节点
        vector<vector<int>> f(n, vector<int>(m));
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            while (pairs[r].first - pairs[l].first > maxDiff) {
                r--;
            }
            // 双指针确定从 l 出发一步能到达的最右节点 r
            int i = pairs[l].second, j = pairs[r].second;
            f[i][0] = j;
            for (int k = 1; k < m; k++) {
                // 倍增递推：跳 2^k 步等于先跳 2^(k-1) 步再跳 2^(k-1) 步
                f[i][k] = f[f[i][k - 1]][k - 1];
            }
        }

        vector<int> ans;
        for (auto& q : queries) {
            int i = q[0], j = q[1];
            if (nums[i] > nums[j]) {
                swap(i, j);
            }
            if (i == j) {
                ans.push_back(0);
                continue;
            }
            if (nums[i] == nums[j]) {
                ans.push_back(1);
                continue;
            }
            int d = 0;
            for (int k = m - 1; k >= 0; k--) {
                if (nums[f[i][k]] < nums[j]) {
                    d |= 1 << k;
                    i = f[i][k];
                // 若跳 2^k 步后值仍严格小于 nums[j]，则贪心执行该跳跃并累加步数
                }
            }
            if (nums[f[i][0]] < nums[j]) {
                ans.push_back(-1);
            } else {
                ans.push_back(d + 1);
            }
        }
        return ans;
    }
};