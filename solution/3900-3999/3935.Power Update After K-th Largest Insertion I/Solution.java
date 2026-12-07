// clang-format off
// ============================================================================
// 3935. 插入后第 K 大更新的幂 I - 方法一：两个有序集合
//
// 【算法思路】
// 维护两个有序集合 l 和 r，使得 l 中所有元素都不大于 r 中所有元素，且 r 恰好保存当前最大的 k 个元素。
// 每次查询先将 val 插入 r，再将 r 中最小元素移入 l 以维持有序划分，随后根据 r 的大小与 k 的差值在 l、r 间搬运极值元素直至 |r| == k。此时 r 的最小值即为第 k 大元素 x，用快速幂计算 p = p^x mod (10^9 + 7)。
//
// 【图示推演】
// 示例：nums = [2], p = 4, queries = [[3,1], [1,2]]
// 初始：l = {}, r = {2}
// 查询 [3,1]：插入 3 到 r -> {2,3}；移最小 2 到 l -> l={2}, r={3}；|r|=1==k -> x=3, p=4^3=64
// 查询 [1,2]：插入 1 到 r -> {1,3}；移最小 1 到 l -> l={1,2}, r={3}；|r|<2 移 l 最大 2 到 r -> l={1}, r={2,3}；x=2, p=64^2=4096
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log(n + m))，其中 n、m 分别为 nums 和 queries 的长度，相邻 k 差小于 10 保证每次调整搬运次数为常数。
// 空间复杂度：O(n + m)，两个有序集合共存储所有元素。
// ============================================================================
// clang-format on

class Solution {
    private void add(TreeMap<Integer, Integer> t, int x) {
        t.merge(x, 1, Integer::sum);
    }

    private void remove(TreeMap<Integer, Integer> t, int x) {
        int v = t.get(x);

        if (v == 1) {
            t.remove(x);
        } else {
            t.put(x, v - 1);
        }
    }

    // 快速幂计算 a^b mod m
    private long qpow(long a, int b, int mod) {
        long ans = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                ans = ans * a % mod;
            }

            a = a * a % mod;
            b >>= 1;
        }

        return ans;
    }

    public List<Integer> powerUpdate(int[] nums, int p, int[][] queries) {
        TreeMap<Integer, Integer> l = new TreeMap<>();
        TreeMap<Integer, Integer> r = new TreeMap<>();

        int sz1 = 0, sz2 = nums.length;

        for (int x : nums) {
            add(r, x);
        }

        int mod = 1_000_000_007;

        List<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int val = q[0];
            int k = q[1];

            // 将 val 加入 r 后把 r 最小值移到 l，维持左右有序划分
            add(r, val);
            ++sz2;

            int v = r.firstKey();

            remove(r, v);
            --sz2;

            add(l, v);
            ++sz1;

            // 循环调整 r 的大小为 k
            while (sz2 < k) {
                v = l.lastKey();

                remove(l, v);
                --sz1;

                add(r, v);
                ++sz2;
            }

            while (sz2 > k) {
                v = r.firstKey();

                remove(r, v);
                --sz2;

                add(l, v);
                ++sz1;
            }

            // 取 r 的最小键作为第 k 大元素并快速幂更新 p
            int x = r.firstKey();

            p = (int) qpow(p, x, mod);

            ans.add(p);
        }

        return ans;
    }
}