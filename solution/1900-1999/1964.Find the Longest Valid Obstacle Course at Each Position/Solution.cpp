// clang-format off
// ============================================================================
// 1964. 找出到每个位置为止最长的有效障碍赛跑路线 - 方法一：离散化 + 树状数组
//
// 【算法思路】
// 1. 对每个位置 k，需要求以 obstacles[k] 结尾的最长非递减子序列（LNDS）长度，即在左侧所有高度 <= obstacles[k] 的障碍中取最大长度再加 1。
// 2. 由于障碍高度值域较大，先对 obstacles 排序进行离散化，将每个高度 x 映射到 1-based 下标 i。
// 3. 使用树状数组（BinaryIndexedTree）维护前缀最大值：query(i) 查询离散化下标 <= i 的最长路线长度，update(i, v) 将新长度更新到树状数组。
//
// 【图示推演】
// 示例：obstacles = [1, 2, 3, 2]
//   离散化排序 nums = [1, 2, 2, 3]（或去重 [1, 2, 3]）
//   x=1 (i=1): query(1)=0 -> ans[0]=1, update(1, 1)
//   x=2 (i=2): query(2)=1 -> ans[1]=2, update(2, 2)
//   x=3 (i=4): query(4)=2 -> ans[2]=3, update(4, 3)
//   x=2 (i=2): query(2)=2 -> ans[3]=3, update(2, 3) -> 结果 [1, 2, 3, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为障碍数量，排序离散化及 n 次树状数组查询/更新均为 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化数组与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
private:
    int n;
    vector<int> c;

public:
    BinaryIndexedTree(int n) {
        this->n = n;
        c = vector<int>(n + 1);
    }

    void update(int x, int v) {
        while (x <= n) {
            // 树状数组单点更新，沿 lowbit 向上维护前缀最大值
            c[x] = max(c[x], v);
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x > 0) {
            // 树状数组前缀查询，沿 lowbit 向下汇总最大值
            s = max(s, c[x]);
            x -= x & -x;
        }
        return s;
    }
};

class Solution {
public:
    vector<int> longestObstacleCourseAtEachPosition(vector<int>& obstacles) {
        vector<int> nums = obstacles;
        sort(nums.begin(), nums.end());
        int n = nums.size();
        vector<int> ans(n);
        BinaryIndexedTree tree(n);
        for (int k = 0; k < n; ++k) {
            int x = obstacles[k];
            auto it = lower_bound(nums.begin(), nums.end(), x);
            // 二分查找当前高度的离散化下标（1-based）
            int i = distance(nums.begin(), it) + 1;
            // 查询高度 <= x 的最长路线长度并加 1，随后回写树状数组
            ans[k] = tree.query(i) + 1;
            tree.update(i, ans[k]);
        }
        return ans;
    }
};