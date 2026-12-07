// clang-format off
// ============================================================================
// 1707. 与数组中元素的最大异或值 - 方法一：离线查询 + 0-1 字典树
// 【题目描述】
// 给你一个由非负整数组成的数组 nums 。另有一个查询数组 queries ，其中 queries[i] = [x_i, m_i] 。
//
// 第 i 个查询的答案是 x_i 和任何 nums 数组中不超过 m_i 的元素按位异或（XOR）得到的最大值。换句话说，答案是 max(nums[j] XOR x_i) ，其中所有 j 均满足 nums[j] <= m_i 。如果 nums 中的所有元素都大于 m_i，最终答案就是 -1 。
//
// 返回一个整数数组 answer 作为查询的答案，其中 answer.length == queries.length 且 answer[i] 是第 i 个查询的答案。
//
// 示例 1：
//
// 输入：nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
// 输出：[3,3,7]
// 解释：
// 1) 0 和 1 是仅有的两个不超过 1 的整数。0 XOR 3 = 3 而 1 XOR 3 = 2 。二者中的更大值是 3 。
// 2) 1 XOR 2 = 3.
// 3) 5 XOR 2 = 7.
//
// 示例 2：
//
// 输入：nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
// 输出：[15,-1,5]
//
// 提示：
//
// - 1 <= nums.length, queries.length <= 10^5
//
// - queries[i].length == 2
//
// - 0 <= nums[j], x_i, m_i <= 10^9
//
// 【算法思路】
// 将 nums 升序排列，并将所有查询按上限 m_i 升序离线排序（保留原始查询下标 idx）。
// 按 m_i 从小到大处理每个查询：用指针 j 将所有不超过 m_i 的 nums[j] 插入 0-1 字典树（从第 30 位到第 0 位），再在字典树上贪心优先走与 x_i 当前位相反的分支以最大化异或值；若树为空则返回 -1。
// 【图示推演】
// 以 nums = [0, 1, 2, 3, 4], queries = [[3, 1], [1, 3]] 为例：
// 1. 查询 [3, 1]：插入 <= 1 的 {0, 1} 到 0-1 Trie -> 3(11) 优先走 0 -> 3 XOR 0 = 3
// 2. 查询 [1, 3]：继续插入 <= 3 的 {2, 3} -> 1(01) 优先走 10(2) -> 1 XOR 2 = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + q log q + (n + q) log M)；空间复杂度：O(n log M)，其中 M = max(nums) <= 10^9。
// ============================================================================
// clang-format on

class Trie {
private:
    Trie* children[2];

public:
    Trie()
        : children{nullptr, nullptr} {}

    void insert(int x) {
        Trie* node = this;
        for (int i = 30; ~i; --i) {
            int v = (x >> i) & 1;
            if (!node->children[v]) {
                node->children[v] = new Trie();
            }
            node = node->children[v];
        }
    }

    int search(int x) {
        Trie* node = this;
        int ans = 0;
        for (int i = 30; ~i; --i) {
            int v = (x >> i) & 1;
            // 贪心优先走向与当前位相反的分支，使该位异或结果为 1
            if (node->children[v ^ 1]) {
                ans |= 1 << i;
                node = node->children[v ^ 1];
            } else if (node->children[v]) {
                node = node->children[v];
            } else {
                return -1;
            }
        }
        return ans;
    }
};

class Solution {
public:
    vector<int> maximizeXor(vector<int>& nums, vector<vector<int>>& queries) {
        sort(nums.begin(), nums.end());
        int n = queries.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        // 按查询上限 m_i 升序离线排序查询下标
        sort(idx.begin(), idx.end(), [&](int i, int j) { return queries[i][1] < queries[j][1]; });
        vector<int> ans(n);
        Trie trie;
        int j = 0;
        for (int i : idx) {
            int x = queries[i][0], m = queries[i][1];
            // 将所有不超过当前上限 m 的数组元素插入 0-1 字典树
            while (j < nums.size() && nums[j] <= m) {
                trie.insert(nums[j++]);
            }
            ans[i] = trie.search(x);
        }
        return ans;
    }
};