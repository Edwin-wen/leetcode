// clang-format off
// ============================================================================
// 4051. 统计遥远子数组的数目 - 方法一：前缀和 + 树状数组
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
    private final int n;
    private final long[] c;

    BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new long[n + 1];
    }

    // 树状数组单点更新，维护离散化值域频次
    void update(int x, long delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    // 树状数组前缀查询，统计不超过 x 的前缀和个数
    long query(int x) {
        long s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public long distantSubarrays(int[] nums, int goal, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
        }

        long[] st = s.clone();
        Arrays.sort(st);

        // 初始化答案为所有非空子数组的总数
        long ans = (long) n * (n + 1) / 2;
        BinaryIndexedTree bit = new BinaryIndexedTree(st.length + 1);

        for (long v : s) {
            // 计算不遥远子数组要求 s[L] 落入的闭区间 [a, b]
            long a = v - goal - k + 1L;
            long b = v - goal + k - 1L;

            int l = lowerBound(st, a) + 1;
            int r = lowerBound(st, b + 1);

            if (l <= r) {
                // 减去区间 [l, r] 内已出现的前缀和数量
                ans -= bit.query(r) - bit.query(l - 1);
            }

            // 将当前前缀和 v 插入树状数组
            bit.update(lowerBound(st, v) + 1, 1);
        }

        return ans;
    }

    private int lowerBound(long[] nums, long target) {
        int l = 0;
        int r = nums.length;

        while (l < r) {
            int m = (l + r) >>> 1;
            if (nums[m] < target) {
                l = m + 1;
            } else {
                r = m;
            }
        }

        return l;
    }
}