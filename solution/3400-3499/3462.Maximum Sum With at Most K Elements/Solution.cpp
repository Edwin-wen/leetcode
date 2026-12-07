// clang-format off
// ============================================================================
// 3462. 提取至多 K 个元素的最大总和 - 方法一：贪心 + 优先队列（小根堆）
// 【算法思路】
// 1. 每行至多取 limits[i] 个元素，且总和要求最大，因此每行只需保留排序后最大的 limits[i] 个数作为候选。
// 2. 使用大小为 k 的小根堆维护全局最大的至多 k 个候选元素，超过 k 个时弹出堆顶最小值，最后累加堆中所有元素。
// 【图示推演】
// 以 grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3 为例：
//   第 0 行排序 [3,5,7]，取最大 2 个（7, 5）入小根堆 -> pq = [5, 7]
//   第 1 行排序 [2,6,8]，取 8 入堆 -> pq = [5, 7, 8]
//   再取 6 入堆 -> pq = [5, 6, 7, 8]，超出 k=3 弹出 5 -> pq = [6, 7, 8]
//   堆内元素之和：6 + 7 + 8 = 21
// 【复杂度分析】
// 时间复杂度：O(nm(log m + log k))，其中 n、m 为矩阵行列数；空间复杂度：O(k)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxSum(vector<vector<int>>& grid, vector<int>& limits, int k) {
        // 小根堆维护当前全局最大的至多 k 个元素
        priority_queue<int, vector<int>, greater<int>> pq;
        int n = grid.size();

        for (int i = 0; i < n; ++i) {
            vector<int> nums = grid[i];
            int limit = limits[i];
            // 对当前行升序排序，便于从末尾取最大的 limit 个数
            ranges::sort(nums);

            for (int j = 0; j < limit; ++j) {
                pq.push(nums[nums.size() - j - 1]);
                // 堆大小超过 k 时弹出当前最小值
                if (pq.size() > k) {
                    pq.pop();
                }
            }
        }

        long long ans = 0;
        while (!pq.empty()) {
            // 累加小根堆中保留的最大元素之和
            ans += pq.top();
            pq.pop();
        }

        return ans;
    }
};
