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

public class Node {
    public int l;
    public int r;
    public int v;
}

public class SegmentTree {
    private Node[] tr;
    private int[] nums;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.Length;
        tr = new Node[n << 2];
        for (int i = 0; i < tr.Length; ++i) {
            tr[i] = new Node();
        }
        Build(1, 1, n);
    }

    public void Build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        // 叶子节点保存 nums[l - 1] 初值，内部节点递归建树并汇总
        if (l == r) {
            tr[u].v = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        Build(u << 1, l, mid);
        Build(u << 1 | 1, mid + 1, r);
        Pushup(u);
    }

    public void Modify(int u, int x, int v) {
        // 定位到目标叶子节点更新为新值 v 后逐层向上回溯更新
        if (tr[u].l == x && tr[u].r == x) {
            tr[u].v = v;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            Modify(u << 1, x, v);
        } else {
            Modify(u << 1 | 1, x, v);
        }
        Pushup(u);
    }

    public int Query(int u, int l, int r) {
        // 查询区间完全覆盖当前节点时直接返回节点和
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u].v;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        int v = 0;
        if (l <= mid) {
            v += Query(u << 1, l, r);
        }
        if (r > mid) {
            v += Query(u << 1 | 1, l, r);
        }
        return v;
    }

    public void Pushup(int u) {
        // pushup 合并左右孩子节点区间和
        tr[u].v = tr[u << 1].v + tr[u << 1 | 1].v;
    }
}

public class NumArray {
    private SegmentTree tree;

    public NumArray(int[] nums) {
        tree = new SegmentTree(nums);
    }

    public void Update(int index, int val) {
        tree.Modify(1, index + 1, val);
    }

    public int SumRange(int left, int right) {
        return tree.Query(1, left + 1, right + 1);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.Update(index,val);
 * int param_2 = obj.SumRange(left,right);
 */
