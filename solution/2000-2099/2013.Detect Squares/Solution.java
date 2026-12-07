// clang-format off
// ============================================================================
// 2013. 检测正方形 - 方法一：嵌套哈希表
//
// 【题目描述】
// 给你一个在 X-Y 平面上的点构成的数据流。设计一个满足下述要求的算法：
//
// - 添加 一个在数据流中的新点到某个数据结构中。可以添加 重复 的点，并会视作不同的点进行处理。
//
// - 给你一个查询点，请你从数据结构中选出三个点，使这三个点和查询点一同构成一个 面积为正 的 轴对齐正方形 ，统计 满足该要求的方案数目。
//
// 轴对齐正方形 是一个正方形，除四条边长度相同外，还满足每条边都与 x-轴 或 y-轴 平行或垂直。
//
// 实现 DetectSquares 类：
//
// - DetectSquares() 使用空数据结构初始化对象
//
// - void add(int[] point) 向数据结构添加一个新的点 point = [x, y]
//
// - int count(int[] point) 统计按上述方式与点 point = [x, y] 共同构造 轴对齐正方形 的方案数。
//
// 示例：
//
// [图示见题面]
//
// 输入：
// ["DetectSquares", "add", "add", "add", "count", "count", "add", "count"]
// [[], [[3, 10]], [[11, 2]], [[3, 2]], [[11, 10]], [[14, 8]], [[11, 2]], [[11, 10]]]
// 输出：
// [null, null, null, null, 1, 0, null, 2]
//
// 解释：
// DetectSquares detectSquares = new DetectSquares();
// detectSquares.add([3, 10]);
// detectSquares.add([11, 2]);
// detectSquares.add([3, 2]);
// detectSquares.count([11, 10]); // 返回 1 。你可以选择：
//  // - 第一个，第二个，和第三个点
// detectSquares.count([14, 8]); // 返回 0 。查询点无法与数据结构中的这些点构成正方形。
// detectSquares.add([11, 2]); // 允许添加重复的点。
// detectSquares.count([11, 10]); // 返回 2 。你可以选择：
//  // - 第一个，第二个，和第三个点
//  // - 第一个，第三个，和第四个点
//
// 提示：
//
// - point.length == 2
//
// - 0 <= x, y <= 1000
//
// - 调用 add 和 count 的 总次数 最多为 5000
//
// 【算法思路】
// 使用嵌套哈希表 cnt[x][y] 记录平面上每个点 (x, y) 出现的次数，add(x, y) 只需将对应计数加 1。
// 查询 count(x1, y1) 时，枚举数据流中所有不同的横坐标 x2（x2 != x1），由此确定正方形的边长 d = x2 - x1（面积为正）。
// 固定底边 (x1, y1)-(x2, y1) 后，另外两个顶点唯一落在上方 (x1, y1 + d), (x2, y1 + d) 或下方 (x1, y1 - d), (x2, y1 - d)，分别将三个顶点的出现次数相乘并累加即可。
//
// 【图示推演】
// 已添加点：(3,10), (11,2), (3,2)，查询 (x1, y1) = (11, 10)：
//   枚举 x2 = 3 -> d = 3 - 11 = -8
//   上方 y1 + d = 2 -> 点 (3,10), (11,2), (3,2) 计数均为 1 -> 乘积 1*1*1 = 1
//   下方 y1 - d = 18 -> 计数为 0 -> 乘积 0  ==> 返回 1
//
// 【复杂度分析】
// 时间复杂度：add 为 O(1)，count 为 O(X)，其中 X 为不同横坐标的数量（不超过 1001）。
// 空间复杂度：O(n)，其中 n 为添加的点数。
// ============================================================================
// clang-format on

class DetectSquares {
    private Map<Integer, Map<Integer, Integer>> cnt = new HashMap<>();

    public DetectSquares() {
    }

    public void add(int[] point) {
        int x = point[0], y = point[1];
        // 将点 (x, y) 存入按横坐标分组的嵌套哈希表并计数
        cnt.computeIfAbsent(x, k -> new HashMap<>()).merge(y, 1, Integer::sum);
    }

    public int count(int[] point) {
        int x1 = point[0], y1 = point[1];
        if (!cnt.containsKey(x1)) {
            return 0;
        }
        int ans = 0;
        for (var e : cnt.entrySet()) {
            int x2 = e.getKey();
            // 枚举不同横坐标 x2，计算有向边长 d = x2 - x1
            if (x2 != x1) {
                int d = x2 - x1;
                var cnt1 = cnt.get(x1);
                var cnt2 = e.getValue();
                // 累加 y1 + d 与 y1 - d 两种对称正方形的组合方案数
                ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 + d, 0)
                    * cnt2.getOrDefault(y1 + d, 0);
                ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 - d, 0)
                    * cnt2.getOrDefault(y1 - d, 0);
            }
        }
        return ans;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares obj = new DetectSquares();
 * obj.add(point);
 * int param_2 = obj.count(point);
 */