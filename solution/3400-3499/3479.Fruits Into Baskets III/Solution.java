// clang-format off
// ============================================================================
// 3479. 水果成篮 III - 方法一：线段树二分
// 【题目描述】
// 给你两个长度为 n 的整数数组，fruits 和 baskets，其中 fruits[i] 表示第 i 种水果的 数量，baskets[j] 表示第 j 个篮子的 容量。
//
// 你需要对 fruits 数组从左到右按照以下规则放置水果：
//
// - 每种水果必须放入第一个 容量大于等于 该水果数量的 最左侧可用篮子 中。
//
// - 每个篮子只能装 一种 水果。
//
// - 如果一种水果 无法放入 任何篮子，它将保持 未放置。
//
// 返回所有可能分配完成后，剩余未放置的水果种类的数量。
//
// 示例 1
//
// 输入： fruits = [4,2,5], baskets = [3,5,4]
//
// 输出： 1
//
// 解释：
//
// - fruits[0] = 4 放入 baskets[1] = 5。
//
// - fruits[1] = 2 放入 baskets[0] = 3。
//
// - fruits[2] = 5 无法放入 baskets[2] = 4。
//
// 由于有一种水果未放置，我们返回 1。
//
// 示例 2
//
// 输入： fruits = [3,6,1], baskets = [6,4,7]
//
// 输出： 0
//
// 解释：
//
// - fruits[0] = 3 放入 baskets[0] = 6。
//
// - fruits[1] = 6 无法放入 baskets[1] = 4（容量不足），但可以放入下一个可用的篮子 baskets[2] = 7。
//
// - fruits[2] = 1 放入 baskets[1] = 4。
//
// 由于所有水果都已成功放置，我们返回 0。
//
// 提示：
//
// - n == fruits.length == baskets.length
//
// - 1 <= n <= 10^5
//
// - 1 <= fruits[i], baskets[i] <= 10^9
//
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
// clang-format on

class SegmentTree {
    int[] nums;
    int[] tr;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        this.tr = new int[n << 2];
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        if (l == r) {
            tr[u] = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int l, int r, int i, int v) {
        if (l == r) {
            tr[u] = v;
            return;
        }
        int mid = (l + r) >> 1;
        if (i <= mid) {
            modify(u << 1, l, mid, i, v);
        } else {
            modify(u << 1 | 1, mid + 1, r, i, v);
        }
        pushup(u);
    }

    public int query(int u, int l, int r, int v) {
        // 区间最大值小于水果数量 v 时，直接返回 -1
        if (tr[u] < v) {
            return -1;
        }
        if (l == r) {
            return l;
        }
        int mid = (l + r) >> 1;
        // 线段树二分：左子树满足条件时优先向左走以取得最左下标
        if (tr[u << 1] >= v) {
            return query(u << 1, l, mid, v);
        }
        return query(u << 1 | 1, mid + 1, r, v);
    }

    public void pushup(int u) {
        tr[u] = Math.max(tr[u << 1], tr[u << 1 | 1]);
    }
}

class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        SegmentTree tree = new SegmentTree(baskets);
        int n = baskets.length;
        int ans = 0;
        for (int x : fruits) {
            // 查询最左侧可用篮子，未找到则累加答案，找到则置 0 占用
            int i = tree.query(1, 1, n, x);
            if (i < 0) {
                ans++;
            } else {
                tree.modify(1, 1, n, i, 0);
            }
        }
        return ans;
    }
}
