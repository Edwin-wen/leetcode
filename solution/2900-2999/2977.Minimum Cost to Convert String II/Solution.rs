// ============================================================================
// 2977. 转换字符串的最小成本 II - 方法一：字典树 + Floyd 算法 + 记忆化搜索
//
// 【题目描述】
// 给你两个下标从 0 开始的字符串 source 和 target ，它们的长度均为 n 并且由 小写 英文字母组成。
//
// 另给你两个下标从 0 开始的字符串数组 original 和 changed ，以及一个整数数组 cost ，其中 cost[i] 代表将字符串 original[i] 更改为字符串 changed[i] 的成本。
//
// 你从字符串 source 开始。在一次操作中，如果 存在 任意 下标 j 满足 cost[j] == z 、original[j] == x 以及 changed[j] == y ，你就可以选择字符串中的 子串 x 并以 z 的成本将其更改为 y 。 你可以执行 任意数量 的操作，但是任两次操作必须满足 以下两个 条件 之一 ：
//
// - 在两次操作中选择的子串分别是 source[a..b] 和 source[c..d] ，满足 b < c 或 d < a 。换句话说，两次操作中选择的下标 不相交 。
//
// - 在两次操作中选择的子串分别是 source[a..b] 和 source[c..d] ，满足 a == c 且 b == d 。换句话说，两次操作中选择的下标 相同 。
//
// 返回将字符串 source 转换为字符串 target 所需的 最小 成本。如果不可能完成转换，则返回 -1 。
//
// 注意，可能存在下标 i 、j 使得 original[j] == original[i] 且 changed[j] == changed[i] 。
//
// 示例 1：
//
// 输入：source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
// 输出：28
// 解释：将 "abcd" 转换为 "acbe"，执行以下操作：
// - 将子串 source[1..1] 从 "b" 改为 "c" ，成本为 5 。
// - 将子串 source[2..2] 从 "c" 改为 "e" ，成本为 1 。
// - 将子串 source[2..2] 从 "e" 改为 "b" ，成本为 2 。
// - 将子串 source[3..3] 从 "d" 改为 "e" ，成本为 20 。
// 产生的总成本是 5 + 1 + 2 + 20 = 28 。
// 可以证明这是可能的最小成本。
//
// 示例 2：
//
// 输入：source = "abcdefgh", target = "acdeeghh", original = ["bcd","fgh","thh"], changed = ["cde","thh","ghh"], cost = [1,3,5]
// 输出：9
// 解释：将 "abcdefgh" 转换为 "acdeeghh"，执行以下操作：
// - 将子串 source[1..3] 从 "bcd" 改为 "cde" ，成本为 1 。
// - 将子串 source[5..7] 从 "fgh" 改为 "thh" ，成本为 3 。可以执行此操作，因为下标 [5,7] 与第一次操作选中的下标不相交。
// - 将子串 source[5..7] 从 "thh" 改为 "ghh" ，成本为 5 。可以执行此操作，因为下标 [5,7] 与第一次操作选中的下标不相交，且与第二次操作选中的下标相同。
// 产生的总成本是 1 + 3 + 5 = 9 。
// 可以证明这是可能的最小成本。
//
// 示例 3：
//
// 输入：source = "abcdefgh", target = "addddddd", original = ["bcd","defgh"], changed = ["ddd","ddddd"], cost = [100,1578]
// 输出：-1
// 解释：无法将 "abcdefgh" 转换为 "addddddd" 。
// 如果选择子串 source[1..3] 执行第一次操作，以将 "abcdefgh" 改为 "adddefgh" ，你无法选择子串 source[3..7] 执行第二次操作，因为两次操作有一个共用下标 3 。
// 如果选择子串 source[3..7] 执行第一次操作，以将 "abcdefgh" 改为 "abcddddd" ，你无法选择子串 source[1..3] 执行第二次操作，因为两次操作有一个共用下标 3 。
//
// 提示：
//
// - 1 <= source.length == target.length <= 1000
//
// - source、target 均由小写英文字母组成
//
// - 1 <= cost.length == original.length == changed.length <= 100
//
// - 1 <= original[i].length == changed[i].length <= source.length
//
// - original[i]、changed[i] 均由小写英文字母组成
//
// - original[i] != changed[i]
//
// - 1 <= cost[i] <= 10^6
//
// 【算法思路】
// 将 original 和 changed 中出现的所有子串插入字典树并分配唯一整数编号 0..idx-1（idx <= 2m <= 200），按转换规则建有向图并用 Floyd 算法求出任意两个子串编号间的最小转换成本 g[x][y]。
// 定义记忆化搜索 dfs(i) 表示将 source[i..] 转换为 target[i..] 的最小成本：若 source[i] == target[i]，可免费转移到 dfs(i + 1)。
// 同时用双指针 p、q 从字典树根同步匹配 source[i..j] 与 target[i..j]，每当两者均对应有效编号且可达时，用 g[p.v][q.v] + dfs(j + 1) 更新最小值。
//
// 【图示推演】
// 以 source = 「abcd」, target = 「acbe」 为例：
//   字典树为规则中的子串分配编号，Floyd 计算任意两编号间最小代价 g
//   dfs(0): s[0]==t[0]('a') -> 免费尝试 dfs(1)
//   dfs(1): 同步沿字典树匹配，尝试单字符/子串替换 g[p.v][q.v] + dfs(j + 1)
//   回溯汇总得到 dfs(0) = 28（若 >= inf 则返回 -1）
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + n^2 + m * L)，m 为规则数，n 为字符串长度，L 为规则串平均长度；Floyd 耗时 O(m^3)，记忆化搜索状态数 O(n) 且每次最多沿字典树走 O(n) 步。
// 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树及记忆化数组。
// ============================================================================

