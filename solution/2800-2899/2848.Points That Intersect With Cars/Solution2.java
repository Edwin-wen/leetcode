// clang-format off
// ============================================================================
// 2848. 与车相交的点 - 方法二：哈希表 + 差分 + 排序（离散化扫描线）
//
// 【题目描述】
// 给你一个下标从 0 开始的二维整数数组 nums 表示汽车停放在数轴上的坐标。对于任意下标 i，nums[i] = [start_i, end_i] ，其中 start_i 是第 i 辆车的起点，end_i 是第 i 辆车的终点。
//
// 返回数轴上被车 任意部分 覆盖的整数点的数目。
//
// 示例 1：
//
// 输入：nums = [[3,6],[1,5],[4,7]]
// 输出：7
// 解释：从 1 到 7 的所有点都至少与一辆车相交，因此答案为 7 。
//
// 示例 2：
//
// 输入：nums = [[1,3],[5,8]]
// 输出：7
// 解释：1、2、3、5、6、7、8 共计 7 个点满足至少与一辆车相交，因此答案为 7 。
//
// 提示：
//
// - 1 <= nums.length <= 100
//
// - nums[i].length == 2
//
// - 1 <= start_i <= end_i <= 100
//
// 【算法思路】
// 当坐标范围很大时，用有序映射（或哈希表 + 排序键）仅记录差分的非零端点：d[start] += 1，d[end + 1] -= 1。
// 按坐标升序扫描所有事件点 cur，若当前覆盖计数 s > 0，则区间 [last, cur) 内的 cur - last 个整数点均被覆盖，累加至答案。
//
// 【图示推演】
// 以 nums = [[1,3], [5,8]] 为例：
//   事件点：{1: +1, 4: -1, 5: +1, 9: -1}
//   cur=1: s=0 -> s=1, last=1
//   cur=4: s=1>0 -> ans+=4-1=3, s=0, last=4
//   cur=5: s=0 -> s=1, last=5；cur=9: s=1>0 -> ans+=9-5=4 => 总计 7
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为车辆数，瓶颈在事件点排序。
// 空间复杂度：O(n)，哈希表最多存储 2n 个端点。
// ============================================================================
// clang-format on

class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        // 使用 TreeMap 按坐标升序维护差分事件点
        TreeMap<Integer, Integer> d = new TreeMap<>();
        for (var e : nums) {
            int start = e.get(0), end = e.get(1);
            d.merge(start, 1, Integer::sum);
            d.merge(end + 1, -1, Integer::sum);
        }
        int ans = 0, s = 0, last = 0;
        for (var e : d.entrySet()) {
            int cur = e.getKey(), v = e.getValue();
            // 前一段 [last, cur) 有车辆覆盖时累加段长
            if (s > 0) {
                ans += cur - last;
            }
            // 更新当前覆盖计数与上一事件点坐标
            s += v;
            last = cur;
        }
        return ans;
    }
}
