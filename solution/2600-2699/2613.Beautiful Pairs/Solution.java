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
    private List<int[]> points = new ArrayList<>();

    public int[] beautifulPair(int[] nums1, int[] nums2) {
        int n = nums1.length;
        Map<Long, List<Integer>> pl = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            long z = f(nums1[i], nums2[i]);
            pl.computeIfAbsent(z, k -> new ArrayList<>()).add(i);
        }
        for (int i = 0; i < n; ++i) {
            long z = f(nums1[i], nums2[i]);
            // 检测到重合点时距离必为 0，直接返回最小字典序下标对
            if (pl.get(z).size() > 1) {
                return new int[] {i, pl.get(z).get(1)};
            }
            points.add(new int[] {nums1[i], nums2[i], i});
        }
        points.sort((a, b) -> a[0] - b[0]);
        int[] ans = dfs(0, points.size() - 1);
        return new int[] {ans[1], ans[2]};
    }

    private long f(int x, int y) {
        return x * 100001L + y;
    }

    private int dist(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private int[] dfs(int l, int r) {
        if (l >= r) {
            return new int[] {1 << 30, -1, -1};
        }
        int m = (l + r) >> 1;
        int x = points.get(m)[0];
        int[] t1 = dfs(l, m);
        // 合并左右子区间最优解，兼顾距离与下标字典序
        int[] t2 = dfs(m + 1, r);
        if (t1[0] > t2[0]
            || (t1[0] == t2[0] && (t1[1] > t2[1] || (t1[1] == t2[1] && t1[2] > t2[2])))) {
            t1 = t2;
        }
        List<int[]> t = new ArrayList<>();
        for (int i = l; i <= r; ++i) {
            if (Math.abs(points.get(i)[0] - x) <= t1[0]) {
                t.add(points.get(i));
            }
        }
        t.sort((a, b) -> a[1] - b[1]);
        for (int i = 0; i < t.size(); ++i) {
            for (int j = i + 1; j < t.size(); ++j) {
                // 带状区域内纵坐标差超过当前最小距离即可剪枝
                if (t.get(j)[1] - t.get(i)[1] > t1[0]) {
                    break;
                }
                int pi = Math.min(t.get(i)[2], t.get(j)[2]);
                int pj = Math.max(t.get(i)[2], t.get(j)[2]);
                int d = dist(t.get(i)[0], t.get(i)[1], t.get(j)[0], t.get(j)[1]);
                if (d < t1[0] || (d == t1[0] && (pi < t1[1] || (pi == t1[1] && pj < t1[2])))) {
                    t1 = new int[] {d, pi, pj};
                }
            }
        }
        return t1;
    }
}