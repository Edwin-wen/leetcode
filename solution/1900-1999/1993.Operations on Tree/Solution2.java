// clang-format off
// ============================================================================
// 1993. 树上的操作 - 方法二：邻接表 + 显式栈迭代
//
// 【题目描述】
// 给你一棵 n 个节点的树，编号从 0 到 n - 1 ，以父节点数组 parent 的形式给出，其中 parent[i] 是第 i 个节点的父节点。树的根节点为 0 号节点，所以 parent[0] = -1 ，因为它没有父节点。你想要设计一个数据结构实现树里面对节点的加锁，解锁和升级操作。
//
// 数据结构需要支持如下函数：
//
// - Lock：指定用户给指定节点 上锁 ，上锁后其他用户将无法给同一节点上锁。只有当节点处于未上锁的状态下，才能进行上锁操作。
//
// - Unlock：指定用户给指定节点 解锁 ，只有当指定节点当前正被指定用户锁住时，才能执行该解锁操作。
//
// - Upgrade：指定用户给指定节点 上锁 ，并且将该节点的所有子孙节点 解锁 。只有如下 3 个条件 全部 满足时才能执行升级操作：
//
// - 指定节点当前状态为未上锁。
//
// - 指定节点至少有一个上锁状态的子孙节点（可以是 任意 用户上锁的）。
//
// - 指定节点没有任何上锁的祖先节点。
//
// 请你实现 LockingTree 类：
//
// - LockingTree(int[] parent) 用父节点数组初始化数据结构。
//
// - lock(int num, int user) 如果 id 为 user 的用户可以给节点 num 上锁，那么返回 true ，否则返回 false 。如果可以执行此操作，节点 num 会被 id 为 user 的用户 上锁 。
//
// - unlock(int num, int user) 如果 id 为 user 的用户可以给节点 num 解锁，那么返回 true ，否则返回 false 。如果可以执行此操作，节点 num 变为 未上锁 状态。
//
// - upgrade(int num, int user) 如果 id 为 user 的用户可以给节点 num 升级，那么返回 true ，否则返回 false 。如果可以执行此操作，节点 num 会被 升级 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["LockingTree", "lock", "unlock", "unlock", "lock", "upgrade", "lock"]
// [[[-1, 0, 0, 1, 1, 2, 2]], [2, 2], [2, 3], [2, 2], [4, 5], [0, 1], [0, 1]]
// 输出：
// [null, true, false, true, true, true, false]
//
// 解释：
// LockingTree lockingTree = new LockingTree([-1, 0, 0, 1, 1, 2, 2]);
// lockingTree.lock(2, 2); // 返回 true ，因为节点 2 未上锁。
//  // 节点 2 被用户 2 上锁。
// lockingTree.unlock(2, 3); // 返回 false ，因为用户 3 无法解锁被用户 2 上锁的节点。
// lockingTree.unlock(2, 2); // 返回 true ，因为节点 2 之前被用户 2 上锁。
//  // 节点 2 现在变为未上锁状态。
// lockingTree.lock(4, 5); // 返回 true ，因为节点 4 未上锁。
//  // 节点 4 被用户 5 上锁。
// lockingTree.upgrade(0, 1); // 返回 true ，因为节点 0 未上锁且至少有一个被上锁的子孙节点（节点 4）。
//  // 节点 0 被用户 1 上锁，节点 4 变为未上锁。
// lockingTree.lock(0, 1); // 返回 false ，因为节点 0 已经被上锁了。
//
// 提示：
//
// - n == parent.length
//
// - 2 <= n <= 2000
//
// - 对于 i != 0 ，满足 0 <= parent[i] <= n - 1
//
// - parent[0] == -1
//
// - 0 <= num <= n - 1
//
// - 1 <= user <= 10^4
//
// - parent 表示一棵合法的树。
//
// - lock ，unlock 和 upgrade 的调用 总共 不超过 2000 次。
//
// 【算法思路】
// 1. 当树退化为深度达 2000 的长链时，递归 DFS 在部分语言（如 Python 默认递归上限 1000）可能触发栈溢出。
// 2. upgrade 中检查完祖先均未上锁后，改用显式栈 stk 迭代遍历 num 的所有子孙：将 children[num] 入栈，每次弹出节点 x，若已上锁则解锁并置 find = true，再将其子节点压栈。
// 3. 若至少解锁了一个子孙，则给 num 上锁并返回 true。
//
// 【图示推演】
// 显式栈解锁子孙：
//   stk = children[num], find = false
//   while stk 非空: 弹出 x -> 若已锁则解锁且 find = true -> 压入 children[x]
//   若 find 为真，locked[num] = user
//
// 【复杂度分析】
// 时间复杂度：初始化与 upgrade 为 O(n)，lock 与 unlock 为 O(1)。
// 空间复杂度：O(n)，用于存储 locked、children 邻接表及显式栈。
// ============================================================================
// clang-format on

class LockingTree {
    private int[] locked;
    private int[] parent;
    private List<Integer>[] children;

    public LockingTree(int[] parent) {
        int n = parent.length;
        locked = new int[n];
        this.parent = parent;
        children = new List[n];
        Arrays.fill(locked, -1);
        Arrays.setAll(children, i -> new ArrayList<>());
        for (int i = 1; i < n; i++) {
            children[parent[i]].add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (locked[num] == -1) {
            locked[num] = user;
            return true;
        }
        return false;
    }

    public boolean unlock(int num, int user) {
        if (locked[num] == user) {
            locked[num] = -1;
            return true;
        }
        return false;
    }

    public boolean upgrade(int num, int user) {
        int x = num;
        // 沿父节点指针向上检查自身及所有祖先是否均未上锁
        while (x != -1) {
            if (locked[x] != -1) {
                return false;
            }
            x = parent[x];
        }
        boolean find = false;
        Deque<Integer> stk = new ArrayDeque<>();
        stk.addAll(children[num]);
        while (!stk.isEmpty()) {
            int cur = stk.pop();
            // 显式栈迭代遍历子孙，解锁所有已上锁子孙并记录 find
            if (locked[cur] != -1) {
                locked[cur] = -1;
                find = true;
            }
            for (int y : children[cur]) {
                stk.push(y);
            }
        }
        if (!find) {
            return false;
        }
        // 满足全部三个条件，给当前节点 num 上锁
        locked[num] = user;
        return true;
    }
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */
