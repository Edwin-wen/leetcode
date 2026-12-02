// clang-format off
// ============================================================================
// 2454. 下一个更大元素 IV - 方法一：排序 + 有序集合
//
// 【算法思路】
// 将所有元素构造成 (值, 下标) 二元组，按值降序、值相同时按下标升序排序。按此顺序遍历时，有序集合 ts 中已插入的下标所对应的值都严格大于当前元素（或值相等但在左侧，不会出现在右侧）。
// 对当前下标 i，在有序集合 ts 中查找严格大于 i 的第一个下标 j1（右侧第一个更大元素），再查找严格大于 j1 的第一个下标 j2（右侧第二个更大元素）；若存在则 ans[i] = nums[j2]。
// 查询完毕后将当前下标 i 插入有序集合 ts。
//
// 【图示推演】
// 示例：nums = [2, 4, 0, 9, 6]
// 按值降序: (9,3), (6,4), (4,1), (2,0), (0,2)
// (9,3): ts={} -> ans[3]=-1, 插入3 -> ts={3}
// (6,4): ts={3} -> ans[4]=-1, 插入4 -> ts={3,4}
// (4,1): ts={3,4}, >1 的第2个下标是 4 -> ans[1]=nums[4]=6, 插入1 -> ts={1,3,4}
// (2,0): ts={1,3,4}, >0 的第2个下标是 3 -> ans[0]=nums[3]=9, 插入0 -> ts={0,1,3,4}
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序及每次有序集合查询、插入均为 O(log n)。
// - 空间复杂度：O(n)，用于存储排序数组与有序集合。
// ============================================================================
// clang-format on

class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        int[][] arr = new int[n][0];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {nums[i], i};
        }
        // 按值降序、值相同时按下标升序排列
        Arrays.sort(arr, (a, b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);
        TreeSet<Integer> ts = new TreeSet<>();
        for (int[] pair : arr) {
            int i = pair[1];
            // 连续调用两次 higher 查找 i 右侧的第二个更大元素下标
            Integer j = ts.higher(i);
            if (j != null && ts.higher(j) != null) {
                ans[i] = nums[ts.higher(j)];
            }
            // 将当前下标加入 TreeSet
            ts.add(i);
        }
        return ans;
    }
}