use std::cmp::min;

struct Node {
    children: [Option<Box<Node>>; 26],
    v: i32,
}

impl Node {
    fn new() -> Self {
        Self {
            children: std::array::from_fn(|_| None),
            v: -1,
        }
    }
}

impl Solution {
    pub fn minimum_cost(
        source: String,
        target: String,
        original: Vec<String>,
        changed: Vec<String>,
        cost: Vec<i32>,
    ) -> i64 {
        let inf: i64 = 1 << 60;
        let mut root = Box::new(Node::new());
        let mut idx: usize = 0;
        let m = cost.len();
        let n = m << 1;

        let mut g = vec![vec![inf; n]; n];
        for i in 0..n {
            g[i][i] = 0;
        }

        let mut insert = |w: &str, root: &mut Box<Node>, idx: &mut usize| -> usize {
            let mut node: &mut Box<Node> = root;
            for c in w.bytes() {
                let i = (c - b'a') as usize;
                if node.children[i].is_none() {
                    node.children[i] = Some(Box::new(Node::new()));
                }
                node = node.children[i].as_mut().unwrap();
            }
            if node.v < 0 {
                node.v = *idx as i32;
                *idx += 1;
            }
            node.v as usize
        };

        for i in 0..m {
            // 将规则子串插入字典树编号并更新最小边权
            let x = insert(&original[i], &mut root, &mut idx);
            let y = insert(&changed[i], &mut root, &mut idx);
            g[x][y] = min(g[x][y], cost[i] as i64);
        }

        for k in 0..idx {
            for i in 0..idx {
                if g[i][k] >= inf {
                    continue;
                }
                for j in 0..idx {
                    let v = g[i][k] + g[k][j];
                    if v < g[i][j] {
                        // Floyd 算法计算任意两编号子串间的最小转换代价
                        g[i][j] = v;
                    }
                }
            }
        }

        let s = source.into_bytes();
        let t = target.into_bytes();
        let len = s.len();
        let mut f: Vec<Option<i64>> = vec![None; len];

        fn dfs(
            i: usize,
            s: &[u8],
            t: &[u8],
            root: &Box<Node>,
            g: &Vec<Vec<i64>>,
            f: &mut Vec<Option<i64>>,
            inf: i64,
        ) -> i64 {
            if i >= s.len() {
                return 0;
            }
            if let Some(v) = f[i] {
                return v;
            }
            let mut res = if s[i] == t[i] {
                dfs(i + 1, s, t, root, g, f, inf)
            } else {
                inf
            };
            let mut p: Option<&Box<Node>> = Some(root);
            let mut q: Option<&Box<Node>> = Some(root);
            // 双指针同步沿字典树匹配 source[i..j] 与 target[i..j]
            for j in i..s.len() {
                p = p.and_then(|x| x.children[(s[j] - b'a') as usize].as_ref());
                q = q.and_then(|x| x.children[(t[j] - b'a') as usize].as_ref());
                if p.is_none() || q.is_none() {
                    break;
                }
                let pv = p.unwrap().v;
                let qv = q.unwrap().v;
                if pv < 0 || qv < 0 {
                    continue;
                }
                let c = g[pv as usize][qv as usize];
                if c < inf {
                    // 若两子串可达，尝试用转换代价加 dfs(j + 1) 更新最小值
                    let v = c + dfs(j + 1, s, t, root, g, f, inf);
                    if v < res {
                        res = v;
                    }
                }
            }
            f[i] = Some(res);
            res
        }

        let ans = dfs(0, &s, &t, &root, &g, &mut f, inf);
        if ans >= inf {
            -1
        } else {
            ans
        }
    }
}
