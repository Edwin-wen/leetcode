// clang-format off
// ============================================================================
// 2295. 替换数组中的元素 - 方法一：哈希表
//
// 【算法思路】
// 数组中所有元素互不相同，且每次操作 [x, y] 保证 x 存在、y 不存在。使用哈希表 d 记录每个当前值到其数组下标的映射。
// 依次处理每个操作 [x, y]：通过 d[x] 在 O(1) 时间内定位下标，将 nums[d[x]] 改为 y，同时更新映射 d[y] = d[x]。
//
// 【图示推演】
// 以 nums = [1, 2, 4, 6], operations = [[1,3], [4,7], [6,1]] 为例：
//   初始映射 d = {1:0, 2:1, 4:2, 6:3}
//   [1,3]: nums[0]=3, d[3]=0 -> nums=[3,2,4,6]
//   [4,7]: nums[2]=7, d[7]=2 -> nums=[3,2,7,6]
//   [6,1]: nums[3]=1, d[1]=3 -> nums=[3,2,7,1]。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，建表 O(n)，每次操作 O(1) 共 m 次。
// 空间复杂度：O(n + m)，哈希表存储值到下标的映射。
// ============================================================================
// clang-format on

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> d = new HashMap<>(n);
        for (int i = 0; i < n; ++i) {
            // 建立数组元素值到下标的哈希映射
            d.put(nums[i], i);
        }
        for (var op : operations) {
            int x = op[0], y = op[1];
            // O(1) 定位 x 的下标并替换为 y，同时更新 y 的下标映射
            nums[d.get(x)] = y;
            d.put(y, d.get(x));
        }
        return nums;
    }
}