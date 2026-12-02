// ============================================================================
// 870. 优势洗牌 - 方法一：贪心 + 排序（田忌赛马）
//
// 【算法思路】
// 经典「田忌赛马」贪心策略：将 nums1 升序排序，同时将 nums2 的元素连同其原始下标一起按值升序排序。
// 使用双指针 i（指向 nums2 当前剩余最小值）和 j（指向 nums2 当前剩余最大值），从小到大遍历 nums1 的每个元素 v：
// 若 v > nums2[i]，说明 v 能赢下当前最弱对手，直接将其安排到 i 对应的原下标位置并令 i++；否则 v 连最弱对手都赢不了，索性用它去消耗当前最强对手（安排到 j 对应的原下标位置并令 j--）。
//
// 【图示推演】
// 示例：nums1 = [2, 7, 11, 15], nums2 = [1, 10, 4, 11]
// 排序后 nums1 = [2, 7, 11, 15]
// 排序后 nums2(值,原下标) = [(1,0), (4,2), (10,1), (11,3)], i=0, j=3
// v=2  > 1  -> ans[0]=2,  i=1
// v=7  > 4  -> ans[2]=7,  i=2
// v=11 > 10 -> ans[1]=11, i=3
// v=15 > 11 -> ans[3]=15, i=4
// 最终返回 ans = [2, 11, 7, 15]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，主要开销来自对 nums1 和 nums2 下标数组的排序。
// - 空间复杂度：O(n)，需要存储 nums2 的值与原下标映射数组。
// ============================================================================

function advantageCount(nums1: number[], nums2: number[]): number[] {
    const n = nums1.length;
    const idx = Array.from({ length: n }, (_, i) => i);
    // 按 nums2 的值对下标数组升序排序
    idx.sort((i, j) => nums2[i] - nums2[j]);
    nums1.sort((a, b) => a - b);

    const ans = new Array(n).fill(0);
    let left = 0;
    let right = n - 1;
    for (let i = 0; i < n; i++) {
        // 能赢下 nums2 当前最小值时直接配对
        if (nums1[i] > nums2[idx[left]]) {
            ans[idx[left]] = nums1[i];
            left++;
        } else {
            // 赢不了时消耗 nums2 当前最大值
            ans[idx[right]] = nums1[i];
            right--;
        }
    }
    return ans;
}
