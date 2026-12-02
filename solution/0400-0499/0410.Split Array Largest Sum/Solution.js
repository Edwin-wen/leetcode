// ============================================================================
// 410. 分割数组的最大值 - 方法一：二分查找 + 贪心校验
//
// 【算法思路】
// 子数组和的最大值上限 mx 越大，所需划分的连续段数越少，可行性具有单调性，因此可对答案进行二分查找。
// 二分的下界为数组元素最大值 max(nums)（每段至少含 1 个元素），上界为所有元素总和 sum(nums)（整组不分段）。
// 校验函数 check(mx) 贪心地从左向右累加，当当前段和超过 mx 时新开一段，最后判断所需段数是否不超过 k（不足 k 段可任意再拆分满足恰好 k 段）。
//
// 【图示推演】
// 以 nums = [7, 2, 5, 10, 8], k = 2 为例：
//   初始区间: left = 10 (max), right = 32 (sum)
//   mid = 21 -> 分组 [7,2,5] | [10,8]，段数 2 <= 2 可行 -> right = 21
//   mid = 15 -> [7,2,5] | [10] | [8]，段数 3 > 2 不可行 -> left = 16
//   ... 最终收敛到 left = 18（对应 [7,2,5] 和 [10,8]）
//
// 【复杂度分析】
// 时间复杂度：O(n log(sum - max))，二分次数为 O(log(sum))，每次贪心校验耗时 O(n)。
// 空间复杂度：O(1)，仅使用常数级变量。
//
// 【语言实现说明】
// JS 版本在 check(mx) 中将初始段和设为 0、已切分次数 cnt 设为 0，每次超限时递增 cnt，若 cnt 达到 k 说明至少需要 k + 1 段，可提前返回 false。
// ============================================================================

/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number}
 */
var splitArray = function (nums, k) {
    // 确定二分值域 [max(nums), sum(nums)]
    let l = Math.max(...nums);
    let r = nums.reduce((a, b) => a + b);

    const check = mx => {
        let [s, cnt] = [0, 0];
        for (const x of nums) {
            s += x;
            if (s > mx) {
                s = x;
                // 需要切出超过 k 段（cnt 达到 k 次切分）时提前判定不可行
                if (++cnt === k) return false;
            }
        }
        return true;
    };

    // 二分收窄区间寻找最小合法上限
    while (l < r) {
        const mid = (l + r) >> 1;
        if (check(mid)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l;
};
