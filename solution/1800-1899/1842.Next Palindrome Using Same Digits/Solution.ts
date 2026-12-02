// ============================================================================
// 1842. 下个由相同数字构成的回文串 - 方法一：前半段求下一个排列 + 镜像对称
//
// 【算法思路】
// 1. 回文串由前一半（长度为 n/2）唯一决定；若长度 n 为奇数，正中间字符无法变动。
// 2. 对前一半子串执行「下一个字典序排列（Next Permutation）」：从右向左找首个递增对 nums[i] < nums[i+1]，再从右向左找首个大于 nums[i] 的 nums[j] 交换，并将 [i+1, n/2-1] 反转。
// 3. 若前一半已为最大排列（无下一个排列），返回空串；否则将更新后的前一半镜像复制到后一半即可。
//
// 【图示推演】
// 以 num = 「45544554」 为例（n = 8，前半段为 「4554」）：
//   前半段 「4554」 求下一个排列：
//     i=0('4') < '5'，从右找首个 > '4' 的位置 j=2('5')
//     交换得 「5544」，反转 [1..3] 得 「5445」
//   镜像到后半段：「5445」 + 「5445」 = 「54455445」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，求下一个排列与镜像赋值各需线性遍历一次。
// - 空间复杂度：O(n)，字符数组或子串占用 O(n) 空间。
// ============================================================================

function nextPalindrome(num: string): string {
    const nums = num.split('');
    const n = nums.length;
    // 对前半段求下一个排列，无解返回空串
    if (!nextPermutation(nums)) {
        return '';
    }
    for (let i = 0; i < n >> 1; ++i) {
        // 将前半段对称镜像到后半段
        nums[n - 1 - i] = nums[i];
    }
    return nums.join('');
}

function nextPermutation(nums: string[]): boolean {
    const n = nums.length >> 1;
    let i = n - 2;
    // 从右向左寻找前半段首个递增位置 i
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
    // 交换 nums[i] 与 nums[j] 并反转后缀使其最小
    [nums[i], nums[j]] = [nums[j], nums[i]];
    for (i = i + 1, j = n - 1; i < j; ++i, --j) {
        [nums[i], nums[j]] = [nums[j], nums[i]];
    }
    return true;
}
