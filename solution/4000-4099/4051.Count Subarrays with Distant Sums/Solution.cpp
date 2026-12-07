// clang-format off
// ============================================================================
// 4051. 统计遥远子数组的数目 - 方法一：前缀和 + 树状数组
// 【题目描述】
// 给你一个整数数组 nums ，以及两个整数 goal 和 k 。
//
// 如果一个 子数组 nums[i..j] 满足其元素和与 goal 之间的 绝对差至少 为 k ，则称其为 遥远的 。
//
// 返回 遥远的 子数组的数量。
//
// 子数组 是数组中连续的非空元素序列。
//
// 示例 1：
//
// 输入： nums = [1,2,1], goal = 4, k = 1
//
// 输出： 5
//
// 解释：
//
// 对于 k = 1 ，遥远的子数组为：
//
// | i |
// | j |
// | nums[i..j] |
// | 元素和 |
// | abs(sum - goal) |
//
// | 0 |
// | 0 |
// | [1] |
// | 1 |
// | 3 |
//
// | 1 |
// | 1 |
// | [2] |
// | 2 |
// | 2 |
//
// | 2 |
// | 2 |
// | [1] |
// | 1 |
// | 3 |
//
// | 0 |
// | 1 |
// | [1, 2] |
// | 3 |
// | 1 |
//
// | 1 |
// | 2 |
// | [2, 1] |
// | 3 |
// | 1 |
//
// 因此，答案为 5。
//
// 示例 2：
//
// 输入： nums = [2,-1,3], goal = 2, k = 2
//
// 输出： 2
//
// 解释：
//
// 对于 k = 2 ，遥远的子数组为：
//
// | i |
// | j |
// | nums[i..j] |
// | 元素和 |
// | abs(sum - goal) |
//
// | 1 |
// | 1 |
// | [-1] |
// | -1 |
// | 3 |
//
// | 0 |
// | 2 |
// | [2, -1, 3] |
// | 4 |
// | 2 |
//
// 因此，答案为 2。
//
// 示例 3：
//
// 输入： nums = [-3,1,2], goal = 0, k = 3
//
// 输出： 2
//
// 解释：
//
// 对于 k = 3 ，遥远的子数组为：
//
// | i |
// | j |
// | nums[i..j] |
// | 元素和 |
// | abs(sum - goal) |
//
// | 0 |
// | 0 |
// | [-3] |
// | -3 |
// | 3 |
//
// | 1 |
// | 2 |
// | [1, 2] |
// | 3 |
// | 3 |
//
// 因此，答案为 2。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
// - -10^9 <= goal <= 10^9
//
// - 0 <= k <= 10^9
//
// 【算法思路】
// 利用补集思想：总非空子数组数为 n*(n+1)/2，统计不满足遥远条件的子数组，即 |s[R] - s[L] - goal| < k，等价于 s[L] 落在闭区间 [s[R] - goal - k + 1, s[R] - goal + k - 1]。
// 将前缀和数组排序用于离散化，从左到右枚举前缀和 v = s[R]：先用二分定位区间边界 [l, r]，在树状数组中查询已插入前缀和落在该区间内的数量并从答案中减去，再将 v 插入树状数组。
// 【图示推演】
// 示例: nums = [1, 2, 1], goal = 4, k = 1, 总子数组数 = 3*4/2 = 6
// 前缀和 s = [0, 1, 3, 4], 排序离散化 st = [0, 1, 3, 4]
// v=0: 查 [-4,-4] 得0, 插入0 | v=1: 查 [-3,-3] 得0, 插入1
// v=3: 查 [-1,-1] 得0, 插入3 | v=4: 查 [0,0] 得1 (s[0]=0), ans=6-1=5, 插入4
// 不遥远子数组仅 [1,2,1] (和为4, |4-4|=0<1), 最终返回 5
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    int n;
    vector<long long> c;

public:
    BinaryIndexedTree(int n)
        : n(n)
        , c(n + 1) {}

    // 树状数组单点更新：沿 lowbit 向上累加 delta
    void update(int x, long long delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    // 树状数组前缀查询：沿 lowbit 向下累加前缀和
    long long query(int x) {
        long long s = 0;
        while (x) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
};

class Solution {
public:
    long long distantSubarrays(vector<int>& nums, int goal, int k) {
        int n = nums.size();
        vector<long long> s(n + 1);

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
        }

        vector<long long> st = s;
        sort(st.begin(), st.end());

        // 初始化答案为全部非空子数组总数，再减去不遥远子数组
        long long ans = 1LL * n * (n + 1) / 2;
        BinaryIndexedTree bit(st.size() + 1);

        for (long long v : s) {
            // 计算不遥远条件对应的左端前缀和闭区间 [a, b]
            long long a = v - goal - k + 1LL;
            long long b = v - goal + k - 1LL;

            int l = lower_bound(st.begin(), st.end(), a) - st.begin() + 1;
            int r = lower_bound(st.begin(), st.end(), b + 1) - st.begin();

            if (l <= r) {
                // 减去已插入前缀和中落在离散化区间 [l, r] 内的个数
                ans -= bit.query(r) - bit.query(l - 1);
            }

            int pos = lower_bound(st.begin(), st.end(), v) - st.begin() + 1;
            // 将当前前缀和 v 插入树状数组供后续右端点查询
            bit.update(pos, 1);
        }

        return ans;
    }
};