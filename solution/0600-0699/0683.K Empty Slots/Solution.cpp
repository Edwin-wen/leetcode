// clang-format off
// ============================================================================
// 683. K 个关闭的灯泡 - 方法一：树状数组维护前缀亮灯计数
//
// 【算法思路】
// 从第 1 天到第 n 天，每天在位置 x = bulbs[i - 1] 打开一盏灯。我们需要找到最早的一天 i，使得在位置 x 亮起之后，存在另一盏已经亮起的灯 y 与 x 之间恰好相隔 k 盏关闭的灯（即 |x - y| = k + 1，且开区间 (min(x, y), max(x, y)) 内没有任何亮灯）。
// 利用布尔数组 vis 记录每个位置是否已亮灯，并借助树状数组 tree 动态维护前缀亮灯数量（位置 x 亮灯时执行单点更新 update(x, 1)）。
// 第 i 天点亮位置 x 后，唯一可能与 x 形成合法配对的只有两个固定位置：左侧的 y = x - k - 1 与右侧的 y = x + k + 1：
// - 若 y = x - k - 1 >= 1 且 vis[y] 为真，检查区间 (y, x - 1] 内亮灯数 query(x - 1) - query(y) == 0 是否成立；
// - 若 y = x + k + 1 <= n 且 vis[y] 为真，检查区间 (x, y - 1] 内亮灯数 query(y - 1) - query(x) == 0 是否成立。
// 一旦满足即返回当前天数 i；遍历完所有天仍未满足则返回 -1。
//
// 【图示推演】
// 示例：bulbs = [1, 3, 2], k = 1 (n = 3)
// 第 1 天点亮 x=1: vis[1]=true, update(1, 1); 查 y=3(未亮)
// 第 2 天点亮 x=3: vis[3]=true, update(3, 1); 查左候选 y=3-1-1=1 -> vis[1]==true
//   区间和 query(2) - query(1) = 1 - 1 = 0 -> 位置 1 与 3 之间全关 -> 返回第 2 天
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为灯泡总数，每天执行一次单点更新和至多两次区间查询，均为 O(log n)。
// - 空间复杂度：O(n)，树状数组与状态标记数组 vis 各占用 O(n) 空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    int n;
    vector<int> c;

    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    // 树状数组单点更新：标记位置 x 的灯泡已点亮
    void update(int x, int delta) {
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    // 树状数组前缀查询：统计 [1, x] 中已点亮的灯泡总数
    int query(int x) {
        int s = 0;
        for (; x; x -= x & -x) {
            s += c[x];
        }
        return s;
    }
};

class Solution {
public:
    int kEmptySlots(vector<int>& bulbs, int k) {
        int n = bulbs.size();
        BinaryIndexedTree* tree = new BinaryIndexedTree(n);
        bool vis[n + 1];
        memset(vis, false, sizeof(vis));
        for (int i = 1; i <= n; ++i) {
            int x = bulbs[i - 1];
            tree->update(x, 1);
            vis[x] = true;
            int y = x - k - 1;
            // 检查左侧间距恰为 k+1 的位置 y 是否已亮且中间 [y+1, x-1] 全暗
            if (y > 0 && vis[y] && tree->query(x - 1) - tree->query(y) == 0) {
                return i;
            }
            y = x + k + 1;
            // 检查右侧间距恰为 k+1 的位置 y 是否已亮且中间 [x+1, y-1] 全暗
            if (y <= n && vis[y] && tree->query(y - 1) - tree->query(x) == 0) {
                return i;
            }
        }
        return -1;
    }
};