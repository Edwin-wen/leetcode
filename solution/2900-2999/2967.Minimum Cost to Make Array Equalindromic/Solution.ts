// ============================================================================
// 2967. 使数组成为等数数组的最小代价 - 方法一：预处理 + 排序 + 二分查找
//
// 【算法思路】
// 将所有数变为同一个数 x 的总代价 sum(|nums[i] - x|) 在 x 取数组排序后的中位数时最小，且函数关于中位数单峰（凸函数）。
// 因此最优的目标回文数必在距离中位数最近的几个回文数之中。预先枚举半边 [1, 10^5] 构造所有奇偶长度回文数并排序存入数组 ps。
// 对 nums 排序取中位数 mid，在 ps 中二分定位 mid 附近位置 i，枚举 i - 1、i、i + 1 三个候选回文数计算代价取最小值。
//
// 【图示推演】
// 以 nums = [10, 12, 13, 14, 15] 为例：
//   排序后中位数 mid = nums[2] = 13
//   在回文表 ps 中二分查找 13 -> 邻近回文数为 11 和 22
//   代价 f(11) = |10-11|+|12-11|+|13-11|+|14-11|+|15-11| = 1+1+2+3+4 = 11
//   代价 f(22) = 12+10+9+8+7 = 46 -> 取较小值 11
//
// 【复杂度分析】
// 时间复杂度：O(n log n + log M)，排序 nums 需 O(n log n)，二分查找 O(log M)，计算邻近 3 个回文数代价 O(n)（预处理回文表均摊 O(1)）。
// 空间复杂度：O(M)，M = 2 * 10^5 为预处理回文数组 ps 的大小。
// ============================================================================

const ps = Array(2e5).fill(0);

const init = (() => {
    for (let i = 1; i <= 1e5; ++i) {
        const s: string = i.toString();
        const t1: string = s.split('').reverse().join('');
        const t2: string = s.slice(0, -1).split('').reverse().join('');
        // 枚举左半边镜像构造偶数与奇数长度回文数并排序
        ps[2 * i - 2] = parseInt(s + t1, 10);
        ps[2 * i - 1] = parseInt(s + t2, 10);
    }
    ps.sort((a, b) => a - b);
})();

function minimumCost(nums: number[]): number {
    const search = (x: number): number => {
        let [l, r] = [0, ps.length];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (ps[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const f = (x: number): number => {
        return nums.reduce((acc, v) => acc + Math.abs(v - x), 0);
    };

    nums.sort((a, b) => a - b);
    // 在有序回文表中二分查找中位数位置
    const i: number = search(nums[nums.length >> 1]);
    let ans: number = Number.MAX_SAFE_INTEGER;
    // 枚举中位数邻近的候选回文数，取最小操作代价
    for (let j = i - 1; j <= i + 1; j++) {
        if (j >= 0 && j < ps.length) {
            ans = Math.min(ans, f(ps[j]));
        }
    }
    return ans;
}
