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

impl Solution {
    pub fn longest_repeating(
        s: String,
        query_characters: String,
        query_indices: Vec<i32>,
    ) -> Vec<i32> {
        struct Node {
            l: usize,
            r: usize,
            lmx: i32,
            rmx: i32,
            mx: i32,
        }

        struct SegmentTree {
            s: Vec<u8>,
            tr: Vec<Node>,
        }

        impl SegmentTree {
            fn new(s: String) -> Self {
                let n = s.len();
                let mut tree = Self {
                    s: s.into_bytes(),
                    tr: (0..n * 4 + 5)
                        .map(|_| Node {
                            l: 0,
                            r: 0,
                            lmx: 0,
                            rmx: 0,
                            mx: 0,
                        })
                        .collect(),
                };
                tree.build(1, 1, n);
                tree
            }

            fn build(&mut self, u: usize, l: usize, r: usize) {
                self.tr[u] = Node {
                    l,
                    r,
                    lmx: 1,
                    rmx: 1,
                    mx: 1,
                };

                if l == r {
                    return;
                }

                let mid = (l + r) >> 1;
                self.build(u << 1, l, mid);
                self.build(u << 1 | 1, mid + 1, r);
                self.pushup(u);
            }

            fn modify(&mut self, u: usize, x: usize, v: u8) {
                // 到达叶子节点修改字节数组，回溯时执行 pushup
                if self.tr[u].l == self.tr[u].r {
                    self.s[x - 1] = v;
                    return;
                }

                let mid = (self.tr[u].l + self.tr[u].r) >> 1;

                if x <= mid {
                    self.modify(u << 1, x, v);
                } else {
                    self.modify(u << 1 | 1, x, v);
                }

                self.pushup(u);
            }

            fn pushup(&mut self, u: usize) {
                let left = u << 1;
                let right = u << 1 | 1;

                let left_lmx = self.tr[left].lmx;
                let left_rmx = self.tr[left].rmx;
                let left_mx = self.tr[left].mx;
                let right_lmx = self.tr[right].lmx;
                let right_rmx = self.tr[right].rmx;
                let right_mx = self.tr[right].mx;

                self.tr[u].lmx = left_lmx;
                self.tr[u].rmx = right_rmx;
                self.tr[u].mx = left_mx.max(right_mx);

                let left_len = self.tr[left].r - self.tr[left].l + 1;
                let right_len = self.tr[right].r - self.tr[right].l + 1;

                // 若左右子区间接缝处字符相等，合并跨中点连续段
                if self.s[self.tr[left].r - 1] == self.s[self.tr[right].l - 1] {
                    if left_lmx as usize == left_len {
                        self.tr[u].lmx += right_lmx;
                    }

                    if right_rmx as usize == right_len {
                        self.tr[u].rmx += left_rmx;
                    }

                    // 更新当前节点的最长连续重复子串长度 mx
                    self.tr[u].mx = self.tr[u].mx.max(left_rmx + right_lmx);
                }
            }

            fn query(&self) -> i32 {
                self.tr[1].mx
            }
        }

        let mut tree = SegmentTree::new(s);
        let mut ans = Vec::with_capacity(query_indices.len());

        for (x, v) in query_indices.iter().zip(query_characters.bytes()) {
            tree.modify(1, *x as usize + 1, v);
            ans.push(tree.query());
        }

        ans
    }
}
