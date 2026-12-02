// clang-format off
// ============================================================================
// 1626. 无矛盾的最佳球队 - 方法二：排序 + 树状数组
// 【算法思路】
// 与方法一相同，先将球员按 (score, age) 升序排序，问题转化为求年龄不超过当前球员 age 的历史最大总分，再加上当前 score。
// 利用树状数组（BIT）按年龄下标维护前缀最大值：对每位球员，先查询 query(age) 得到年龄 <= age 的最大得分，再加上 score 后通过 update(age, val) 更新树状数组，最终返回 query(max_age)。
// 【图示推演】
// 以排序后 arr = [(4,2), (5,1), (5,1), (6,2)] 为例：
// (4,2): query(2)=0 -> update(2, 4)
// (5,1): query(1)=0 -> update(1, 5)；(5,1): query(1)=5 -> update(1, 10)
// (6,2): query(2)=10 -> update(2, 16) -> 最终 query(2) = 16
// 【复杂度分析】
// 时间复杂度：O(n (log n + log m))，其中 m 为最大年龄，每次查询与更新耗时 O(log m)。
// 空间复杂度：O(n + m)，存储排序数组与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int val) {
        while (x <= n) {
            // 树状数组单点更新维护前缀最大值
            c[x] = max(c[x], val);
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x) {
            // 查询年龄不超过 x 的最大球队得分
            s = max(s, c[x]);
            x -= x & -x;
        }
        return s;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    int bestTeamScore(vector<int>& scores, vector<int>& ages) {
        int n = ages.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {scores[i], ages[i]};
        }
        sort(arr.begin(), arr.end());
        int m = *max_element(ages.begin(), ages.end());
        BinaryIndexedTree tree(m);
        for (auto& [score, age] : arr) {
            // 查询 <= age 的最优前缀得分，加上当前 score 后更新树状数组
            tree.update(age, score + tree.query(age));
        }
        return tree.query(m);
    }
};