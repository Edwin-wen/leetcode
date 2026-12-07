// clang-format off
// ============================================================================
// 3508. 设计路由器 - 方法一：哈希表 + 队列 + 二分查找
// 【题目描述】
// 请你设计一个数据结构来高效管理网络路由器中的数据包。每个数据包包含以下属性：
//
// - source：生成该数据包的机器的唯一标识符。
//
// - destination：目标机器的唯一标识符。
//
// - timestamp：该数据包到达路由器的时间戳。
//
// 实现 Router 类：
//
// Router(int memoryLimit)：初始化路由器对象，并设置固定的内存限制。
//
// - memoryLimit 是路由器在任意时间点可以存储的 最大 数据包数量。
//
// - 如果添加一个新数据包会超过这个限制，则必须移除 最旧的 数据包以腾出空间。
//
// bool addPacket(int source, int destination, int timestamp)：将具有给定属性的数据包添加到路由器。
//
// - 如果路由器中已经存在一个具有相同 source、destination 和 timestamp 的数据包，则视为重复数据包。
//
// - 如果数据包成功添加（即不是重复数据包），返回 true；否则返回 false。
//
// int[] forwardPacket()：以 FIFO（先进先出）顺序转发下一个数据包。
//
// - 从存储中移除该数据包。
//
// - 以数组 [source, destination, timestamp] 的形式返回该数据包。
//
// - 如果没有数据包可以转发，则返回空数组。
//
// int getCount(int destination, int startTime, int endTime)：
//
// - 返回当前存储在路由器中（即尚未转发）的，且目标地址为指定 destination 且时间戳在范围 [startTime, endTime]（包括两端）内的数据包数量。
//
// 注意：对于 addPacket 的查询会按照 timestamp 的非递减顺序进行。
//
// 示例 1：
//
// 输入：
//
// ["Router", "addPacket", "addPacket", "addPacket", "addPacket", "addPacket", "forwardPacket", "addPacket", "getCount"]
//
// [[3], [1, 4, 90], [2, 5, 90], [1, 4, 90], [3, 5, 95], [4, 5, 105], [], [5, 2, 110], [5, 100, 110]]
//
// 输出：
//
// [null, true, true, false, true, true, [2, 5, 90], true, 1]
//
// 解释：
//
// Router router = new Router(3); // 初始化路由器，内存限制为 3。
//
// router.addPacket(1, 4, 90); // 数据包被添加，返回 True。
//
// router.addPacket(2, 5, 90); // 数据包被添加，返回 True。
//
// router.addPacket(1, 4, 90); // 这是一个重复数据包，返回 False。
//
// router.addPacket(3, 5, 95); // 数据包被添加，返回 True。
//
// router.addPacket(4, 5, 105); // 数据包被添加，[1, 4, 90] 被移除，因为数据包数量超过限制，返回 True。
//
// router.forwardPacket(); // 转发数据包 [2, 5, 90] 并将其从路由器中移除。
//
// router.addPacket(5, 2, 110); // 数据包被添加，返回 True。
//
// router.getCount(5, 100, 110); // 唯一目标地址为 5 且时间在 [100, 110] 范围内的数据包是 [4, 5, 105]，返回 1。
//
// 示例 2：
//
// 输入：
//
// ["Router", "addPacket", "forwardPacket", "forwardPacket"]
//
// [[2], [7, 4, 90], [], []]
//
// 输出：
//
// [null, true, [7, 4, 90], []]
//
// 解释：
//
// Router router = new Router(2); // 初始化路由器，内存限制为 2。
//
// router.addPacket(7, 4, 90); // 返回 True。
//
// router.forwardPacket(); // 返回 [7, 4, 90]。
//
// router.forwardPacket(); // 没有数据包可以转发，返回 []。
//
// 提示：
//
// - 2 <= memoryLimit <= 10^5
//
// - 1 <= source, destination <= 2 * 10^5
//
// - 1 <= timestamp <= 10^9
//
// - 1 <= startTime <= endTime <= 10^9
//
// - addPacket、forwardPacket 和 getCount 方法的总调用次数最多为 10^5。
//
// - 对于 addPacket 的查询，timestamp 按非递减顺序给出。
//
// 【算法思路】
// 需要同时支持 O(1) 判重、O(1) FIFO 淘汰/转发以及 O(log n) 按目的地与时间区间统计，因此组合四种数据结构：哈希集合 vis 存三元组判重，双端队列 q 按到达顺序缓存数据包，哈希表 d[dest] 存该目的地所有到达包的时间戳（按题目保证单调递增），哈希表 idx[dest] 记录该目的地已被转发的包数量（逻辑左边界）。
// addPacket：先在 vis 中判重；若队列已达 memoryLimit 则先调用 forwardPacket 淘汰最旧包；再入队、记录 vis 并追加时间戳到 d[destination]。
// forwardPacket：弹出队首包，从 vis 移除并令 idx[d]++（无需从时间戳数组头部删除，避免 O(n) 移动）。getCount：在 d[destination] 从 idx[destination] 开始的未转发有序后缀上二分查找 [startTime, endTime] 的元素个数。
// 【图示推演】
// 假设 memoryLimit = 2：
//   addPacket(1, 10, 5)  -> q=[(1,10,5)], d[10]=[5], idx[10]=0
//   addPacket(2, 10, 8)  -> q=[(1,10,5),(2,10,8)], d[10]=[5,8], idx[10]=0
//   addPacket(3, 10, 12) -> 满容先淘汰 (1,10,5) -> idx[10]=1; 再入队 -> d[10]=[5,8,12]
//   getCount(10, 5, 12)  -> 仅在 d[10][1..] = [8,12] 上二分 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：addPacket 与 forwardPacket 均为均摊 O(1)，getCount 为 O(log n)（n 为该目的地历史数据包数）。
// 空间复杂度：O(Q)，其中 Q 为 addPacket 的总调用次数。
// ============================================================================
// clang-format on

