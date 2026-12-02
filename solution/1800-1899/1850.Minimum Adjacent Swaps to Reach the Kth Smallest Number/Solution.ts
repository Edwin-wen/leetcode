// ============================================================================
// 1850. 邻位交换的最小次数 - 方法一：求 k 次下一个排列 + 逆序对计数
//
// 【算法思路】
// 1. 对原字符串 num 连续执行 k 次「下一个字典序排列（next_permutation）」，得到第 k 个最小妙数 s。
// 2. 记录原串 num 中每个数字 0~9 出现的下标列表 d；随后遍历目标串 s，对相同数字按出现顺序贪心分配原串中对应的下标，得到目标位置映射数组 arr。
// 3. 将原串通过相邻交换变为目标串 s 的最少交换次数，等价于映射数组 arr 的逆序对总数（双重循环统计 arr[j] > arr[i] 且 j < i 的对数）。
//
// 【图示推演】
// 以 num = 「11112」, k = 4 为例：
//   4 次 next_permutation 后 s = 「21111」
//   原串下标：d[1] = [0, 1, 2, 3], d[2] = [4]
//   贪心映射 s -> arr = [4, 0, 1, 2, 3]
//   逆序对：(4,0), (4,1), (4,2), (4,3) 共 4 对 -> 返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(n * (k + n))，求 k 次下一个排列需 O(nk)，双重循环统计逆序对需 O(n^2)。
// - 空间复杂度：O(n)，存储目标串 s、下标列表 d 与映射数组 arr。
// ============================================================================

function getMinSwaps(num: string, k: number): number {
    const n = num.length;
    const s = num.split('');
    for (let i = 0; i < k; ++i) {
        // 调用 k 次 nextPermutation 得到目标串 s
        nextPermutation(s);
    }
    const d: number[][] = Array.from({ length: 10 }, () => []);
    for (let i = 0; i < n; ++i) {
        // 记录原串中每个数字的下标列表
        d[+num[i]].push(i);
    }
    const idx: number[] = Array(10).fill(0);
    const arr: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 按顺序贪心映射目标串为原串下标数组
        arr.push(d[+s[i]][idx[+s[i]]++]);
    }
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < i; ++j) {
            // 统计逆序对个数即为最少相邻交换次数
            if (arr[j] > arr[i]) {
                ans++;
            }
        }
    }
    return ans;
}

function nextPermutation(nums: string[]): boolean {
    const n = nums.length;
    let i = n - 2;
    while (i >= 0 && nums[i] >= nums[i + 1]) {
        i--;
    }
    if (i < 0) {
        return false;
    }
    let j = n - 1;
    while (j >= 0 && nums[i] >= nums[j]) {
        j--;
    }
    [nums[i], nums[j]] = [nums[j], nums[i]];
    for (i = i + 1, j = n - 1; i < j; ++i, --j) {
        [nums[i], nums[j]] = [nums[j], nums[i]];
    }
    return true;
}
