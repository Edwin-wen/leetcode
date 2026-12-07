// ============================================================================
// 2936. 包含相等值数字块的数量 - 方法二：分治
//
// 【算法思路】
// 设计递归函数 f(l, r) 返回闭区间 [l, r] 内的相等值块数：由于相同值必然连续，若 nums.at(l) == nums.at(r)，说明整个区间全为同一值，直接返回 1。
// 否则将区间从中点 mid 对半切分为 [l, mid] 和 [mid + 1, r] 分别递归求解；合并时若 nums.at(mid) == nums.at(mid + 1)，说明跨中点的同一块被重复计算了 1 次，结果减去 1。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 3, 9, 9] 为例：
//   f(0, 5): nums[0]=1 != nums[5]=9，切分为 [0, 2] 和 [3, 5]
//     f(0, 2): nums[0]=1 == nums[2]=1 -> 直接返回 1（剪枝跳过内部）
//     f(3, 5): 切分为 [3, 4] (返回 2) 和 [5, 5] (返回 1)，中点 4、5 均为 9 -> 2 + 1 - 1 = 2
//   合并：1 + 2 - (nums[2]==nums[3] ? 1 : 0) = 3
//
// 【复杂度分析】
// 时间复杂度：O(m log n)，其中 m 为不同块的个数，只有包含块边界的区间会继续递归分裂。
// 空间复杂度：O(log n)，递归调用栈深度不超过 O(log n)。
// ============================================================================

/**
 * Definition for BigArray.
 * class BigArray {
 *     constructor(elements: number[]);
 *     public at(index: number): number;
 *     public size(): number;
 * }
 */
function countBlocks(nums: BigArray | null): number {
    const f = (l: number, r: number): number => {
        // 区间两端值相等说明整个区间属于同一块，直接剪枝返回 1
        if (nums.at(l) === nums.at(r)) {
            return 1;
        }
        const mid = l + Math.floor((r - l) / 2);
        // 递归统计左右两半区间各自的块数
        const a = f(l, mid);
        const b = f(mid + 1, r);
        // 若中点两侧值相等则跨中点合并为同一块，总块数减 1
        return a + b - (nums.at(mid) === nums.at(mid + 1) ? 1 : 0);
    };
    return f(0, nums.size() - 1);
}
