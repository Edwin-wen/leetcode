// ============================================================================
// 3942. 排序排列的最少操作数 - 方法一：分类讨论
//
// 【算法思路】
// 左旋与整体反转只能保持环上的相邻关系，因此排列可排序当且仅当从 0 出发沿环顺时针（步长 +1）或逆时针（步长 -1）单调递增。
// 找到 0 的下标 zero：若顺时针递增，可直接左旋 zero 次，或「反转 + 左旋 (n-zero) 次 + 反转」共 n - zero + 2 次；若逆时针递增，可「左旋 (zero+1) 次 + 反转」共 zero + 2 次，或「反转 + 左旋 (n-zero-1) 次」共 n - zero 次。取所有合法方案的最小值，均不合法则返回 -1。
//
// 【图示推演】
// 示例：nums = [0, 2, 1], n = 3, zero = 0
// 顺时针 check(+1): 0 -> 2 -> 1 (2 > 1 失败)
// 逆时针 check(-1): 0 -> 1 -> 2 (递增成立)
//   方案1 (先旋后翻): zero + 2 = 2
//   方案2 (先翻后旋): n - zero = 3 => 取最小值 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，查找 0 与两次环序校验各耗时 O(n)。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================

function minOperations(nums: number[]): number {
    const n = nums.length;

    // 查找元素 0 的下标位置
    const zero = nums.indexOf(0);

    // 验证从 0 出发沿环步长 step 是否单调递增
    const check = (step: number): boolean => {
        for (let i = 1; i < n; i++) {
            const prev = (zero + (i - 1) * step + n) % n;
            const curr = (zero + i * step + n) % n;

            if (nums[prev] > nums[curr]) {
                return false;
            }
        }

        return true;
    };

    let ans = Number.MAX_SAFE_INTEGER;

    // 顺时针递增与逆时针递增分别更新最少操作次数
    if (check(1)) {
        ans = Math.min(ans, zero);
        ans = Math.min(ans, n - zero + 2);
    }

    if (check(-1)) {
        ans = Math.min(ans, zero + 2);
        ans = Math.min(ans, n - zero);
    }

    return ans === Number.MAX_SAFE_INTEGER ? -1 : ans;
}
