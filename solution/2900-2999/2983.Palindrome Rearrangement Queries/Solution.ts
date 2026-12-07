// ============================================================================
// 2983. 回文串重新排列查询 - 方法一：前缀和 + 分类讨论
//
// 【题目描述】
// 给你一个长度为 偶数 n ，下标从 0 开始的字符串 s 。
//
// 同时给你一个下标从 0 开始的二维整数数组 queries ，其中 queries[i] = [a_i, b_i, c_i, d_i] 。
//
// 对于每个查询 i ，你需要执行以下操作：
//
// - 将下标在范围 0 <= a_i <= b_i < n / 2 内的 子字符串 s[a_i:b_i] 中的字符重新排列。
//
// - 将下标在范围 n / 2 <= c_i <= d_i < n 内的 子字符串 s[c_i:d_i] 中的字符重新排列。
//
// 对于每个查询，你的任务是判断执行操作后能否让 s 变成一个 回文串 。
//
// 每个查询与其他查询都是 独立的 。
//
// 请你返回一个下标从 0 开始的数组 answer ，如果第 i 个查询执行操作后，可以将 s 变为一个回文串，那么 answer[i] = true，否则为 false 。
//
// - 子字符串 指的是一个字符串中一段连续的字符序列。
//
// - s[x:y] 表示 s 中从下标 x 到 y 且两个端点 都包含 的子字符串。
//
// 示例 1：
//
// 输入：s = "abcabc", queries = [[1,1,3,5],[0,2,5,5]]
// 输出：[true,true]
// 解释：这个例子中，有 2 个查询：
// 第一个查询：
// - a_0 = 1, b_0 = 1, c_0 = 3, d_0 = 5
// - 你可以重新排列 s[1:1] => abcabc 和 s[3:5] => abcabc 。
// - 为了让 s 变为回文串，s[3:5] 可以重新排列得到 => abccba 。
// - 现在 s 是一个回文串。所以 answer[0] = true 。
// 第二个查询：
// - a_1 = 0, b_1 = 2, c_1 = 5, d_1 = 5.
// - 你可以重新排列 s[0:2] => abcabc 和 s[5:5] => abcabc 。
// - 为了让 s 变为回文串，s[0:2] 可以重新排列得到 => cbaabc 。
// - 现在 s 是一个回文串，所以 answer[1] = true 。
//
// 示例 2：
//
// 输入：s = "abbcdecbba", queries = [[0,2,7,9]]
// 输出：[false]
// 解释：这个示例中，只有一个查询。
// a_0 = 0, b_0 = 2, c_0 = 7, d_0 = 9.
// 你可以重新排列 s[0:2] => abbcdecbba 和 s[7:9] => abbcdecbba 。
// 无法通过重新排列这些子字符串使 s 变为一个回文串，因为 s[3:6] 不是一个回文串。
// 所以 answer[0] = false 。
//
// 示例 3：
//
// 输入：s = "acbcab", queries = [[1,2,4,5]]
// 输出：[true]
// 解释：这个示例中，只有一个查询。
// a_0 = 1, b_0 = 2, c_0 = 4, d_0 = 5.
// 你可以重新排列 s[1:2] => acbcab 和 s[4:5] => acbcab 。
// 为了让 s 变为回文串，s[1:2] 可以重新排列得到 => abccab 。
// 然后 s[4:5] 重新排列得到 abccba 。
// 现在 s 是一个回文串，所以 answer[0] = true 。
//
// 提示：
//
// - 2 <= n == s.length <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length == 4
//
// - a_i == queries[i][0], b_i == queries[i][1]
//
// - c_i == queries[i][2], d_i == queries[i][3]
//
// - 0 <= a_i <= b_i < n / 2
//
// - n / 2 <= c_i <= d_i < n
//
// - n 是一个偶数。
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 将偶数长度串 s 均分为前半段 s[0..m-1] 与反转后的后半段 t = reverse(s[m..n-1])，原查询右半区间 [c, d] 映射为 t 中区间 [n - 1 - d, n - 1 - c]。问题转化为：分别重排 s[a..b] 和 t[c..d] 后能否使 s == t。
// 预处理 s、t 各字母的前缀计数 pre1、pre2，以及两串逐位不等的前缀和 diff；不妨令 a <= c（否则交换两串与区间角色）。
// 先检查不可重排的前缀 [0, a-1] 与后缀 [max(b, d)+1, m-1] 是否无差异，再按两区间关系分三种情况讨论：包含 (d <= b)、不相交 (b < c)、部分重叠 (c <= b < d，扣除各自必须填补对方不可动区域的字符后比对剩余多重集)。
//
// 【图示推演】
// 以 s = 「abcabc」, query = [1, 1, 3, 5] 为例（m = 3）：
//   前半 s = 「abc」，反转后半 t = 「cba」，diff = [0, 1, 1, 2]
//   映射区间：[a,b] = [1,1], [c,d] = [5-5, 5-3] = [0,2] -> 交换使 a <= c，即 t[0..2] 包含 s[1..1]
//   区间外无差异，且 [0..2] 内两串字符计数均为 {a:1, b:1, c:1} -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O((n + q) * |Sigma|)，|Sigma| = 26，预处理前缀和 O(n * |Sigma|)，每次查询 O(|Sigma|)。
// 空间复杂度：O(n * |Sigma|)，存储 pre1、pre2 和 diff 数组。
// ============================================================================

