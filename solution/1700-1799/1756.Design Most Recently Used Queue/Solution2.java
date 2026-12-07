// clang-format off
// ============================================================================
// 1756. 设计最近使用（MRU）队列 - 方法二：树状数组 + 二分查找
//
// 【题目描述】
// 设计一种类似队列的数据结构，该数据结构将最近使用的元素移到队列尾部。
//
// 实现 MRUQueue 类：
//
// - MRUQueue(int n) 使用 n 个元素： [1,2,3,...,n] 构造 MRUQueue 。
//
// - fetch(int k) 将第 k 个元素（从 1 开始索引）移到队尾，并返回该元素。
//
// 示例 1：
//
// 输入：
// ["MRUQueue", "fetch", "fetch", "fetch", "fetch"]
// [[8], [3], [5], [2], [8]]
// 输出：
// [null, 3, 6, 2, 2]
//
// 解释：
// MRUQueue mRUQueue = new MRUQueue(8); // 初始化队列为 [1,2,3,4,5,6,7,8]。
// mRUQueue.fetch(3); // 将第 3 个元素 (3) 移到队尾，使队列变为 [1,2,4,5,6,7,8,3] 并返回该元素。
// mRUQueue.fetch(5); // 将第 5 个元素 (6) 移到队尾，使队列变为 [1,2,4,5,7,8,3,6] 并返回该元素。
// mRUQueue.fetch(2); // 将第 2 个元素 (2) 移到队尾，使队列变为 [1,4,5,7,8,3,6,2] 并返回该元素。
// mRUQueue.fetch(8); // 第 8 个元素 (2) 已经在队列尾部了，所以直接返回该元素即可。
//
// 提示：
//
// - 1
//
// - 1
//
// - 最多调用 2000 次 fetch
//
// 进阶：找到每次 fetch 的复杂度为 O(n) 的算法比较简单。你可以找到每次 fetch 的复杂度更佳的算法吗？
//
// 【算法思路】
// 为避免数组中间删除带来的 O(n) 搬移，采用「逻辑删除 + 末尾追加」策略。
// 用数组 q 存储历次加入的元素，用树状数组维护前缀已被逻辑删除的位置数。
// 前缀 [1..mid] 中仍存活的元素个数为 mid - tree.query(mid)，具有单调性；二分查找首个满足该值 >= k 的位置 l。
// 取出 q[l] 追加到 q 末尾，并在树状数组中将位置 l 标记为已删除（+1）。
//
// 【图示推演】
// 以 n = 4 为例，q = [_, 1, 2, 3, 4]，已删除集合 D = {}：
//   fetch(2): 二分找首个 i - query(i) >= 2 -> i=2 (q[2]=2)
//             追加 2 得 q = [_, 1, 2, 3, 4, 2]，标记删除位置 2 (D={2})
//   fetch(3): i=3 时 3-1=2 < 3；i=4 时 4-1=3 >= 3 -> 定位 l=4 (q[4]=4)
//             追加 4 并标记删除位置 4 (D={2, 4})
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次 fetch 操作 O(log^2(n + q))，其中 q 为 fetch 调用次数。
// 空间复杂度：O(n + q)，用于存储追加后的数组与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int v) {
        // 树状数组单点更新：沿 lowbit 向上累加变化量
        while (x <= n) {
            c[x] += v;
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        // 树状数组前缀查询：统计 [1..x] 已被移走的元素个数
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class MRUQueue {
    private int n;
    private int[] q;
    private BinaryIndexedTree tree;

    public MRUQueue(int n) {
        this.n = n;
        q = new int[n + 2010];
        for (int i = 1; i <= n; ++i) {
            q[i] = i;
        }
        tree = new BinaryIndexedTree(n + 2010);
    }

    public int fetch(int k) {
        int l = 1, r = n;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 二分查找首个满足存活数 mid - query(mid) >= k 的下标
            if (mid - tree.query(mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        int x = q[l];
        // 将元素追加到数组尾部并在树状数组中标记 l 处已删除
        q[++n] = x;
        tree.update(l, 1);
        return x;
    }
}

/**
 * Your MRUQueue object will be instantiated and called as such:
 * MRUQueue obj = new MRUQueue(n);
 * int param_1 = obj.fetch(k);
 */