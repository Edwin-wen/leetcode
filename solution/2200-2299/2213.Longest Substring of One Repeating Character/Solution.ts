// ============================================================================
// 2213. 由单个字符重复的最长子字符串 - 方法一：线段树
// 【题目描述】
// 给你一个下标从 0 开始的字符串 s 。另给你一个下标从 0 开始、长度为 k 的字符串 queryCharacters ，一个下标从 0 开始、长度也是 k 的整数 下标 数组 queryIndices ，这两个都用来描述 k 个查询。
//
// 第 i 个查询会将 s 中位于下标 queryIndices[i] 的字符更新为 queryCharacters[i] 。
//
// 返回一个长度为 k 的数组 lengths ，其中 lengths[i] 是在执行第 i 个查询 之后 s 中仅由 单个字符重复 组成的 最长子字符串 的 长度 。
//
// 示例 1：
//
// 输入：s = "babacc", queryCharacters = "bcb", queryIndices = [1,3,3]
// 输出：[3,3,4]
// 解释：
// - 第 1 次查询更新后 s = "bbbacc" 。由单个字符重复组成的最长子字符串是 "bbb" ，长度为 3 。
// - 第 2 次查询更新后 s = "bbbccc" 。由单个字符重复组成的最长子字符串是 "bbb" 或 "ccc"，长度为 3 。
// - 第 3 次查询更新后 s = "bbbbcc" 。由单个字符重复组成的最长子字符串是 "bbbb" ，长度为 4 。
// 因此，返回 [3,3,4] 。
//
// 示例 2：
//
// 输入：s = "abyzz", queryCharacters = "aa", queryIndices = [2,1]
// 输出：[2,3]
// 解释：
// - 第 1 次查询更新后 s = "abazz" 。由单个字符重复组成的最长子字符串是 "zz" ，长度为 2 。
// - 第 2 次查询更新后 s = "aaazz" 。由单个字符重复组成的最长子字符串是 "aaa" ，长度为 3 。
// 因此，返回 [2,3] 。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 由小写英文字母组成
//
// - k == queryCharacters.length == queryIndices.length
//
// - 1 <= k <= 10^5
//
// - queryCharacters 由小写英文字母组成
//
// - 0 <= queryIndices[i] < s.length
//
// 【算法思路】
// 每次单点修改字符后需查询整串的最长同字符连续子串长度，适合用线段树维护区间合并信息。每个节点维护区间 [l, r] 的：前缀最长连续长 lmx、后缀最长连续长 rmx、区间内最长连续长 mx。
// 向上合并 pushup 时，先取 mx = max(left.mx, right.mx)；若左子区间右端点与右子区间左端点字符相同，则可跨越中点拼接，更新 mx = max(mx, left.rmx + right.lmx)，并在左（右）子区间全同字符时顺延 lmx（rmx）。每次单点修改 O(log n) 后直接读取根节点 mx。
// 【图示推演】
// 以 s = 「babacc」 为例，左右子区间 [1..3]=「bab」, [4..6]=「acc」：
// 第 1 次修改 s[1]='b' -> 左段变 「bbb」(lmx=3, rmx=3, mx=3)
// 中缝 s[3]='b' != s[4]='a'，不合并 -> 根节点 mx = max(3, 2) = 3
// 第 3 次修改 s[3]='b' -> 左段 「bbb」 与右段 「bcc」 中缝同为 'b' -> 合并得 mx = 3 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n + q log n)，建树 O(n)，每次单点修改与查询均为 O(log n)。
// 空间复杂度：O(n)，线段树数组占用 4n 空间。
// ============================================================================

class Node {
    l: number;
    r: number;
    lmx: number;
    rmx: number;
    mx: number;

    constructor(l: number, r: number) {
        this.l = l;
        this.r = r;
        this.lmx = 1;
        this.rmx = 1;
        this.mx = 1;
    }
}

class SegmentTree {
    private s: string[];
    private tr: Node[];

    constructor(s: string) {
        this.s = s.split('');
        this.tr = Array(s.length * 4)
            .fill(null)
            .map(() => new Node(0, 0));
        this.build(1, 1, s.length);
    }

    private build(u: number, l: number, r: number): void {
        this.tr[u] = new Node(l, r);
        if (l === r) {
            return;
        }
        const mid = (l + r) >> 1;
        this.build(u << 1, l, mid);
        this.build((u << 1) | 1, mid + 1, r);
        this.pushup(u);
    }

    public modify(u: number, x: number, v: string): void {
        // 定位到叶子节点修改字符，随后沿路径向上 pushup
        if (this.tr[u].l === x && this.tr[u].r === x) {
            this.s[x - 1] = v;
            return;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        if (x <= mid) {
            this.modify(u << 1, x, v);
        } else {
            this.modify((u << 1) | 1, x, v);
        }
        this.pushup(u);
    }

    public query(u: number, l: number, r: number): number {
        if (this.tr[u].l >= l && this.tr[u].r <= r) {
            return this.tr[u].mx;
        }
        const mid = (this.tr[u].l + this.tr[u].r) >> 1;
        let ans = 0;
        if (r <= mid) {
            ans = this.query(u << 1, l, r);
        } else if (l > mid) {
            ans = Math.max(ans, this.query((u << 1) | 1, l, r));
        } else {
            ans = Math.max(this.query(u << 1, l, r), this.query((u << 1) | 1, l, r));
        }
        return ans;
    }

    private pushup(u: number): void {
        const root = this.tr[u];
        const left = this.tr[u << 1];
        const right = this.tr[(u << 1) | 1];
        root.mx = Math.max(left.mx, right.mx);
        root.lmx = left.lmx;
        root.rmx = right.rmx;
        const a = left.r - left.l + 1;
        const b = right.r - right.l + 1;
        // 左右子区间接缝字符相同时，尝试跨中点合并连续段
        if (this.s[left.r - 1] === this.s[right.l - 1]) {
            if (left.lmx === a) {
                root.lmx += right.lmx;
            }
            if (right.rmx === b) {
                root.rmx += left.rmx;
            }
            // 更新区间最长连续长度及全同子区间的前后缀长度
            root.mx = Math.max(root.mx, left.rmx + right.lmx);
        }
    }
}

function longestRepeating(s: string, queryCharacters: string, queryIndices: number[]): number[] {
    const tree = new SegmentTree(s);
    const k = queryIndices.length;
    const ans: number[] = new Array(k);
    const n = s.length;
    for (let i = 0; i < k; ++i) {
        const x = queryIndices[i] + 1;
        const v = queryCharacters[i];
        tree.modify(1, x, v);
        ans[i] = tree.query(1, 1, n);
    }
    return ans;
}
