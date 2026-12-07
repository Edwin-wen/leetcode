// clang-format off
// ============================================================================
// 2613. 美数对 - 方法一：排序 + 分治
// 【算法思路】
// 问题等价于在二维平面上求曼哈顿距离最小的点对，距离相同时取下标字典序最小的一对。
// 先用哈希表检查是否存在重合点：重合点距离为 0，若存在则直接返回字典序最小的重复点下标对。
// 无重合点时，将所有点按 x 坐标排序后分治：先递归求左右两半的最优解 (d1, pi1, pj1)，再收集距中线 x 横向距离不超过 d1 的带状区域点集，
// 按 y 坐标排序后扫描纵坐标差不超过 d1 的点对，用曼哈顿距离与下标字典序更新当前区间最优解。
// 【图示推演】
// points 按 x 排序后分治区间 [l, r]，中线横坐标为 x = points[m].x：
//   左半最优 d_L | 右半最优 d_R -> 合并取更优者 d1
//   带状区域 |p.x - x| <= d1 内按 y 排序，仅枚举 t[j].y - t[i].y <= d1 的点对
//   比较 (dist, min(i,j), max(i,j)) 更新全局最小曼哈顿距离与最小字典序下标对
// 【复杂度分析】
// 时间复杂度：O(n log^2 n)（每层带状区域排序），实际常数极小。
// 空间复杂度：O(n)，用于存储点集、哈希表与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> beautifulPair(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        unordered_map<long long, vector<int>> pl;
        for (int i = 0; i < n; ++i) {
            pl[f(nums1[i], nums2[i])].push_back(i);
        }
        vector<tuple<int, int, int>> points;
        for (int i = 0; i < n; ++i) {
            long long z = f(nums1[i], nums2[i]);
            // 若存在重合点，曼哈顿距离为 0，直接返回最小下标对
            if (pl[z].size() > 1) {
                return {i, pl[z][1]};
            }
            points.emplace_back(nums1[i], nums2[i], i);
        }

        function<tuple<int, int, int>(int, int)> dfs = [&](int l, int r) -> tuple<int, int, int> {
            if (l >= r) {
                return {1 << 30, -1, -1};
            }
            int m = (l + r) >> 1;
            int x = get<0>(points[m]);
            auto t1 = dfs(l, m);
            auto t2 = dfs(m + 1, r);
            // 合并左右两半的最优解，距离相同时取下标字典序较小者
            if (get<0>(t1) > get<0>(t2) || (get<0>(t1) == get<0>(t2) && (get<1>(t1) > get<1>(t2) || (get<1>(t1) == get<1>(t2) && get<2>(t1) > get<2>(t2))))) {
                swap(t1, t2);
            }
            vector<tuple<int, int, int>> t;
            for (int i = l; i <= r; ++i) {
                if (abs(get<0>(points[i]) - x) <= get<0>(t1)) {
                    t.emplace_back(points[i]);
                }
            }
            sort(t.begin(), t.end(), [](const tuple<int, int, int>& a, const tuple<int, int, int>& b) {
                return get<1>(a) < get<1>(b);
            });
            for (int i = 0; i < t.size(); ++i) {
                for (int j = i + 1; j < t.size(); ++j) {
                    // 带状区域按 y 排序后，纵坐标差超过 d1 即可提前剪枝
                    if (get<1>(t[j]) - get<1>(t[i]) > get<0>(t1)) {
                        break;
                    }
                    int pi = min(get<2>(t[i]), get<2>(t[j]));
                    int pj = max(get<2>(t[i]), get<2>(t[j]));
                    int d = dist(get<0>(t[i]), get<1>(t[i]), get<0>(t[j]), get<1>(t[j]));
                    if (d < get<0>(t1) || (d == get<0>(t1) && (pi < get<1>(t1) || (pi == get<1>(t1) && pj < get<2>(t1))))) {
                        t1 = {d, pi, pj};
                    }
                }
            }
            return t1;
        };

        sort(points.begin(), points.end());
        auto [_, pi, pj] = dfs(0, points.size() - 1);
        return {pi, pj};
    }

    long long f(int x, int y) {
        return x * 100001LL + y;
    }

    int dist(int x1, int y1, int x2, int y2) {
        return abs(x1 - x2) + abs(y1 - y2);
    }
};