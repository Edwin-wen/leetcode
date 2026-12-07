// clang-format off
// ============================================================================
// 3161. 物块放置查询 - 方法一：离线倒序 + 树状数组 + 有序集合
//
// 【题目描述】
// 有一条无限长的数轴，原点在 0 处，沿着 x 轴 正 方向无限延伸。
//
// 给你一个二维数组 queries ，它包含两种操作：
//
// - 操作类型 1 ：queries[i] = [1, x] 。在距离原点 x 处建一个障碍物。数据保证当操作执行的时候，位置 x 处 没有 任何障碍物。
//
// - 操作类型 2 ：queries[i] = [2, x, sz] 。判断在数轴范围 [0, x] 内是否可以放置一个长度为 sz 的物块，这个物块需要 完全 放置在范围 [0, x] 内。如果物块与任何障碍物有重合，那么这个物块 不能 被放置，但物块可以与障碍物刚好接触。注意，你只是进行查询，并 不是 真的放置这个物块。每个查询都是相互独立的。
//
// 请你返回一个 boolean 数组results ，如果第 i 个操作类型 2 的操作你可以放置物块，那么 results[i] 为 true ，否则为 false 。
//
// 示例 1：
//
// 输入：queries = [[1,2],[2,3,3],[2,3,1],[2,2,2]]
//
// 输出：[false,true,true]
//
// 解释：
//
// [图示见题面]
//
// 查询 0 ，在 x = 2 处放置一个障碍物。在 x = 3 之前任何大小不超过 2 的物块都可以被放置。
//
// 示例 2：
//
// 输入：queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]
//
// 输出：[true,true,false]
//
// 解释：
//
// [图示见题面]
//
// - 查询 0 在 x = 7 处放置一个障碍物。在 x = 7 之前任何大小不超过 7 的物块都可以被放置。
//
// - 查询 2 在 x = 2 处放置一个障碍物。现在，在 x = 7 之前任何大小不超过 5 的物块可以被放置，x = 2 之前任何大小不超过 2 的物块可以被放置。
//
// 提示：
//
// - 1 <= queries.length <= 15 * 10^4
//
// - 2 <= queries[i].length <= 3
//
// - 1 <= queries[i][0] <= 2
//
// - 1 <= x, sz <= min(5 * 10^4, 3 * queries.length)
//
// - 输入保证操作 1 中，x 处不会有障碍物。
//
// - 输入保证至少有一个操作类型 2 。
//
// 【算法思路】
// 障碍物只会增加，直接正序维护区间分裂较复杂；将所有查询离线倒序处理，就把「添加障碍物」转化为「删除障碍物」，相邻空隙只会单调变大。
// 先将所有障碍物及哨兵 0、m+1 放入有序集合，并用树状数组维护前缀最大空隙（在每个障碍物 x2 处记录其左侧空隙 x2 - x1）。
// 倒序遍历：遇到类型 1 删除 x 并更新后继 nxt 处的空隙为 nxt - pre；遇到类型 2 找到 <= x 的最大障碍物 pre，若前缀最大空隙 query(pre) >= sz 或尾部空隙 x - pre >= sz 则可放置。
//
// 【图示推演】
// 以 queries = [[1,2], [2,3,3], [2,3,1], [2,2,2]] 为例（m = 3）：
//   初始全部障碍集合: {0, 2, 4}，树状数组记录空隙: c[2]=2, c[4]=2
//   倒序 [2,2,2]: pre=2, query(2)=2 >= 2 -> true
//   倒序 [2,3,1]: pre=2, query(2)=2 >= 1 -> true
//   倒序 [2,3,3]: pre=2, query(2)=2 < 3 且 3-2=1 < 3 -> false
//   倒序 [1,2]:   删除 2，更新 c[4] = 4 - 0 = 4；反转答案得 [false, true, true]。
//
// 【复杂度分析】
// 时间复杂度：O(q log m)，其中 q 为查询数，m 为最大坐标，有序集合与树状数组操作均为对数级。
// 空间复杂度：O(m + q)，用于存储树状数组、有序集合及结果数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int v) {
        while (x <= n) {
            // 维护树状数组前缀最大值，仅支持单调增更新
            c[x] = Math.max(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mx = 0;
        while (x > 0) {
            mx = Math.max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

class Solution {
    public List<Boolean> getResults(int[][] queries) {
        int m = 0;
        for (int[] q : queries) {
            m = Math.max(m, q[1]);
        }
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(0);
        ts.add(m + 1);
        for (int[] q : queries) {
            if (q[0] == 1) {
                ts.add(q[1]);
            }
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m + 1);
        int pre = 0;
        for (int x : ts) {
            if (x > 0) {
                // 将最终状态下各相邻障碍物间的空隙长度初始化到树状数组
                tree.update(x, x - pre);
            }
            pre = x;
        }
        List<Boolean> ans = new ArrayList<>();
        for (int i = queries.length - 1; i >= 0; --i) {
            int[] q = queries[i];
            int x = q[1];
            if (q[0] == 1) {
                int nxt = ts.higher(x);
                // 倒序删除障碍物 x，更新后继节点 nxt 处合并后的空隙长度
                tree.update(nxt, nxt - ts.lower(x));
                ts.remove(x);
            } else {
                int p = ts.floor(x);
                // 查询 [0, p] 最大空隙及尾部空隙 x - p 是否满足物块长度要求
                ans.add(tree.query(p) >= q[2] || x - p >= q[2]);
            }
        }
        Collections.reverse(ans);
        return ans;
    }
}
