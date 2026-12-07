// clang-format off
// ============================================================================
// 952. 按公因数计算最大组件大小 - 方法一：试除法分解因数 + 并查集
// 【题目描述】
// 给定一个由不同正整数的组成的非空数组 nums ，考虑下面的图：
//
// - 有 nums.length 个节点，按从 nums[0] 到 nums[nums.length - 1] 标记；
//
// - 只有当 nums[i] 和 nums[j] 共用一个大于 1 的公因数时，nums[i] 和 nums[j]之间才有一条边。
//
// 返回 图中最大连通组件的大小 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [4,6,15,35]
// 输出：4
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [20,50,9,63]
// 输出：2
//
// 示例 3：
//
// [图示见题面]
//
// 输入：nums = [2,3,6,7,4,12,21,39]
// 输出：8
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - 1 <= nums[i] <= 10^5
//
// - nums 中所有值都 不同
//
// 【算法思路】
// 若两两求最大公约数连边，时间复杂度为 O(n^2) 会超时。可将每个数 v 与其所有大于 1 的因数在并查集中合并，这样共享同一公因数的数字会自动连通到同一个集合中。
// 对数组中的每个数 v，用试除法枚举 i 从 2 到 sqrt(v)，若 i 整除 v，则将 v 与 i、v 与 v/i 分别合并。最后遍历 nums 统计每个数所在连通分量根节点的出现频次，最大值即为最大组件大小。
// 【图示推演】
// 例：nums = [4, 6, 15, 35]
// 4 合并 {4,2}；6 合并 {6,2,3} -> {4,6,2,3} 连通
// 15 合并 {15,3,5} -> 与 3 连通；35 合并 {35,5,7} -> 与 5 连通
// 最终 4, 6, 15, 35 均属于同一根节点，最大组件大小为 4。
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(M) * alpha(M))，其中 M = max(nums)。空间复杂度：O(M)。
// ============================================================================
// clang-format on

class UnionFind {
    int[] p;

    UnionFind(int n) {
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
    }

    void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            p[pa] = pb;
        }
    }

    int find(int x) {
        // 路径压缩查找根节点
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}

class Solution {
    public int largestComponentSize(int[] nums) {
        int m = 0;
        for (int v : nums) {
            m = Math.max(m, v);
        }
        UnionFind uf = new UnionFind(m + 1);
        for (int v : nums) {
            int i = 2;
            // 试除法枚举因数并将 v 与 i、v / i 合并
            while (i <= v / i) {
                if (v % i == 0) {
                    uf.union(v, i);
                    uf.union(v, v / i);
                }
                ++i;
            }
        }
        int[] cnt = new int[m + 1];
        int ans = 0;
        for (int v : nums) {
            // 统计每个连通块中 nums 元素的数量并维护最大值
            int t = uf.find(v);
            ++cnt[t];
            ans = Math.max(ans, cnt[t]);
        }
        return ans;
    }
}