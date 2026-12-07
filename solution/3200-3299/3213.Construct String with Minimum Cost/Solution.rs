// ============================================================================
// 3213. 最小代价构造字符串 - 方法一：字符串哈希 + 动态规划 + 枚举长度
// 【算法思路】
// 设 f[i] 表示构造 target 前 i 个字符的最小代价，初始 f[0] = 0，其余为无穷大。
// 由于所有单词长度总和 L <= 5*10^4，不同的单词长度种类至多 O(sqrt(L)) 种。
// 预处理 target 的多项式前缀哈希以及「单词哈希值 -> 最小代价」映射表，DP 时对每个位置 i 仅枚举有序去重后的单词长度 j，O(1) 查询 target[i-j+1..i] 的哈希值并执行转移 f[i] = min(f[i], f[i-j] + d[hash])。
// 【图示推演】
// 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
// 去重长度集合 ss = {1, 2, 3}，初始 f[0] = 0
// i=3: 枚举 j=3, 「abc」命中 -> f[3] = f[0] + 1 = 1
// i=4: 枚举 j=1, 「d」命中 -> f[4] = f[3] + 1 = 2
// i=6: 枚举 j=2, 「ef」命中 -> f[6] = f[4] + 5 = 7
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(L))，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
// ============================================================================

use std::cmp::min;
use std::collections::{BTreeSet, HashMap};

struct Hashing {
    p: Vec<i64>,
    h: Vec<i64>,
    mod_val: i64,
}

impl Hashing {
    fn new(word: &str, base: i64, mod_val: i64) -> Self {
        let n = word.len();
        let mut p = vec![0; n + 1];
        let mut h = vec![0; n + 1];
        p[0] = 1;
        let chars: Vec<u8> = word.bytes().collect();
        for i in 1..=n {
            p[i] = p[i - 1] * base % mod_val;
            h[i] = (h[i - 1] * base + chars[i - 1] as i64) % mod_val;
        }
        Hashing { p, h, mod_val }
    }

    fn query(&self, l: usize, r: usize) -> i64 {
        // O(1) 查询子串 [l, r] 的多项式哈希值
        (self.h[r] - self.h[l - 1] * self.p[r - l + 1] % self.mod_val + self.mod_val) % self.mod_val
    }
}

impl Solution {
    pub fn minimum_cost(target: String, words: Vec<String>, costs: Vec<i32>) -> i32 {
        let base = 13331i64;
        let mod_val = 998244353i64;
        let inf = i32::MAX / 2;
        let n = target.len();
        let hashing = Hashing::new(&target, base, mod_val);

        let mut f = vec![inf; n + 1];
        f[0] = 0;

        // BTreeSet 有序去重存储所有单词长度
        let mut ss = BTreeSet::new();
        for w in &words {
            ss.insert(w.len());
        }

        let mut d = HashMap::new();
        for i in 0..words.len() {
            let mut x = 0i64;
            for c in words[i].bytes() {
                x = (x * base + c as i64) % mod_val;
            }
            let entry = d.entry(x).or_insert(inf);
            *entry = min(*entry, costs[i]);
        }

        for i in 1..=n {
            for &j in &ss {
                if j > i {
                    break;
                }
                let x = hashing.query(i - j + 1, i);
                if let Some(&cost) = d.get(&x) {
                    // 若后缀哈希命中单词表，则从 f[i - j] 转移更新 f[i]
                    f[i] = min(f[i], f[i - j] + cost);
                }
            }
        }

        if f[n] >= inf {
            -1
        } else {
            f[n]
        }
    }
}
