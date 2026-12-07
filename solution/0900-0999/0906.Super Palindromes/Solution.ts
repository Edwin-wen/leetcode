// ============================================================================
// 906. 超级回文数 - 方法一：预处理 + 枚举
// 【题目描述】
// 如果一个正整数自身是回文数，而且它也是一个回文数的平方，那么我们称这个数为 超级回文数 。
//
// 现在，给你两个以字符串形式表示的正整数 left 和 right ，统计并返回区间 [left, right] 中的 超级回文数 的数目。
//
// 示例 1：
//
// 输入：left = "4", right = "1000"
// 输出：4
// 解释：4、9、121 和 484 都是超级回文数。
// 注意 676 不是超级回文数：26 * 26 = 676 ，但是 26 不是回文数。
//
// 示例 2：
//
// 输入：left = "1", right = "2"
// 输出：1
//
// 提示：
//
// - 1 <= left.length, right.length <= 18
//
// - left 和 right 仅由数字（0 - 9）组成。
//
// - left 和 right 不含前导零。
//
// - left 和 right 表示的整数在区间 [1, 10^18 - 1] 内。
//
// - left 小于等于 right 。
//
// 【算法思路】
// 1. 超级回文数 x = p^2 < 10^18，因此其平方根 p < 10^9 且 p 本身是回文数。
// 2. 枚举 p 的前半部分 i ∈ [1, 10^5]，将 i 的字符串形式 s 与其反转拼接，分别构造偶数长度回文 (s + reverse(s)) 和奇数长度回文 (s + reverse(s[:-1]))，预处理存入数组 ps。
// 3. 查询时遍历 ps 中所有回文数 p，计算 x = p^2，若 x ∈ [left, right] 且 x 也是回文数，则答案加 1。
// 【图示推演】
// 以 left = 「4」, right = 「1000」 为例：
//   i=1 -> 构造回文 p=11(p^2=121, 回文✓), p=1(p^2=1<4)
//   i=2 -> 构造回文 p=22(p^2=484, 回文✓), p=2(p^2=4, 回文✓)
//   i=3 -> 构造回文 p=33(p^2=1089>1000), p=3(p^2=9, 回文✓)
//   区间内共 4 个超级回文数：4, 9, 121, 484。
// 【复杂度分析】
// 时间复杂度：O(M^(1/4) * log M)，其中 M <= 10^18，预处理约 2*10^5 个回文数，每次回文判断 O(log M)。
// 空间复杂度：O(M^(1/4))，用于存储预处理得到的所有回文数 ps。
//
// 【语言实现说明】
// TypeScript 实现使用 BigInt 存储 l、r 与 p^2 以避免超过 2^53-1 时的精度丢失，并通过字符串反转判断回文。
// ============================================================================

const ps = Array(2e5).fill(0);

const init = (() => {
    for (let i = 1; i <= 1e5; ++i) {
        const s: string = i.toString();
        const t1: string = s.split('').reverse().join('');
        const t2: string = s.slice(0, -1).split('').reverse().join('');
        // 拼接构造偶数长度与奇数长度的回文数 p
        ps[2 * i - 2] = parseInt(s + t1, 10);
        ps[2 * i - 1] = parseInt(s + t2, 10);
    }
})();

function superpalindromesInRange(left: string, right: string): number {
    const l = BigInt(left);
    const r = BigInt(right);
    const isPalindrome = (x: bigint): boolean => {
        // 转为字符串并反转判断是否为回文数
        const s: string = x.toString();
        return s === s.split('').reverse().join('');
    };
    let ans = 0;
    for (const p of ps) {
        // 使用 BigInt 计算 p^2 防止大整数溢出，并检查区间与回文性
        const x = BigInt(p) * BigInt(p);
        if (x >= l && x <= r && isPalindrome(x)) {
            ++ans;
        }
    }
    return ans;
}
