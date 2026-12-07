// clang-format off
// ============================================================================
// 493. 翻转对 - 方法二：离散化 + 树状数组
//
// 【题目描述】
// 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
//
// 你需要返回给定数组中的重要翻转对的数量。
//
// 示例 1:
//
// 输入: [1,3,2,3,1]
// 输出: 2
//
// 示例 2:
//
// 输入: [2,4,3,5,1]
// 输出: 3
//
// 注意:
//
// - 给定数组的长度不会超过50000。
//
// - 输入数组中的所有数字都在32位整数的表示范围内。
//
// 【算法思路】
// 将原数组所有元素 nums[i] 及其二倍值 2 * nums[i] 一起收集去重并排序，映射到 1..M 的离散化排名。
// 从右向左遍历数组：先查询树状数组中严格小于 nums[i] 的离散下标前缀和（即右侧已插入元素中满足 2 * nums[j] < nums[i] 的个数），再将当前元素的 2 * nums[i] 对应下标单点加一。
//
// 【图示推演】
// 以 nums = [1, 3, 2, 3, 1] 为例，离散化集合 {1, 2, 3, 4, 6} -> 排名 1..5：
// 从右往左：i=4(1) 查 <1 得 0，插入 2(rank=2)
// i=3(3) 查 <=rank(3)-1 得 1 对(即 2<3)，插入 6(rank=5)
// 依此类推累计右侧满足 2*nums[j] < nums[i] 的所有 j
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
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
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    int query(int x) {
        int s = 0;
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
    int reversePairs(vector<int>& nums) {
        set<long long> s;
        // 将 nums[i] 与 2 * nums[i] 一并加入有序集合进行值域离散化
        for (int num : nums) {
            s.insert(num);
            s.insert(num * 2ll);
        }
        unordered_map<long long, int> m;
        int idx = 0;
        for (long long num : s) m[num] = ++idx;
        BinaryIndexedTree* tree = new BinaryIndexedTree(m.size());
        int ans = 0;
        // 从右向左扫描，先查比 nums[i] 小的已插入 2*nums[j] 个数
        for (int i = nums.size() - 1; i >= 0; --i) {
            ans += tree->query(m[nums[i]] - 1);
            // 将当前元素的二倍值插入树状数组供左侧元素统计
            tree->update(m[nums[i] * 2ll], 1);
        }
        return ans;
    }
};