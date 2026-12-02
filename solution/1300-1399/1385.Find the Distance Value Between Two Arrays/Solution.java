// clang-format off
// ============================================================================
// 1385. 两个数组间的距离值 - 方法一：排序 + 二分查找
// 【算法思路】
// 元素 x 满足「远离」条件等价于 arr2 中不存在落在闭区间 [x - d, x + d] 内的元素。
// 先将 arr2 升序排序，再遍历 arr1 中的每个元素 x，通过二分查找定位 arr2 中第一个大于等于 x - d 的位置 i。
// 若 i 越界（所有元素都小于 x - d）或 arr2[i] > x + d，则说明区间 [x - d, x + d] 内无任何元素，x 合法，答案加 1。
// 【图示推演】
// arr1 = [4, 5, 8], arr2 = [10, 9, 1, 8], d = 2
// 排序 arr2 -> [1, 8, 9, 10]
// x=4: 查 >= 2 -> arr2[1]=8 > 6 (x+d) -> 合法, ans=1
// x=5: 查 >= 3 -> arr2[1]=8 > 7 (x+d) -> 合法, ans=2
// x=8: 查 >= 6 -> arr2[1]=8 <= 10 -> 不合法 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O((m + n) log n)，排序耗时 O(n log n)，m 次二分查找耗时 O(m log n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int ans = 0;
        for (int x : arr1) {
            // 二分查找 x - d 的插入位置（未找到时取 -i - 1）
            int i = Arrays.binarySearch(arr2, x - d);
            i = i < 0 ? -i - 1 : i;
            // 检查 [x - d, x + d] 区间内是否为空
            if (i == arr2.length || arr2[i] > x + d) {
                ++ans;
            }
        }
        return ans;
    }
}
