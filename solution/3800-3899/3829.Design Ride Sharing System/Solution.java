// clang-format off
// ============================================================================
// 3829. 设计共享出行系统 - 方法一：有序集合 + 哈希表
//
// 【算法思路】
// 为同时支持「按到达顺序匹配最早的司机与乘客」和「按 riderId 快速取消未匹配乘客」，引入全局自增时间戳 t，用两个有序集合 riders、drivers 分别存储 (t, id)，保证最小元素即为最早到达者。
// 另用哈希表 d 记录 riderId -> t 的映射：添加乘客时双写；匹配时弹出两个有序集合的最小元；取消乘客时通过 d 查到对应时间戳 t 并从 riders 中 O(log n) 移除。
//
// 【图示推演】
// 操作序列示意：
//   addRider(3)  -> t=0: riders={(0,3)}, d={3:0}
//   addDriver(2) -> t=1: drivers={(1,2)}
//   addRider(1)  -> t=2: riders={(0,3),(2,1)}, d={3:0,1:2}
//   match()      -> 弹出 drivers 最小元 (1,2) 与 riders 最小元 (0,3) -> 返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：addRider、addDriver、matchDriverWithRider、cancelRider 均为 O(log n)，其中 n 为当前系统中的乘客或司机数。
// - 空间复杂度：O(n)，用于存储有序集合与哈希表。
// ============================================================================
// clang-format on

class RideSharingSystem {
    private int t;
    private TreeSet<int[]> riders;
    private TreeSet<int[]> drivers;
    private Map<Integer, Integer> d;

    public RideSharingSystem() {
        this.t = 0;
        this.riders = new TreeSet<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        this.drivers = new TreeSet<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        this.d = new HashMap<>();
    }

    public void addRider(int riderId) {
        // 记录乘客到达时间戳并插入按时间戳排序的 TreeSet
        d.put(riderId, t);
        riders.add(new int[] {t, riderId});
        t++;
    }

    public void addDriver(int driverId) {
        drivers.add(new int[] {t, driverId});
        t++;
    }

    public int[] matchDriverWithRider() {
        if (riders.isEmpty() || drivers.isEmpty()) {
            return new int[] {-1, -1};
        }
        // 弹出两个 TreeSet 中时间戳最小的司机与乘客完成匹配
        int driverId = drivers.pollFirst()[1];
        int riderId = riders.pollFirst()[1];
        return new int[] {driverId, riderId};
    }

    public void cancelRider(int riderId) {
        Integer time = d.get(riderId);
        if (time != null) {
            // 通过哈希表查到时间戳，从 TreeSet 中移除该乘客
            riders.remove(new int[] {time, riderId});
        }
    }
}

/**
 * Your RideSharingSystem object will be instantiated and called as such:
 * RideSharingSystem obj = new RideSharingSystem();
 * obj.addRider(riderId);
 * obj.addDriver(driverId);
 * int[] param_3 = obj.matchDriverWithRider();
 * obj.cancelRider(riderId);
 */
