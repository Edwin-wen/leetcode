// clang-format off
// ============================================================================
// 715. Range 模块 - 方法一：动态开点线段树
//
// 【题目描述】
// Range模块是跟踪数字范围的模块。设计一个数据结构来跟踪表示为 半开区间 的范围并查询它们。
//
// 半开区间 [left, right) 表示所有 left <= x < right 的实数 x 。
//
// 实现 RangeModule 类:
//
// - RangeModule() 初始化数据结构的对象。
//
// - void addRange(int left, int right) 添加 半开区间 [left, right)，跟踪该区间中的每个实数。添加与当前跟踪的数字部分重叠的区间时，应当添加在区间 [left, right) 中尚未跟踪的任何数字到该区间中。
//
// - boolean queryRange(int left, int right) 只有在当前正在跟踪区间 [left, right) 中的每一个实数时，才返回 true ，否则返回 false 。
//
// - void removeRange(int left, int right) 停止跟踪 半开区间 [left, right) 中当前正在跟踪的每个实数。
//
// 示例 1：
//
// 输入
// ["RangeModule", "addRange", "removeRange", "queryRange", "queryRange", "queryRange"]
// [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]
// 输出
// [null, null, null, true, false, true]
//
// 解释
// RangeModule rangeModule = new RangeModule();
// rangeModule.addRange(10, 20);
// rangeModule.removeRange(14, 16);
// rangeModule.queryRange(10, 14); 返回 true （区间 [10, 14) 中的每个数都正在被跟踪）
// rangeModule.queryRange(13, 15); 返回 false（未跟踪区间 [13, 15) 中像 14, 14.03, 14.17 这样的数字）
// rangeModule.queryRange(16, 17); 返回 true （尽管执行了删除操作，区间 [16, 17) 中的数字 16 仍然会被跟踪）
//
// 提示：
//
// - 1 <= left < right <= 10^9
//
// - 在单个测试用例中，对 addRange 、 queryRange 和 removeRange 的调用总数不超过 10^4 次
//
// 【算法思路】
// 题目中区间端点范围为 [1, 10^9]，直接开静态数组无法容纳；而且每个操作针对实数半开区间 [left, right)。由于所有端点均为整数，对于实数半开区间 [left, right) 上的连续整数点覆盖问题，恰好等价于维护离散整数闭区间 [left, right - 1] 是否被完全覆盖。
// 使用「动态开点线段树 + 懒标记」维护区间覆盖状态：
// - 节点布尔值 v 表示该节点对应整段区间是否「全部」处于跟踪状态（父节点 v = left.v && right.v）；
// - 懒标记 add 取值 1（整段覆盖）、-1（整段清空）或 0（无待下传标记）；
// - addRange / removeRange 分别调用 modify(left, right - 1, 1 / -1) 区间赋值并向上 pushup；
// - queryRange 调用 query(left, right - 1)，命中整段直接返回 node.v，否则下传懒标记并将左右子区间查询结果按逻辑与（&&）合并。
//
// 【图示推演】
// 示例：addRange(10, 20) -> removeRange(14, 16) -> queryRange(10, 14) -> queryRange(13, 15)
// 转为整数闭区间操作：
// 1) modify(10, 19, +1): [10, 19] 置为 true
// 2) modify(14, 15, -1): [10, 13]=true, [14, 15]=false, [16, 19]=true
// 3) query(10, 13): 全部覆盖 -> true
// 4) query(13, 14): 13 为 true 且 14 为 false -> true && false = false
//
// 【复杂度分析】
// - 时间复杂度：每次 addRange、queryRange、removeRange 耗时均为 O(log C)，其中 C = 10^9 为值域上界。
// - 空间复杂度：O(m log C)，其中 m 为操作次数，每次操作最多动态开出 O(log C) 个新节点。
// ============================================================================
// clang-format on

class Node {
    Node left;
    Node right;
    int add;
    boolean v;
}

class SegmentTree {
    private Node root = new Node();

    public SegmentTree() {
    }

    public void modify(int left, int right, int v) {
        modify(left, right, v, 1, (int) 1e9, root);
    }

    public void modify(int left, int right, int v, int l, int r, Node node) {
        // 当前区间完全在目标修改区间内，直接设置覆盖标志与懒标记
        if (l >= left && r <= right) {
            node.v = v == 1;
            node.add = v;
            return;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        if (left <= mid) {
            modify(left, right, v, l, mid, node.left);
        }
        if (right > mid) {
            modify(left, right, v, mid + 1, r, node.right);
        }
        pushup(node);
    }

    public boolean query(int left, int right) {
        return query(left, right, 1, (int) 1e9, root);
    }

    public boolean query(int left, int right, int l, int r, Node node) {
        // 完全命中查询区间则返回覆盖标志；部分重叠则求左右子区间与集
        if (l >= left && r <= right) {
            return node.v;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        boolean v = true;
        if (left <= mid) {
            v = v && query(left, right, l, mid, node.left);
        }
        if (right > mid) {
            v = v && query(left, right, mid + 1, r, node.right);
        }
        return v;
    }

    public void pushup(Node node) {
        // 向上汇总：左右孩子均全覆盖时当前节点才为 true
        node.v = node.left != null && node.left.v && node.right != null && node.right.v;
    }

    public void pushdown(Node node) {
        // 动态开点初始化子节点并将懒标记向下推演
        if (node.left == null) {
            node.left = new Node();
        }
        if (node.right == null) {
            node.right = new Node();
        }
        if (node.add != 0) {
            node.left.add = node.add;
            node.right.add = node.add;
            node.left.v = node.add == 1;
            node.right.v = node.add == 1;
            node.add = 0;
        }
    }
}

class RangeModule {
    private SegmentTree tree = new SegmentTree();

    public RangeModule() {
    }

    public void addRange(int left, int right) {
        // 将半开区间端点转化为闭区间 [left, right - 1] 进行维护
        tree.modify(left, right - 1, 1);
    }

    public boolean queryRange(int left, int right) {
        return tree.query(left, right - 1);
    }

    public void removeRange(int left, int right) {
        tree.modify(left, right - 1, -1);
    }
}

/**
 * Your RangeModule object will be instantiated and called as such:
 * RangeModule obj = new RangeModule();
 * obj.addRange(left,right);
 * boolean param_2 = obj.queryRange(left,right);
 * obj.removeRange(left,right);
 */