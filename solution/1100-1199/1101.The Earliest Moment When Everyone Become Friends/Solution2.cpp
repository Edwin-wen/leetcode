// clang-format off
// ============================================================================
// 1101. 彼此熟识的最早时间 - 方法二：排序 + 按秩（大小）合并并查集
// 【题目描述】
// 在一个社交圈子当中，有 n 个人。每个人都有一个从 0 到 n - 1 的唯一编号。我们有一份日志列表 logs，其中 logs[i] = [timestamp_i, x_i, y_i] 表示 x_i 和 y_i 将在同一时间 timestamp_i_ 成为朋友。
//
// 友谊是 相互 的。也就是说，如果 a 和 b 是朋友，那么 b 和 a 也是朋友。同样，如果 a 和 b 是朋友，或者 a 是 b 朋友的朋友 ，那么 a 和 b 认识。
//
// 返回圈子里所有人之间都认识的最早时间。如果找不到最早时间，就返回 -1 。
//
// 示例 1：
//
// 输入：logs = [[20190101,0,1],[20190104,3,4],[20190107,2,3],[20190211,1,5],[20190224,2,4],[20190301,0,3],[20190312,1,2],[20190322,4,5]], N = 6
// 输出：20190301
// 解释：
// 第一次结交发生在 timestamp = 20190101，0 和 1 成为好友，社交朋友圈如下 [0,1], [2], [3], [4], [5]。
// 第二次结交发生在 timestamp = 20190104，3 和 4 成为好友，社交朋友圈如下 [0,1], [2], [3,4], [5].
// 第三次结交发生在 timestamp = 20190107，2 和 3 成为好友，社交朋友圈如下 [0,1], [2,3,4], [5].
// 第四次结交发生在 timestamp = 20190211，1 和 5 成为好友，社交朋友圈如下 [0,1,5], [2,3,4].
// 第五次结交发生在 timestamp = 20190224，2 和 4 已经是好友了。
// 第六次结交发生在 timestamp = 20190301，0 和 3 成为好友，大家都互相熟识了。
//
// 示例 2:
//
// 输入: logs = [[0,2,0],[1,0,1],[3,0,3],[4,1,2],[7,3,1]], n = 4
// 输出: 3
//
// 提示：
//
// - 2 <= n <= 100
//
// - 1 <= logs.length <= 10^4
//
// - logs[i].length == 3
//
// - 0 <= timestamp_i <= 10^9
//
// - 0 <= x_i, y_i <= n - 1
//
// - x_i != y_i
//
// - timestamp_i 中的所有时间戳 均不同
//
// - 所有的对 (xi, yi) 在输入中最多出现一次
//
// 【算法思路】
// 与方法一相同，先将日志按时间戳升序排序，再依次合并结交的两人并维护剩余连通分量数 n。
// 本方法将并查集封装为独立的 UnionFind 类，同时结合路径压缩与按集合大小合并（小树挂到大树下），union 仅在真正发生合并时返回 true，进一步保证树高平衡。
// 【图示推演】
// 以 n=4, logs=[[1,0,1], [2,2,3], [3,0,2]] 为例：
//   t=1 unite(0,1) 返回 true -> n=3, size[root]=2
//   t=2 unite(2,3) 返回 true -> n=2, size[root]=2
//   t=3 unite(0,2) 返回 true -> n=1 -> 全体连通，返回 3
// 【复杂度分析】
// 时间复杂度：O(m log m + m * α(n))，m 为日志条数；空间复杂度：O(n)，存储父节点与集合大小数组。
// ============================================================================
// clang-format on

class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        // 按集合大小合并，将小树合并到大树下
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            // 查找根节点并执行路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int earliestAcq(vector<vector<int>>& logs, int n) {
        sort(logs.begin(), logs.end());
        UnionFind uf(n);
        for (auto& log : logs) {
            int t = log[0], x = log[1], y = log[2];
            // 若两人原本不连通则合并，连通块减为 1 时返回当前时间戳
            if (uf.unite(x, y) && --n == 1) {
                return t;
            }
        }
        return -1;
    }
};