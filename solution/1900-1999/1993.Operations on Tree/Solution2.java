// clang-format off
// ============================================================================
// 1993. 树上的操作 - 方法二：邻接表 + 显式栈迭代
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
