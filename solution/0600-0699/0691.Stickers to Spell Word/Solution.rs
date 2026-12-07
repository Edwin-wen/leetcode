// ============================================================================
// 691. 贴纸拼词 - 方法一：BFS + 状态压缩
//
// 【题目描述】
// 我们有 n 种不同的贴纸。每个贴纸上都有一个小写的英文单词。
//
// 您想要拼写出给定的字符串 target ，方法是从收集的贴纸中切割单个字母并重新排列它们。如果你愿意，你可以多次使用每个贴纸，每个贴纸的数量是无限的。
//
// 返回你需要拼出 target 的最小贴纸数量。如果任务不可能，则返回 -1 。
//
// 注意：在所有的测试用例中，所有的单词都是从 1000 个最常见的美国英语单词中随机选择的，并且 target 被选择为两个随机单词的连接。
//
// 示例 1：
//
// 输入： stickers = ["with","example","science"], target = "thehat"
// 输出：3
// 解释：
// 我们可以使用 2 个 "with" 贴纸，和 1 个 "example" 贴纸。
// 把贴纸上的字母剪下来并重新排列后，就可以形成目标 “thehat“ 了。
// 此外，这是形成目标字符串所需的最小贴纸数量。
//
// 示例 2:
//
// 输入：stickers = ["notice","possible"], target = "basicbasic"
// 输出：-1
// 解释：我们不能通过剪切给定贴纸的字母来形成目标“basicbasic”。
//
// 提示:
//
// - n == stickers.length
//
// - 1 <= n <= 50
//
// - 1 <= stickers[i].length <= 10
//
// - 1 <= target.length <= 15
//
// - stickers[i] 和 target 由小写英文单词组成
//
// 【算法思路】
// 由于 target 长度 n 不超过 15，可以用一个 n 位二进制掩码 cur 表示 target 中各字符的拼写进度：第 i 位为 1 表示 target[i] 已被拼出，0 表示尚未拼出。
// 将问题转化为在状态空间 [0, 2^n - 1] 上寻找从初始状态 0 到目标全集状态 (1 << n) - 1 的最短路径，利用广度优先搜索（BFS）按贴纸张数逐层扩展即可。
// 每一层对队首状态 cur 枚举所有贴纸 s：统计 s 的字母频次，贪心地把 s 中的可用字符尽可能匹配并点亮 cur 中尚未覆盖的 target 字符位，得到新状态 nxt；若 nxt 未访问过则入队并标记。首次弹出全集状态时的层数即为最少贴纸数。
//
// 【图示推演】
// 示例：stickers = [「with」, 「example」, 「science」], target = 「thehat」(n=6, 目标掩码 111111 = 63)
// 层 0: 队列 [000000]
// 层 1（用 1 张贴纸）:
//   +「with」   -> 匹配 t,h,t -> 110001
//   +「example」-> 匹配 e,a   -> 001010
// 层 2（从 110001 再用 1 张）:
//   +「with」   -> 再补 h     -> 110101
//   +「example」-> 补 e,a     -> 111011
// 层 3: 从 111011 +「with」补 h -> 111111（命中目标全集，返回 3）
//
// 【复杂度分析】
// - 时间复杂度：O(2^n * m * (l + n))，最多访问 2^n 个状态，每个状态遍历 m 张贴纸并统计长度 l、匹配长度 n。
// - 空间复杂度：O(2^n)，访问标记数组与 BFS 队列最多存储 2^n 个状态。
//
// 【语言实现说明】
// Rust 实现使用 HashSet 存储已访问状态（而非定长布尔数组），并在遍历 target 时直接检查并更新可变状态 nxt。
// ============================================================================

use std::collections::{HashSet, VecDeque};

impl Solution {
    pub fn min_stickers(stickers: Vec<String>, target: String) -> i32 {
        let mut q = VecDeque::new();
        q.push_back(0);
        let mut ans = 0;
        let n = target.len();
        let mut vis = HashSet::new();
        vis.insert(0);
        while !q.is_empty() {
            for _ in 0..q.len() {
                let state = q.pop_front().unwrap();
                // 弹出全集掩码 (1 << n) - 1 时直接返回当前 BFS 层数
                if state == (1 << n) - 1 {
                    return ans;
                }
                for s in &stickers {
                    let mut nxt = state;
                    // 统计当前贴纸 s 中各小写字母的出现次数
                    let mut cnt = [0; 26];
                    for &c in s.as_bytes() {
                        cnt[(c - b'a') as usize] += 1;
                    }
                    for (i, &c) in target.as_bytes().iter().enumerate() {
                        let idx = (c - b'a') as usize;
                        // 若第 i 位尚未匹配且贴纸仍有该字母，置位 nxt 的第 i 位并减频次
                        if (nxt & (1 << i)) == 0 && cnt[idx] > 0 {
                            nxt |= 1 << i;
                            cnt[idx] -= 1;
                        }
                    }
                    // 使用哈希集合 vis 判重后将新状态压入队列
                    if !vis.contains(&nxt) {
                        q.push_back(nxt);
                        vis.insert(nxt);
                    }
                }
            }
            ans += 1;
        }
        -1
    }
}
