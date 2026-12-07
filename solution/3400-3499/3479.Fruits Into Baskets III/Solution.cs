// ============================================================================
// 3479. 水果成篮 III - 方法一：线段树二分
// 【算法思路】
// 与 II 题规则相同但 n 高达 10^5，无法 O(n^2) 扫描；使用线段树维护每个区间内篮子容量的最大值。
// 对于每种水果数量 x，在线段树上二分查找最左侧容量 >= x 的篮子：若根节点最大值 < x 则无解（ans++）；否则优先递归左子树（当左子树最大值 >= x 时），否则递归右子树，直达叶子节点得到最左合法下标 i。
// 找到下标 i 后，通过单点修改将第 i 个篮子的容量置为 0 表示已占用，并沿路径向上更新区间最大值。
// 【图示推演】
// 以 fruits = [4, 2, 5], baskets = [3, 5, 4] 为例，建树维护区间最大值：
//   初始树：root[1..3]=5 -> 左[1..2]=5 (叶[1]=3, 叶[2]=5), 右[3..3]=4
//   x = 4: 左[1..2]=5>=4 -> 左叶[1]=3<4 转向右叶[2]=5 -> 占用下标 2，改 tr[叶2]=0
//          更新后：root[1..3]=4, 左[1..2]=3, 右[3..3]=4
//   x = 2: 左[1..2]=3>=2 -> 左叶[1]=3>=2 -> 占用下标 1，改 tr[叶1]=0
//   x = 5: root[1..3]=4 < 5 -> 返回 -1，未放置计数 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n log n)，建树耗时 O(n)，每次水果查询与单点修改各耗时 O(log n)。
// 空间复杂度：O(n)，线段树数组占用 4n 空间。
// ============================================================================

public class SegmentTree {
    int[] nums;
    int[] tr;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.Length;
        this.tr = new int[n << 2];
        Build(1, 1, n);
    }

    public void Build(int u, int l, int r) {
        if (l == r) {
            tr[u] = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        Build(u << 1, l, mid);
        Build(u << 1 | 1, mid + 1, r);
        Pushup(u);
    }

    public void Modify(int u, int l, int r, int i, int v) {
        if (l == r) {
            tr[u] = v;
            return;
        }
        int mid = (l + r) >> 1;
        if (i <= mid) {
            Modify(u << 1, l, mid, i, v);
        } else {
            Modify(u << 1 | 1, mid + 1, r, i, v);
        }
        Pushup(u);
    }

    public int Query(int u, int l, int r, int v) {
        // 若当前节点区间最大值小于 v，说明该区间内无满足条件的篮子
        if (tr[u] < v) {
            return -1;
        }
        if (l == r) {
            return l;
        }
        int mid = (l + r) >> 1;
        // 优先递归左子树，确保返回最左侧满足容量要求的篮子位置
        if (tr[u << 1] >= v) {
            return Query(u << 1, l, mid, v);
        }
        return Query(u << 1 | 1, mid + 1, r, v);
    }

    public void Pushup(int u) {
        tr[u] = Math.Max(tr[u << 1], tr[u << 1 | 1]);
    }
}

public class Solution {
    public int NumOfUnplacedFruits(int[] fruits, int[] baskets) {
        SegmentTree tree = new SegmentTree(baskets);
        int n = baskets.Length;
        int ans = 0;
        foreach (var x in fruits) {
            // 查询最左可用篮子；若存在则单点修改容量为 0 表示已占用
            int i = tree.Query(1, 1, n, x);
            if (i < 0) {
                ans++;
            } else {
                tree.Modify(1, 1, n, i, 0);
            }
        }
        return ans;
    }
}
