// clang-format off
// ============================================================================
// 1172. 餐盘栈 - 方法一：栈数组 + 有序集合
//
// 【题目描述】
// 我们把无限数量 ∞ 的栈排成一行，按从左到右的次序从 0 开始编号。每个栈的的最大容量 capacity 都相同。
//
// 实现一个叫「餐盘」的类 DinnerPlates：
//
// - DinnerPlates(int capacity) - 给出栈的最大容量 capacity。
//
// - void push(int val) - 将给出的正整数 val 推入 从左往右第一个 没有满的栈。
//
// - int pop() - 返回 从右往左第一个 非空栈顶部的值，并将其从栈中删除；如果所有的栈都是空的，请返回 -1。
//
// - int popAtStack(int index) - 返回编号 index 的栈顶部的值，并将其从栈中删除；如果编号 index 的栈是空的，请返回 -1。
//
// 示例：
//
// 输入：
// ["DinnerPlates","push","push","push","push","push","popAtStack","push","push","popAtStack","popAtStack","pop","pop","pop","pop","pop"]
// [[2],[1],[2],[3],[4],[5],[0],[20],[21],[0],[2],[],[],[],[],[]]
// 输出：
// [null,null,null,null,null,null,2,null,null,20,21,5,4,3,1,-1]
//
// 解释：
// DinnerPlates D = DinnerPlates(2); // 初始化，栈最大容量 capacity = 2
// D.push(1);
// D.push(2);
// D.push(3);
// D.push(4);
// D.push(5); // 栈的现状为： 2 4
// 1 3 5
// ﹈ ﹈ ﹈
// D.popAtStack(0); // 返回 2。栈的现状为： 4
// 1 3 5
// ﹈ ﹈ ﹈
// D.push(20); // 栈的现状为： 20 4
// 1 3 5
// ﹈ ﹈ ﹈
// D.push(21); // 栈的现状为： 20 4 21
// 1 3 5
// ﹈ ﹈ ﹈
// D.popAtStack(0); // 返回 20。栈的现状为： 4 21
// 1 3 5
// ﹈ ﹈ ﹈
// D.popAtStack(2); // 返回 21。栈的现状为： 4
// 1 3 5
// ﹈ ﹈ ﹈
// D.pop() // 返回 5。栈的现状为： 4
// 1 3
// ﹈ ﹈
// D.pop() // 返回 4。栈的现状为： 1 3
// ﹈ ﹈
// D.pop() // 返回 3。栈的现状为： 1
// ﹈
// D.pop() // 返回 1。现在没有栈。
// D.pop() // 返回 -1。仍然没有栈。
//
// 提示：
//
// - 1 <= capacity <= 20000
//
// - 1 <= val <= 20000
//
// - 0 <= index <= 100000
//
// - 最多会对 push，pop，和 popAtStack 进行 200000 次调用。
//
// 【算法思路】
// 维护动态栈数组 stacks 与有序集合 notFull（仅记录当前未满栈的下标），从而能在 O(log n) 时间内定位最左侧未满栈。
// push(val)：若 notFull 为空则新建栈并压入 val（容量大于 1 时将该新下标加入 notFull）；否则取 notFull 最小下标压入，若栈满则从 notFull 移除。
// popAtStack(index)：越界或目标栈空时返回 -1；弹出栈顶后，若恰好清空了末尾栈，则持续弹出末尾所有空栈并同步清理 notFull，保证 stacks.back() 始终非空以便 pop() 直接调用 popAtStack(stacks.size()-1)；否则将 index 补回 notFull。
//
// 【图示推演】
// capacity = 2
// push(1), push(2), push(3), push(4), push(5):
//   stacks = [[1,2], [3,4], [5]], notFull = {2}
// popAtStack(0) -> 弹出 2:
//   stacks = [[1], [3,4], [5]], index=0 非末尾 -> notFull = {0, 2}
// push(20) -> 取 notFull 最小下标 0:
//   stacks = [[1,20], [3,4], [5]], 栈 0 满 -> notFull = {2}
// pop() -> 调用 popAtStack(2) 弹出 5，末尾栈变空并收缩:
//   stacks = [[1,20], [3,4]], notFull = {}
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，共 n 次操作，每次有序集合读写耗时 O(log n)，末尾空栈收缩均摊 O(1)；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class DinnerPlates {
    private int capacity;
    private List<Deque<Integer>> stacks = new ArrayList<>();
    private TreeSet<Integer> notFull = new TreeSet<>();

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
    }

    public void push(int val) {
        // 没有可用未满栈时新增一个栈，容量大于 1 则记录进 TreeSet
        if (notFull.isEmpty()) {
            stacks.add(new ArrayDeque<>());
            stacks.get(stacks.size() - 1).push(val);
            if (capacity > 1) {
                notFull.add(stacks.size() - 1);
            }
        } else {
            // 借助 TreeSet.first() 获取最左未满栈，压满后 pollFirst() 移出
            int index = notFull.first();
            stacks.get(index).push(val);
            if (stacks.get(index).size() == capacity) {
                notFull.pollFirst();
            }
        }
    }

    public int pop() {
        return popAtStack(stacks.size() - 1);
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        int val = stacks.get(index).pop();
        // 若最右栈弹出后为空，持续收缩尾部空栈；否则把 index 标记回未满
        if (index == stacks.size() - 1 && stacks.get(stacks.size() - 1).isEmpty()) {
            while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
                notFull.remove(stacks.size() - 1);
                stacks.remove(stacks.size() - 1);
            }
        } else {
            notFull.add(index);
        }
        return val;
    }
}

/**
 * Your DinnerPlates object will be instantiated and called as such:
 * DinnerPlates obj = new DinnerPlates(capacity);
 * obj.push(val);
 * int param_2 = obj.pop();
 * int param_3 = obj.popAtStack(index);
 */