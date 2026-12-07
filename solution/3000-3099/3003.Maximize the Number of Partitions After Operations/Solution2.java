// clang-format off
// ============================================================================
// 3003. 执行操作后的最大分割数量 - 方法二：可达状态预处理 + 逆向动态规划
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
