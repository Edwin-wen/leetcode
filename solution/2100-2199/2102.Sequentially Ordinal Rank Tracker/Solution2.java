// clang-format off
// ============================================================================
// 2102. 序列顺序查询 - 方法二：对顶堆（双优先队列）
//
// 【题目描述】
// 一个观光景点由它的名字 name 和景点评分 score 组成，其中 name 是所有观光景点中 唯一 的字符串，score 是一个整数。景点按照最好到最坏排序。景点评分 越高 ，这个景点越好。如果有两个景点的评分一样，那么 字典序较小 的景点更好。
//
// 你需要搭建一个系统，查询景点的排名。初始时系统里没有任何景点。这个系统支持：
//
// - 添加 景点，每次添加 一个 景点。
//
// - 查询 已经添加景点中第 i 好 的景点，其中 i 是系统目前位置查询的次数（包括当前这一次）。
//
// - 比方说，如果系统正在进行第 4 次查询，那么需要返回所有已经添加景点中第 4 好的。
//
// 注意，测试数据保证 任意查询时刻 ，查询次数都 不超过 系统中景点的数目。
//
// 请你实现 SORTracker 类：
//
// - SORTracker() 初始化系统。
//
// - void add(string name, int score) 向系统中添加一个名为 name 评分为 score 的景点。
//
// - string get() 查询第 i 好的景点，其中 i 是目前系统查询的次数（包括当前这次查询）。
//
// 示例：
//
// 输入：
// ["SORTracker", "add", "add", "get", "add", "get", "add", "get", "add", "get", "add", "get", "get"]
// [[], ["bradford", 2], ["branford", 3], [], ["alps", 2], [], ["orland", 2], [], ["orlando", 3], [], ["alpine", 2], [], []]
// 输出：
// [null, null, null, "branford", null, "alps", null, "bradford", null, "bradford", null, "bradford", "orland"]
//
// 解释：
// SORTracker tracker = new SORTracker(); // 初始化系统
// tracker.add("bradford", 2); // 添加 name="bradford" 且 score=2 的景点。
// tracker.add("branford", 3); // 添加 name="branford" 且 score=3 的景点。
// tracker.get(); // 从好到坏的景点为：branford ，bradford 。
//  // 注意到 branford 比 bradford 好，因为它的 评分更高 (3 > 2) 。
//  // 这是第 1 次调用 get() ，所以返回最好的景点："branford" 。
// tracker.add("alps", 2); // 添加 name="alps" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, alps, bradford 。
//  // 注意 alps 比 bradford 好，虽然它们评分相同，都为 2 。
//  // 这是因为 "alps" 字典序 比 "bradford" 小。
//  // 返回第 2 好的地点 "alps" ，因为当前为第 2 次调用 get() 。
// tracker.add("orland", 2); // 添加 name="orland" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, alps, bradford, orland 。
//  // 返回 "bradford" ，因为当前为第 3 次调用 get() 。
// tracker.add("orlando", 3); // 添加 name="orlando" 且 score=3 的景点。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alps, bradford, orland 。
//  // 返回 "bradford".
// tracker.add("alpine", 2); // 添加 name="alpine" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alpine, alps, bradford, orland 。
//  // 返回 "bradford" 。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alpine, alps, bradford, orland 。
//  // 返回 "orland" 。
//
// 提示：
//
// - name 只包含小写英文字母，且每个景点名字互不相同。
//
// - 1 <= name.length <= 10
//
// - 1 <= score <= 10^5
//
// - 任意时刻，调用 get 的次数都不超过调用 add 的次数。
//
// - 总共 调用 add 和 get 不超过 4 * 10^4
//
// 【算法思路】
// 1. 由于 get 查询的名次严格从 1 开始逐次递增 1，可用对顶堆将景点分为两部分：good 堆存前 k 好的景点（堆顶为其中最差者，即第 k 好），bad 堆存其余较差景点（堆顶为其中最好者）。
// 2. add(name, score) 时：先将新景点压入 good 堆，再将 good 堆顶（最差者）弹出转入 bad 堆，保持 good 堆大小不变且所有元素优于 bad 堆。
// 3. get() 时：将 bad 堆顶（剩余最好者）弹出压入 good 堆，此时 good 堆大小加 1，其堆顶恰好为当前第 i 好的景点。
//
// 【图示推演】
// 初始: good=[], bad=[]
// add(「bradford」,2): good->bad => good=[], bad=[(2,bradford)]
// add(「branford」,3): good->bad => good=[], bad=[(3,branford),(2,bradford)]
// get(): bad 顶 (3,branford) 移入 good => good 顶 「branford」
// add(「alps」,2): 先入 good 再把最差 (2,alps) 移入 bad
// get(): bad 顶 (2,alps) 移入 good => good 顶 「alps」
//
// 【复杂度分析】
// 时间复杂度：单次 add 与 get 均为 O(log n)，其中 n 为已添加景点数。
// 空间复杂度：O(n)，两个优先队列共存储 n 个景点。
// ============================================================================
// clang-format on

class SORTracker {
    // good 堆顶为已公布前 k 名中最差者，bad 堆顶为未公布中最好者
    private PriorityQueue<Map.Entry<Integer, String>> good = new PriorityQueue<>(
        (a, b)
            -> a.getKey().equals(b.getKey()) ? b.getValue().compareTo(a.getValue())
                                             : a.getKey() - b.getKey());
    private PriorityQueue<Map.Entry<Integer, String>> bad = new PriorityQueue<>(
        (a, b)
            -> a.getKey().equals(b.getKey()) ? a.getValue().compareTo(b.getValue())
                                             : b.getKey() - a.getKey());

    public SORTracker() {
    }

    public void add(String name, int score) {
        // 插入时经 good 过滤，将最差者移入 bad 保持两堆有序分界
        good.offer(Map.entry(score, name));
        bad.offer(good.poll());
    }

    public String get() {
        // 查询时从 bad 晋升最好者进入 good，堆顶即为第 i 好景点
        good.offer(bad.poll());
        return good.peek().getValue();
    }
}

/**
 * Your SORTracker object will be instantiated and called as such:
 * SORTracker obj = new SORTracker();
 * obj.add(name,score);
 * String param_2 = obj.get();
 */