class Router {
    private int lim;
    private Set<Key> vis = new HashSet<>();
    private Deque<int[]> q = new ArrayDeque<>();
    private Map<Integer, Integer> idx = new HashMap<>();
    private Map<Integer, List<Integer>> d = new HashMap<>();

    public Router(int memoryLimit) {
        this.lim = memoryLimit;
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        Key x = f(source, destination, timestamp);
        // 通过 record Key 在 HashSet 中判重，重复包直接返回 false
        if (vis.contains(x)) {
            return false;
        }
        vis.add(x);
        // 队列达到内存上限时先调用 forwardPacket 移除最旧包
        if (q.size() >= lim) {
            forwardPacket();
        }
        q.offer(new int[] {source, destination, timestamp});
        d.computeIfAbsent(destination, k -> new ArrayList<>()).add(timestamp);
        return true;
    }

    public int[] forwardPacket() {
        if (q.isEmpty()) {
            return new int[] {};
        }
        int[] packet = q.poll();
        int s = packet[0], d_ = packet[1], t = packet[2];
        vis.remove(f(s, d_, t));
        idx.merge(d_, 1, Integer::sum);
        return new int[] {s, d_, t};
    }

    private Key f(int a, int b, int c) {
        return new Key(a, b, c);
    }

    private record Key(int a, int b, int c) {}

    public int getCount(int destination, int startTime, int endTime) {
        List<Integer> ls = d.getOrDefault(destination, List.of());
        int k = idx.getOrDefault(destination, 0);
        // 在未转发后缀 [k, ls.size()) 上二分查找 [startTime, endTime] 区间个数
        int i = lowerBound(ls, startTime, k);
        int j = lowerBound(ls, endTime + 1, k);
        return j - i;
    }

    private int lowerBound(List<Integer> list, int target, int fromIndex) {
        int l = fromIndex, r = list.size();
        while (l < r) {
            int m = (l + r) >>> 1;
            if (list.get(m) < target) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }
}

/**
 * Your Router object will be instantiated and called as such:
 * Router obj = new Router(memoryLimit);
 * boolean param_1 = obj.addPacket(source,destination,timestamp);
 * int[] param_2 = obj.forwardPacket();
 * int param_3 = obj.getCount(destination,startTime,endTime);
 */
