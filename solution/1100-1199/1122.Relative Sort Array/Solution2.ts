// ============================================================================
// 1122. 数组的相对排序 - 方法二：计数排序
// 【算法思路】
// 由于元素值域较小（0 <= arr1[i] <= 1000），先用计数数组 cnt 统计 arr1 中每个值的出现次数，并记录最小值 mi 与最大值 mx。
// 先按 arr2 的顺序将对应元素按出现次数填入答案数组并清零计数；再从 mi 到 mx 升序遍历剩余计数非零的元素，依次填入答案末尾。
// 【图示推演】
// 示例：arr1 = [2,3,1,3,2,7], arr2 = [2,1,3]
// 计数 cnt: 1->1, 2->2, 3->2, 7->1
// 按 arr2 输出: 2,2 -> 1 -> 3,3（对应计数清零）
// 扫描剩余 [mi..mx]: 7->1 输出 7
// 最终结果: [2, 2, 1, 3, 3, 7]
// 【复杂度分析】
// 时间复杂度：O(n + m + U)，其中 U <= 1001 为值域范围。
// 空间复杂度：O(U)，用于计数数组 cnt。
// ============================================================================

function relativeSortArray(arr1: number[], arr2: number[]): number[] {
    const cnt = Array(1001).fill(0);
    let mi = Number.POSITIVE_INFINITY;
    let mx = Number.NEGATIVE_INFINITY;

    for (const x of arr1) {
        // 统计频次并更新值域边界 mi、mx
        cnt[x]++;
        mi = Math.min(mi, x);
        mx = Math.max(mx, x);
    }

    const ans: number[] = [];
    for (const x of arr2) {
        // 按 arr2 顺序依次输出对应元素
        while (cnt[x]) {
            cnt[x]--;
            ans.push(x);
        }
    }

    // 按值升序输出剩余元素
    for (let i = mi; i <= mx; i++) {
        while (cnt[i]) {
            cnt[i]--;
            ans.push(i);
        }
    }

    return ans;
}
