// clang-format off
// ============================================================================
// 2386. 找出数组的第 K 大和 - 方法一：优先队列（小根堆）
// 【算法思路】
// 最大子序列和 mx 为所有正数之和；任意子序列和都等价于从 mx 中减去若干正数或加上若干负数（即减去若干绝对值），从而转化为求绝对值数组的第 k 小子序列和。
// 将绝对值升序排序后，用小根堆按非降序生成子序列和：初始压入 (0, 0)，每次弹出 (s, i) 后扩展两个后继状态——直接加上 nums[i]，或用 nums[i] 替换 nums[i-1]，弹出 k-1 次后堆顶即第 k 小的减去量。
// 【图示推演】
// 以 nums = [2, 4, -2], k = 5 为例：
//   mx = 2 + 4 = 6，绝对值排序得 [2, 2, 4]
//   小根堆弹出前 4 小的减去量：
//     1. (0, 0) -> 推入 (2, 1)
//     2. (2, 1) -> 推入 (4, 2), (2, 2)
//     3. (2, 2) -> 推入 (6, 3), (4, 3)
//     4. (4, 2) -> 推入 (8, 3), (6, 3)
//   此时堆顶为 4，第 5 大和 = mx - 4 = 6 - 4 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n + k log k)，排序耗时 O(n log n)，堆操作执行 O(k) 次。
// 空间复杂度：O(k)（不计排序栈空间 O(log n)），堆中最多存储 O(k) 个状态。
// ============================================================================
// clang-format on

class Solution {
public:
    long long kSum(vector<int>& nums, int k) {
        long long mx = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            if (nums[i] > 0) {
                // 累加所有正数得到最大子序列和 mx，负数取绝对值
                mx += nums[i];
            } else {
                nums[i] *= -1;
            }
        }
        // 将绝对值数组升序排序，便于按序生成子序列和
        sort(nums.begin(), nums.end());
        using pli = pair<long long, int>;
        priority_queue<pli, vector<pli>, greater<pli>> pq;
        pq.push({0, 0});
        while (--k) {
            auto p = pq.top();
            pq.pop();
            long long s = p.first;
            int i = p.second;
            if (i < n) {
                // 分支一：在当前子序列基础上选入 nums[i]
                pq.push({s + nums[i], i + 1});
                if (i) {
                    // 分支二：用 nums[i] 替换上一个选入的 nums[i-1]
                    pq.push({s + nums[i] - nums[i - 1], i + 1});
                }
            }
        }
        return mx - pq.top().first;
    }
};