function canMakePalindromeQueries(s: string, queries: number[][]): boolean[] {
    const n: number = s.length;
    const m: number = n >> 1;
    // 将后半段反转得到 t，把回文问题转化为两等长串相等
    const t: string = s.slice(m).split('').reverse().join('');
    s = s.slice(0, m);

    const pre1: number[][] = Array.from({ length: m + 1 }, () => Array(26).fill(0));
    const pre2: number[][] = Array.from({ length: m + 1 }, () => Array(26).fill(0));
    const diff: number[] = Array(m + 1).fill(0);
    for (let i = 1; i <= m; ++i) {
        pre1[i] = [...pre1[i - 1]];
        pre2[i] = [...pre2[i - 1]];
        ++pre1[i][s.charCodeAt(i - 1) - 'a'.charCodeAt(0)];
        ++pre2[i][t.charCodeAt(i - 1) - 'a'.charCodeAt(0)];
        // 预处理两串前缀字符计数与逐位差异前缀和 diff
        diff[i] = diff[i - 1] + (s[i - 1] === t[i - 1] ? 0 : 1);
    }

    const ans: boolean[] = Array(queries.length).fill(false);
    for (let i = 0; i < queries.length; ++i) {
        const q: number[] = queries[i];
        const [a, b] = [q[0], q[1]];
        // 映射右半区间到 t 的坐标并规范化使 a <= c
        const [c, d] = [n - 1 - q[3], n - 1 - q[2]];
        ans[i] = a <= c ? check(pre1, pre2, diff, a, b, c, d) : check(pre2, pre1, diff, c, d, a, b);
    }
    return ans;
}

function check(
    pre1: number[][],
    pre2: number[][],
    diff: number[],
    a: number,
    b: number,
    c: number,
    d: number,
): boolean {
    // 检查区间外不可重排的前缀与后缀是否存在差异
    if (diff[a] > 0 || diff[diff.length - 1] - diff[Math.max(b, d) + 1] > 0) {
        return false;
    }

    if (d <= b) {
        return arraysEqual(count(pre1, a, b), count(pre2, a, b));
    }

    if (b < c) {
        return (
            diff[c] - diff[b + 1] === 0 &&
            arraysEqual(count(pre1, a, b), count(pre2, a, b)) &&
            arraysEqual(count(pre1, c, d), count(pre2, c, d))
        );
    }

    // 部分重叠情形：扣除各自填补对方不可动部分的字符后比对剩余计数
    const cnt1: number[] | null = sub(count(pre1, a, b), count(pre2, a, c - 1));
    const cnt2: number[] | null = sub(count(pre2, c, d), count(pre1, b + 1, d));

    return cnt1 !== null && cnt2 !== null && arraysEqual(cnt1, cnt2);
}

function count(pre: number[][], i: number, j: number): number[] {
    const cnt: number[] = new Array(26).fill(0);
    for (let k = 0; k < 26; ++k) {
        cnt[k] = pre[j + 1][k] - pre[i][k];
    }
    return cnt;
}

function sub(cnt1: number[], cnt2: number[]): number[] | null {
    const cnt: number[] = new Array(26).fill(0);
    for (let i = 0; i < 26; ++i) {
        cnt[i] = cnt1[i] - cnt2[i];
        if (cnt[i] < 0) {
            return null;
        }
    }
    return cnt;
}

function arraysEqual(arr1: number[], arr2: number[]): boolean {
    return JSON.stringify(arr1) === JSON.stringify(arr2);
}
