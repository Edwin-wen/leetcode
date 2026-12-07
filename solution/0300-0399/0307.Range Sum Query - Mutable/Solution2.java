// clang-format off
// ============================================================================
// 307. 区域和检索 - 数组可修改 - 方法二：线段树
//
// 【题目描述】
// 给你一个数组 nums ，请你完成两类查询。
//
// - 其中一类查询要求 更新 数组 nums 下标对应的值
//
// - 另一类查询要求返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元素的 和 ，其中 left <= right
//
// 实现 NumArray 类：
//
// - NumArray(int[] nums) 用整数数组 nums 初始化对象
//
// - void update(int index, int val) 将 nums[index] 的值 更新 为 val
//
// - int sumRange(int left, int right) 返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元素的 和 （即，nums[left] + nums[left + 1], ..., nums[right]）
//
// 示例 1：
//
// 输入：
// ["NumArray", "sumRange", "update", "sumRange"]
// [[[1, 3, 5]], [0, 2], [1, 2], [0, 2]]
// 输出：
// [null, 9, null, 8]
//
// 解释：
// NumArray numArray = new NumArray([1, 3, 5]);
// numArray.sumRange(0, 2); // 返回 1 + 3 + 5 = 9
// numArray.update(1, 2); // nums = [1,2,5]
// numArray.sumRange(0, 2); // 返回 1 + 2 + 5 = 8
//
// 提示：
//
// - 1 <= nums.length <= 3 * 10^4
//
// - -100 <= nums[i] <= 100
//
// - 0 <= index < nums.length
//
// - -100 <= val <= 100
//
// - 0 <= left <= right < nums.length
//
// - 调用 update 和 sumRange 方法次数不大于 3 * 10^4
//
// 【算法思路】
// 线段树将闭区间 [1, n] 按中点 mid = (l + r) >> 1 递归二分构建二叉树（以堆式数组下标 u 的 2u 和 2u+1 表示左右儿子，开辟 4n 空间）：
// - 叶子节点 (l == r) 存储原数组对应元素 nums[l - 1]；
// - 内部节点通过 pushup 维护左右子节点区间和之和。
// 单点修改 modify(u, x, v) 沿着根到叶子的单一路径修改节点值并在回溯时 pushup；区间查询 query(u, l, r) 若当前节点区间完全被 [l, r] 覆盖则直接返回节点和，否则按中点裂解向左右子树递归求和。
//
// 【图示推演】
// 示例：nums = [1, 3, 5] (区间 [1, 3])
//         u=1 [1,3]: v=9
//          ╱          ╲
//    u=2 [1,2]: v=4   u=3 [3,3]: v=5
//     ╱       ╲
//  u=4 [1,1]:1 u=5 [2,2]:3
// update(1, 2) 改 u=5 为 2 -> 回溯更新 u=2 为 3 -> u=1 为 8
//
// 【复杂度分析】
// - 时间复杂度：建树 O(n)，单次 update 与 sumRange 均为 O(log n)。
// - 空间复杂度：O(n)，线段树节点数组大小为 4n。
// ============================================================================
// clang-format on

class Node {
    int l;
    int r;
    int v;
}

class SegmentTree {
    private Node[] tr;
    private int[] nums;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        tr = new Node[n << 2];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        // 递归建树：叶子写入原数组值，内部节点汇合左右孩子之和
        if (l == r) {
            tr[u].v = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int x, int v) {
        // 单点修改沿着一条根到叶的路径更新并向上 pushup
        if (tr[u].l == x && tr[u].r == x) {
            tr[u].v = v;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        pushup(u);
    }

    public int query(int u, int l, int r) {
        // 若当前节点区间完全被查询区间包含则直接返回
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v += query(u << 1, l, r);
        }
        if (r > mid) {
            v += query(u << 1 | 1, l, r);
        }
        return v;
    }

    public void pushup(int u) {
        // 向上汇总左右子树的区间和
        tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
    }
}

class NumArray {
    private SegmentTree tree;

    public NumArray(int[] nums) {
        tree = new SegmentTree(nums);
    }

    public void update(int index, int val) {
        tree.modify(1, index + 1, val);
    }

    public int sumRange(int left, int right) {
        return tree.query(1, left + 1, right + 1);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */