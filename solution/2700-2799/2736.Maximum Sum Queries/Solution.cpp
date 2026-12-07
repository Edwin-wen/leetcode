// clang-format off
// ============================================================================
// 2736. 最大和查询 - 方法一：离线排序 + 树状数组
//
// 【算法思路】
// 本题为二维偏序最值查询：要求 nums1[j] >= x 且 nums2[j] >= y 时 nums1[j] + nums2[j] 的最大值。
// 将点对按 nums1 降序排序，查询按 x 降序离线处理；扫描到查询 (x, y) 时，将所有 nums1 >= x 的点插入树状数组（对 nums2 离散化并反转坐标，使后缀最大值转为前缀最大值），最后在树状数组中查询 >= y 对应的前缀最大值。
//
// 【图示推演】
// 以 nums1=[4,3,1,2], nums2=[2,4,9,5], queries=[[4,1],[1,3],[2,5]] 为例：
//   点按 nums1 降序: (4,2,和6), (3,4,和7), (2,5,和7), (1,9,和10)
//   查询按 x 降序:
//     [4,1]: 插入(4,2)->和6; 查 y>=1 -> 6
//     [2,5]: 插入(3,4),(2,5)->和7; 查 y>=5 -> 7
//     [1,3]: 插入(1,9)->和10; 查 y>=3 -> 10
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)，排序与树状数组更新/查询开销。
// 空间复杂度：O(n + m)，存储排序数组、索引与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
private:
    int n;
    vector<int> c;

public:
    BinaryIndexedTree(int n) {
        this->n = n;
        c.resize(n + 1, -1);
    }

    void update(int x, int v) {
        while (x <= n) {
            // 树状数组维护反转离散化坐标上的前缀最大值
            c[x] = max(c[x], v);
            x += x & -x;
        }
    }

    int query(int x) {
        int mx = -1;
        while (x > 0) {
            mx = max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
};

class Solution {
public:
    vector<int> maximumSumQueries(vector<int>& nums1, vector<int>& nums2, vector<vector<int>>& queries) {
        vector<pair<int, int>> nums;
        int n = nums1.size(), m = queries.size();
        for (int i = 0; i < n; ++i) {
            nums.emplace_back(-nums1[i], nums2[i]);
        }
        sort(nums.begin(), nums.end());
        sort(nums2.begin(), nums2.end());
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) { return queries[j][0] < queries[i][0]; });
        vector<int> ans(m);
        int j = 0;
        BinaryIndexedTree tree(n);
        for (int i : idx) {
            int x = queries[i][0], y = queries[i][1];
            // 将所有满足 nums1 >= x 的点加入树状数组
            for (; j < n && -nums[j].first >= x; ++j) {
                int k = nums2.end() - lower_bound(nums2.begin(), nums2.end(), nums[j].second);
                tree.update(k, -nums[j].first + nums[j].second);
            }
            int k = nums2.end() - lower_bound(nums2.begin(), nums2.end(), y);
            // 查询满足 nums2 >= y 的最大和
            ans[i] = tree.query(k);
        }
        return ans;
    }
};