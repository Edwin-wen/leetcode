// clang-format off
// ============================================================================
// 3691. 最大子数组总值 II - 方法一：ST 表 + 优先队列
//
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个整数 k。
//
// 你必须从 nums 中选择 恰好 k 个 不同 的 子数组 nums[l..r]。子数组可以重叠，但同一个子数组（相同的 l 和 r）不能 被选择超过一次。
//
// 子数组 nums[l..r] 的 值 定义为：max(nums[l..r]) - min(nums[l..r])。
//
// 总值 是所有被选子数组的 值 之和。
//
// 返回你能实现的 最大 可能总值。
//
// 子数组 是数组中连续的 非空 元素序列。
//
// 示例 1:
//
// 输入: nums = [1,3,2], k = 2
//
// 输出: 4
//
// 解释:
//
// 一种最优的方法是：
//
// - 选择 nums[0..1] = [1, 3]。最大值为 3，最小值为 1，得到的值为 3 - 1 = 2。
//
// - 选择 nums[0..2] = [1, 3, 2]。最大值仍为 3，最小值仍为 1，所以值也是 3 - 1 = 2。
//
// 将它们相加得到 2 + 2 = 4。
//
// 示例 2:
//
// 输入: nums = [4,2,5,1], k = 3
//
// 输出: 12
//
// 解释:
//
// 一种最优的方法是：
//
// - 选择 nums[0..3] = [4, 2, 5, 1]。最大值为 5，最小值为 1，得到的值为 5 - 1 = 4。
//
// - 选择 nums[1..3] = [2, 5, 1]。最大值为 5，最小值为 1，所以值也是 4。
//
// - 选择 nums[2..3] = [5, 1]。最大值为 5，最小值为 1，所以值同样是 4。
//
// 将它们相加得到 4 + 4 + 4 = 12。
//
// 提示:
//
// - 1 <= n == nums.length <= 5 * 10^4
//
// - 0 <= nums[i] <= 10^9
//
// - 1 <= k <= min(10^5, n * (n + 1) / 2)
//
// 【算法思路】
// 1. 固定左端点 l 时，随着右端点 r 增大，区间 [l, r] 的最大值单调不减、最小值单调不增，因此子数组值 max - min 随 r 增大单调不减。
// 2. 由此可将所有子数组划分为 n 条单调递增序列（每条对应一个固定左端点 l），问题转化为从 n 条有序序列中选出前 k 大的值之和。
// 3. 预处理 ST 表实现 O(1) 区间最值查询；初始将每条序列的最大项 [l, n - 1] 放入最大堆，循环 k 次：每次弹出堆顶 (val, l, r) 累加到答案，若 r > l 则将同序列次大项 [l, r - 1] 入堆。
//
// 【图示推演】
// 示例: nums = [4, 2, 5, 1], k = 3
//   初始最大堆 (按 val 降序):
//     [0,3]:5-1=4, [1,3]:5-1=4, [2,3]:5-1=4, [3,3]:1-1=0
//   第 1 次弹出: [0,3] val=4 -> ans=4, 推入 [0,2](5-2=3)
//   第 2 次弹出: [1,3] val=4 -> ans=8, 推入 [1,2](5-2=3)
//   第 3 次弹出: [2,3] val=4 -> ans=12, 推入 [2,2](5-5=0)
//   返回 ans = 12
//
// 【复杂度分析】
// 时间复杂度：O((n + k) log n)，ST 表预处理 O(n log n)，堆初始化 O(n log n)，k 次弹出与压入耗时 O(k log n)。
// 空间复杂度：O(n log n)，ST 表占用 O(n log n) 空间，优先队列最多存储 n 个元素。
// ============================================================================
// clang-format on

class SparseTableRMQ {
public:
    int n;
    int maxLog;
    vector<vector<int>> fMax;
    vector<vector<int>> fMin;
    vector<int> lg;

    SparseTableRMQ(const vector<int>& data) {
        n = data.size();
        maxLog = 32 - __builtin_clz(n) + 1;
        fMax.assign(n, vector<int>(maxLog, 0));
        fMin.assign(n, vector<int>(maxLog, 0));
        lg.assign(n + 1, 0);

        for (int i = 2; i <= n; i++) {
            lg[i] = lg[i >> 1] + 1;
        }

        for (int i = 0; i < n; i++) {
            fMax[i][0] = data[i];
            fMin[i][0] = data[i];
        }

        // 倍增预处理 ST 表，维护各长度为 2^j 区间的最大值与最小值
        for (int j = 1; j < maxLog; j++) {
            for (int i = 0; i <= n - (1 << j); i++) {
                fMax[i][j] = max(fMax[i][j - 1], fMax[i + (1 << (j - 1))][j - 1]);
                fMin[i][j] = min(fMin[i][j - 1], fMin[i + (1 << (j - 1))][j - 1]);
            }
        }
    }

    // 利用 ST 表在 O(1) 时间内查询区间 [l, r] 的最大值
    int queryMax(int l, int r) {
        int k = lg[r - l + 1];
        return max(fMax[l][k], fMax[r - (1 << k) + 1][k]);
    }

    int queryMin(int l, int r) {
        int k = lg[r - l + 1];
        return min(fMin[l][k], fMin[r - (1 << k) + 1][k]);
    }
};

class Solution {
public:
    long long maxTotalValue(vector<int>& nums, int k) {
        int n = nums.size();
        SparseTableRMQ st(nums);
        auto cmp = [](const tuple<long long, int, int>& a, const tuple<long long, int, int>& b) {
            return get<0>(a) < get<0>(b);
        };
        priority_queue<tuple<long long, int, int>, vector<tuple<long long, int, int>>, decltype(cmp)> pq(cmp);

        // 将每个左端点 l 对应的最大区间 [l, n-1] 加入最大堆
        for (int l = 0; l < n; l++) {
            long long val = st.queryMax(l, n - 1) - st.queryMin(l, n - 1);
            pq.push({val, l, n - 1});
        }

        long long ans = 0;
        for (int i = 0; i < k; i++) {
            auto curr = pq.top();
            pq.pop();
            long long val = get<0>(curr);
            int l = get<1>(curr);
            int r = get<2>(curr);
            // 累加当前全局最大子数组值
            ans += val;
            // 若左端点固定时还能缩短右边界，则将次大区间 [l, r-1] 入堆
            if (r > l) {
                long long nextVal = st.queryMax(l, r - 1) - st.queryMin(l, r - 1);
                pq.push({nextVal, l, r - 1});
            }
        }
        return ans;
    }
};