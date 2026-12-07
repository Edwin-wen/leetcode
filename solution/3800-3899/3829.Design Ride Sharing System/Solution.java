// clang-format off
// ============================================================================
// 3829. 设计共享出行系统 - 方法一：有序集合 + 哈希表
//
// 【题目描述】
// 现在需要设计一个共享出行系统管理乘客的叫车请求和司机的空闲状态。乘客发出叫车请求，司机在系统中陆续变为可用状态。系统需要按照乘客和司机到达的顺序进行匹配。
//
// 实现 RideSharingSystem 类：
//
// - RideSharingSystem() 初始化系统。
//
// - void addRider(int riderId) 添加一个新的乘客，其 ID 为 riderId。
//
// - void addDriver(int driverId) 添加一个新的司机，其 ID 为 driverId。
//
// - int[] matchDriverWithRider() 匹配最早到达的空闲司机和最早等待的乘客，并将这两者从系统中移除。返回一个大小为 2 的整数数组，result = [driverId, riderId]，表示匹配成功。如果没有可用的匹配，返回 [-1, -1]。
//
// - void cancelRider(int riderId) 取消指定 riderId 的乘客的叫车请求，前提是该乘客存在并且尚未被匹配。
//
// 示例 1：
//
// 输入：
//
// ["RideSharingSystem", "addRider", "addDriver", "addRider", "matchDriverWithRider", "addDriver", "cancelRider", "matchDriverWithRider", "matchDriverWithRider"]
//
// [[], [3], [2], [1], [], [5], [3], [], []]
//
// 输出：
//
// [null, null, null, null, [2, 3], null, null, [5, 1], [-1, -1]]
//
// 解释：
//
// RideSharingSystem rideSharingSystem = new RideSharingSystem(); // 初始化系统
//
// rideSharingSystem.addRider(3); // 乘客 3 加入队列
//
// rideSharingSystem.addDriver(2); // 司机 2 加入队列
//
// rideSharingSystem.addRider(1); // 乘客 1 加入队列
//
// rideSharingSystem.matchDriverWithRider(); // 返回 [2, 3]
//
// rideSharingSystem.addDriver(5); // 司机 5 变为可用
//
// rideSharingSystem.cancelRider(3); // 乘客 3 已被匹配，取消操作无效
//
// rideSharingSystem.matchDriverWithRider(); // 返回 [5, 1]
//
// rideSharingSystem.matchDriverWithRider(); // 返回 [-1, -1]
//
// 示例 2：
//
// 输入：
//
// ["RideSharingSystem", "addRider", "addDriver", "addDriver", "matchDriverWithRider", "addRider", "cancelRider", "matchDriverWithRider"]
//
// [[], [8], [8], [6], [], [2], [2], []]
//
// 输出：
//
// [null, null, null, null, [8, 8], null, null, [-1, -1]]
//
// 解释：
//
// RideSharingSystem rideSharingSystem = new RideSharingSystem(); // 初始化系统
//
// rideSharingSystem.addRider(8); // 乘客 8 加入队列
//
// rideSharingSystem.addDriver(8); // 司机 8 加入队列
//
// rideSharingSystem.addDriver(6); // 司机 6 加入队列
//
// rideSharingSystem.matchDriverWithRider(); // 返回 [8, 8]
//
// rideSharingSystem.addRider(2); // 乘客 2 加入队列
//
// rideSharingSystem.cancelRider(2); // 乘客 2 取消
//
// rideSharingSystem.matchDriverWithRider(); // 返回 [-1, -1]
//
// 提示：
//
// - 1 <= riderId, driverId <= 1000
//
// - 每个 riderId 在乘客中是唯一的，且最多被添加一次。
//
// - 每个 driverId 在司机中是唯一的，且最多被添加一次。
//
// - 最多会调用 1000 次 addRider、addDriver、matchDriverWithRider 和 cancelRider。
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
