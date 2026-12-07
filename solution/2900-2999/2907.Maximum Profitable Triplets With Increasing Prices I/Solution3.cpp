// clang-format off
// ============================================================================
// 2907. 价格递增的最大利润三元组 I - 方法三：离散化 + 树状数组
//
// 【算法思路】
// 方法二直接以价格原值作为树状数组下标，当价格值域 M 较大时空间开销偏高；本题可将所有价格排序去重后离散化为 1..m 的名次（m <= n）。
// 利用二分查找将每个 prices[i] 映射为名次 x，随后与方法二相同，分别正序和倒序借助两棵树状数组维护前缀最大利润，最终枚举中间下标求最大三元组利润和。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10] 为例：
//   排序去重得 s = [2, 3, 4, 10]，名次映射为 2->1, 3->2, 4->3, 10->4 (m=4)：
//   正序扫 tree1：i=2 (名次2) 查 query(1)=2 得 left[2]=2
//   倒序扫 tree2（对称名次 5 - rank）：i=2 (对称名次3) 查 query(2)=10 得 right[2]=10
//   合并 i=2: 2 + 7 + 10 = 19，树状数组大小从 M 缩减至 m + 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化、二分查找及树状数组操作均在 O(n log n) 内完成。
// 空间复杂度：O(n)，离散化数组、left/right 数组及树状数组大小均不超过 n + 1。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
private:
    int n;
    vector<int> c;

public:
    BinaryIndexedTree(int n) {
        this->n = n;
        c.resize(n + 1, 0);
    }

    void update(int x, int v) {
        while (x <= n) {
            c[x] = max(c[x], v);
            x += x & -x;
        }
    }

    int query(int x) {
        int mx = 0;
        while (x > 0) {
            mx = max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
};

class Solution {
public:
    int maxProfit(vector<int>& prices, vector<int>& profits) {
        int n = prices.size();
        vector<int> left(n);
        vector<int> right(n);
        vector<int> s = prices;
        sort(s.begin(), s.end());
        s.erase(unique(s.begin(), s.end()), s.end());
        int m = s.size();
        // 对排序后的价格数组去重，完成离散化
        BinaryIndexedTree tree1(m + 1);
        BinaryIndexedTree tree2(m + 1);
        for (int i = 0; i < n; ++i) {
            // 二分查找当前价格对应的离散化名次（1-based）
            int x = lower_bound(s.begin(), s.end(), prices[i]) - s.begin() + 1;
            left[i] = tree1.query(x - 1);
            tree1.update(x, profits[i]);
        }
        for (int i = n - 1; i >= 0; --i) {
            // 将离散化名次对称映射，用于查询右侧更大价格的最大利润
            int x = m + 1 - (lower_bound(s.begin(), s.end(), prices[i]) - s.begin() + 1);
            right[i] = tree2.query(x - 1);
            tree2.update(x, profits[i]);
        }
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            // 左右两侧均存在合法商品时更新最大利润和
            if (left[i] > 0 && right[i] > 0) {
                ans = max(ans, left[i] + profits[i] + right[i]);
            }
        }
        return ans;
    }
};