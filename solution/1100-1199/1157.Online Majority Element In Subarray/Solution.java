// clang-format off
// ============================================================================
// 1157. 子数组中占绝大多数的元素 - 方法一：线段树 + 摩尔投票 + 二分查找
// 【题目描述】
// 设计一个数据结构，有效地找到给定子数组的 多数元素 。
//
// 子数组的 多数元素 是在子数组中出现 threshold 次数或次数以上的元素。
//
// 实现 MajorityChecker 类:
//
// - MajorityChecker(int[] arr) 会用给定的数组 arr 对 MajorityChecker 初始化。
//
// - int query(int left, int right, int threshold) 返回子数组中的元素 arr[left...right] 至少出现 threshold 次数，如果不存在这样的元素则返回 -1。
//
// 示例 1：
//
// 输入:
// ["MajorityChecker", "query", "query", "query"]
// [[[1, 1, 2, 2, 1, 1]], [0, 5, 4], [0, 3, 3], [2, 3, 2]]
// 输出：
// [null, 1, -1, 2]
//
// 解释：
// MajorityChecker majorityChecker = new MajorityChecker([1,1,2,2,1,1]);
// majorityChecker.query(0,5,4); // 返回 1
// majorityChecker.query(0,3,3); // 返回 -1
// majorityChecker.query(2,3,2); // 返回 2
//
// 提示：
//
// - 1 <= arr.length <= 2 * 10^4
//
// - 1 <= arr[i] <= 2 * 10^4
//
// - 0 <= left <= right < arr.length
//
// - threshold <= right - left + 1
//
// - 2 * threshold > right - left + 1
//
// - 调用 query 的次数最多为 10^4
//
// 【算法思路】
// 摩尔投票满足结合律：若两子区间的候选众数相同则票数相加，不同则票数相减并保留票数较大者。因此可用线段树维护任意区间的摩尔投票候选众数 x。
// 同时用哈希表 d 记录每个值的所有有序下标；查询 [left, right] 时，先在线段树中查出唯一可能的候选众数 x，再在 d[x] 上二分统计其在 [left, right] 内的真实出现次数并与 threshold 比较。
// 【图示推演】
// 以 arr = [1, 1, 2, 2, 1, 1], query(0, 5, 4) 为例：
//   线段树左半 [1,1,2] -> (1, 1)，右半 [2,1,1] -> (1, 1)
//   合并得候选众数 x = 1（票数 2）
//   在 d[1] = [0, 1, 4, 5] 中二分 [0, 5] 范围内下标个数 = 4 >= 4 -> 返回 1。
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次查询 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Node {
    int l, r;
    int x, cnt;
}

class SegmentTree {
    private Node[] tr;
    private int[] nums;

    public SegmentTree(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        tr = new Node[n << 2];
        for (int i = 0; i < tr.length; ++i) {
            tr[i] = new Node();
        }
        build(1, 1, n);
    }

    private void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l == r) {
            tr[u].x = nums[l - 1];
            tr[u].cnt = 1;
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public int[] query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return new int[] {tr[u].x, tr[u].cnt};
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (r <= mid) {
            return query(u << 1, l, r);
        }
        if (l > mid) {
            return query(u << 1 | 1, l, r);
        }
        var left = query(u << 1, l, r);
        // 合并左右子区间查询结果（摩尔投票抵消）
        var right = query(u << 1 | 1, l, r);
        if (left[0] == right[0]) {
            left[1] += right[1];
        } else if (left[1] >= right[1]) {
            left[1] -= right[1];
        } else {
            right[1] -= left[1];
            left = right;
        }
        return left;
    }

    private void pushup(int u) {
        // pushup 用左右子节点更新当前节点的候选众数
        if (tr[u << 1].x == tr[u << 1 | 1].x) {
            tr[u].x = tr[u << 1].x;
            tr[u].cnt = tr[u << 1].cnt + tr[u << 1 | 1].cnt;
        } else if (tr[u << 1].cnt >= tr[u << 1 | 1].cnt) {
            tr[u].x = tr[u << 1].x;
            tr[u].cnt = tr[u << 1].cnt - tr[u << 1 | 1].cnt;
        } else {
            tr[u].x = tr[u << 1 | 1].x;
            tr[u].cnt = tr[u << 1 | 1].cnt - tr[u << 1].cnt;
        }
    }
}

class MajorityChecker {
    private SegmentTree tree;
    private Map<Integer, List<Integer>> d = new HashMap<>();

    public MajorityChecker(int[] arr) {
        tree = new SegmentTree(arr);
        for (int i = 0; i < arr.length; ++i) {
            d.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int query(int left, int right, int threshold) {
        // 线段树查询 [left+1, right+1] 内的候选众数
        int x = tree.query(1, left + 1, right + 1)[0];
        int l = search(d.get(x), left);
        int r = search(d.get(x), right + 1);
        // 通过二分统计真实频次并判断是否 >= threshold
        return r - l >= threshold ? x : -1;
    }

    private int search(List<Integer> arr, int x) {
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr.get(mid) >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}

/**
 * Your MajorityChecker object will be instantiated and called as such:
 * MajorityChecker obj = new MajorityChecker(arr);
 * int param_1 = obj.query(left,right,threshold);
 */