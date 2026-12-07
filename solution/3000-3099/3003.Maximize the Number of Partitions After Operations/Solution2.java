// clang-format off
// ============================================================================
// 3003. 执行操作后的最大分割数量 - 方法二：可达状态预处理 + 逆向动态规划
// 【题目描述】
// 给定一个字符串 s 和一个整数 k。
//
// 首先，你最多可以更改 s 中的 一处 下标对应字符为另一个小写英文字母。
//
// 之后，执行以下分割操作，直到 s 变为 空串：
//
// - 选择 s 的最长 前缀，该前缀最多包含 k 个 不同 字符。
//
// - 从 s 中 删除 这个前缀，并将分割数量加一。如果有剩余字符，它们在 s 中保持原来的顺序。
//
// 返回一个整数，表示在 最多 改变一处下标对应字符的情况下，经过操作后得到的最大分割数。
//
// 示例 1：
//
// 输入：s = "accca", k = 2
//
// 输出：3
//
// 解释：
//
// 最好的方式是把 s[2] 变为除了 a 和 c 之外的东西，比如 b。然后它变成了 "acbca"。
//
// 然后我们执行以下操作：
//
// - 最多包含 2 个不同字符的最长前缀是 "ac"，我们删除它然后 s 变为 "bca"。
//
// - 现在最多包含 2 个不同字符的最长前缀是 "bc"，所以我们删除它然后 s 变为 "a"。
//
// - 最后，我们删除 "a" 并且 s 变成空串，所以该过程结束。
//
// 进行操作时，字符串被分成 3 个部分，所以答案是 3。
//
// 示例 2：
//
// 输入：s = "aabaab", k = 3
//
// 输出：1
//
// 解释：
//
// 一开始 s 包含 2 个不同的字符，所以无论我们改变哪个， 它最多包含 3 个不同字符，因此最多包含 3 个不同字符的最长前缀始终是所有字符，因此答案是 1。
//
// 示例 3：
//
// 输入：s = "xxyz", k = 1
//
// 输出：4
//
// 解释：
//
// 最好的方式是将 s[0] 或 s[1] 变为 s 中字符以外的东西，例如将 s[0] 变为 w。
//
// 然后 s 变为 "wxyz"，包含 4 个不同的字符，所以当 k 为 1，它将分为 4 个部分。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 只包含小写英文字母。
//
// - 1 <= k <= 26
//
// 【算法思路】
// 为避免 n <= 10^4 时深度递归引发栈溢出，将记忆化搜索改为迭代 DP：先从左到右前推每个下标 i 实际可达的压缩状态 key = (cur << 1) | t。
// 再按 i 从 n - 1 到 0 逆向计算每个可达状态的最大分割数 f[i][key]，边界 i = n 返回 1，最终答案为 f[0][(0 << 1) | 1]。
// 【图示推演】
// 两阶段迭代流程：
//   阶段 1（正向 0 -> n-1）：由 reach[0] = {(0, 1)} 逐层扩展不修改与修改 26 字母后的可达状态 reach[i+1]
//   阶段 2（逆向 n-1 -> 0）：对每个 key in reach[i]，查表 get(i+1, next_key) 转移最大段数
//   最终从 f[0] 读取初始状态 (cur=0, t=1) 的结果。
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma| * k)；空间复杂度 O(n * |Sigma| * k)，消除递归调用栈开销。
// ============================================================================
// clang-format on

class Solution {
    public int maxPartitionsAfterOperations(String s, int k) {
        int n = s.length();
        int[] masks = new int[n];
        for (int i = 0; i < n; ++i) {
            masks[i] = 1 << (s.charAt(i) - 'a');
        }
        List<Set<Integer>> reach = new ArrayList<>();
        List<Map<Integer, Integer>> f = new ArrayList<>();
        for (int i = 0; i <= n; ++i) {
            reach.add(new HashSet<>());
            f.add(new HashMap<>());
        }
        reach.get(0).add(1);
        // 阶段一：从左到右收集每个下标所有可达的 (cur, t) 状态
        for (int i = 0; i < n; ++i) {
            int v = masks[i];
            for (int key : reach.get(i)) {
                int cur = key >> 1, t = key & 1;
                add(reach.get(i + 1), cur, t, v, k);
            }
        }
        // 阶段二：从右到左基于可达状态逆向递推最大分割数
        for (int i = n - 1; i >= 0; --i) {
            int v = masks[i];
            for (int key : reach.get(i)) {
                int cur = key >> 1, t = key & 1;
                int nxt = cur | v;
                int ans = Integer.bitCount(nxt) > k ? value(f, n, i + 1, (v << 1) | t) + 1
                                                    : value(f, n, i + 1, (nxt << 1) | t);
                // 若仍有修改额度，枚举替换 26 个字母并取最大段数
                if (t == 1) {
                    for (int j = 0; j < 26; ++j) {
                        int bit = 1 << j;
                        nxt = cur | bit;
                        if (Integer.bitCount(nxt) > k) {
                            ans = Math.max(ans, value(f, n, i + 1, bit << 1) + 1);
                        } else {
                            ans = Math.max(ans, value(f, n, i + 1, nxt << 1));
                        }
                    }
                }
                f.get(i).put(key, ans);
            }
        }
        return f.get(0).get(1);
    }

    private void add(Set<Integer> reach, int cur, int t, int v, int k) {
        int nxt = cur | v;
        if (Integer.bitCount(nxt) > k) {
            reach.add((v << 1) | t);
        } else {
            reach.add((nxt << 1) | t);
        }
        if (t == 1) {
            for (int j = 0; j < 26; ++j) {
                int bit = 1 << j;
                nxt = cur | bit;
                if (Integer.bitCount(nxt) > k) {
                    reach.add(bit << 1);
                } else {
                    reach.add(nxt << 1);
                }
            }
        }
    }

    private int value(List<Map<Integer, Integer>> f, int n, int i, int key) {
        if (i == n) {
            return 1;
        }
        return f.get(i).get(key);
    }
}
