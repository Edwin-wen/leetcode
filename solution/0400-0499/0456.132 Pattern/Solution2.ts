// ============================================================================
// 456. 132 模式 - 方法二：离散化 + 树状数组
//
// 【题目描述】
// 给你一个整数数组 nums ，数组中共有 n 个整数。132 模式的子序列 由三个整数 nums[i]、nums[j] 和 nums[k] 组成，并同时满足：i 和 nums[i] 。
//
// 如果 nums 中存在 132 模式的子序列 ，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：nums = [1,2,3,4]
// 输出：false
// 解释：序列中不存在 132 模式的子序列。
//
// 示例 2：
//
// 输入：nums = [3,1,4,2]
// 输出：true
// 解释：序列中有 1 个 132 模式的子序列： [1, 4, 2] 。
//
// 示例 3：
//
// 输入：nums = [-1,3,2,0]
// 输出：true
// 解释：序列中有 3 个 132 模式的的子序列：[-1, 3, 2]、[-1, 3, 0] 和 [-1, 2, 0] 。
//
// 提示：
//
// - n == nums.length
//
// - 1
//
// - -10^9
//
// 【算法思路】
// 预处理前缀最小值数组 left，其中 left[j] 表示 nums[0..j-1] 中的最小值，即以 nums[j] 作为「3」时最优的左侧「1」。
// 对 nums 所有数值排序去重进行离散化映射，使用树状数组动态维护在位置 j 右侧出现过的元素频次。
// 从右向左枚举中间位置 j：将 nums[j] 与 left[j] 分别离散化为 x 与 y；若 x > y 且树状数组中区间 (y, x - 1] 的元素个数大于 0（即 query(x - 1) > query(y)），说明右侧存在满足 left[j] < nums[k] < nums[j] 的元素，返回 true；否则将 x 加入树状数组。
//
// 【图示推演】
// 以 nums = [3, 1, 4, 2] 为例，离散化映射 {1->1, 2->2, 3->3, 4->4}：
// left = [inf, 3, 1, 1, 1]（left[j] 为下标 j 左侧最小值）
// j=3(val=2): left[3]=1, x=2, y=1 -> query(1)-query(1)=0 -> 更新 tree(2, +1)
// j=2(val=4): left[2]=1, x=4, y=1 -> query(3)-query(1)=1 > 0 -> 命中 2！返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化与 n 次树状数组单点更新、前缀查询均耗时 O(log n)。
// 空间复杂度：O(n)，用于存储离散化数组、前缀最小值及树状数组。
// ============================================================================

class BinaryIndextedTree {
    n: number;
    c: number[];

    constructor(n: number) {
        this.n = n;
        this.c = new Array(n + 1).fill(0);
    }

    update(x: number, val: number): void {
        while (x <= this.n) {
            this.c[x] += val;
            x += x & -x;
        }
    }

    query(x: number): number {
        let s = 0;
        while (x) {
            s += this.c[x];
            x -= x & -x;
        }
        return s;
    }
}

function find132pattern(nums: number[]): boolean {
    let s: number[] = [...nums];
    s.sort((a, b) => a - b);
    const n = nums.length;
    const left: number[] = new Array(n + 1).fill(1 << 30);
    let m = 0;
    for (let i = 0; i < n; ++i) {
        left[i + 1] = Math.min(left[i], nums[i]);
        if (i == 0 || s[i] != s[i - 1]) {
            // 在求前缀最小值 left 的同时完成排序数组 s 的去重
            s[m++] = s[i];
        }
    }
    s = s.slice(0, m);
    const tree = new BinaryIndextedTree(m);
    for (let i = n - 1; i >= 0; --i) {
        const x = search(s, nums[i]);
        const y = search(s, left[i]);
        if (x > y && tree.query(x - 1) > tree.query(y)) {
            return true;
        }
        // 查询右侧已插入元素中大于 y 且小于 x 的数量是否至少为 1
        tree.update(x, 1);
    }
    return false;
}

// 二分定位 x 在离散化数组 s 中的 1-based 下标
function search(nums: number[], x: number): number {
    let l = 0,
        r = nums.length - 1;
    while (l < r) {
        const mid = (l + r) >> 1;
        if (nums[mid] >= x) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    return l + 1;
}
