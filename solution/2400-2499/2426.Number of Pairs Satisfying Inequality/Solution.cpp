// clang-format off
// ============================================================================
// 2426. 满足不等式的数对数目 - 方法一：树状数组
//
// 【算法思路】
// 将原不等式 nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff 移项变形为 (nums1[i] - nums2[i]) <= (nums1[j] - nums2[j]) + diff。
// 令 v[k] = nums1[k] - nums2[k]，问题转化为统计满足 i < j 且 v[i] <= v[j] + diff 的数对 (i, j) 个数。
// 由于元素值域在 [-10^4, 10^4]，v[k] + diff 在 [-30000, 30000]，加上偏移量 40000 映射到正整数下标后，用树状数组动态维护已遍历的 v[i] 频次，边查询前缀和边单点更新。
//
// 【图示推演】
// 示例: nums1 = [3, 2, 5], nums2 = [2, 2, 1], diff = 1
// 计算差值 v[k] = nums1[k] - nums2[k] -> v = [1, 0, 4]
// j=0, v=1: 查询 <= 1+1=2 的个数 -> 0; 插入 1 -> 树状数组: {1}
// j=1, v=0: 查询 <= 0+1=1 的个数 -> 1; 插入 0 -> 树状数组: {0, 1}
// j=2, v=4: 查询 <= 4+1=5 的个数 -> 2; 插入 4 -> 累计答案 = 0+1+2 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为数组长度，M = 10^5 为值域平移后的树状数组大小。
// - 空间复杂度：O(M)，树状数组占用固定大小空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    int n;
    vector<int> c;

    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        // 树状数组单点更新：沿父节点路径累加增量 delta
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    int query(int x) {
        int s = 0;
        // 树状数组前缀和查询：沿 lowbit 路径累加频次
        while (x > 0) {
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    int lowbit(int x) {
        return x & -x;
    }
};

class Solution {
public:
    long long numberOfPairs(vector<int>& nums1, vector<int>& nums2, int diff) {
        BinaryIndexedTree* tree = new BinaryIndexedTree(1e5);
        long long ans = 0;
        for (int i = 0; i < nums1.size(); ++i) {
            int v = nums1[i] - nums2[i];
            // 查询左侧已出现且满足 v[i] <= v + diff 的元素个数（加 40000 偏移）
            ans += tree->query(v + diff + 40000);
            // 将当前差值 v 加入树状数组供后续下标查询
            tree->update(v + 40000, 1);
        }
        return ans;
    }
};