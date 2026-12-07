// clang-format off
// ============================================================================
// 3003. 执行操作后的最大分割数量 - 方法一：记忆化搜索 + 状态压缩
// 【算法思路】
// 定义 dfs(i, cur, t) 表示处理到下标 i、当前段已含字符位掩码为 cur、剩余可修改次数为 t（0 或 1）时能得到的最大分割数。
// 不修改时将 s[i] 并入 cur，若不同字符数超过 k 则新开一段（分割数 +1，掩码重置为 s[i]）；若 t = 1，再枚举将 s[i] 改为 26 个字母之一并置 t = 0，取所有转移的最大值并记忆化。
// 【图示推演】
// 以 s = 「accca」, k = 2 为例，从 dfs(0, 0, 1) 出发：
//   i=0('a'): 不改 -> cur={a}
//   i=1('c'): 不改 -> cur={a,c}
//   i=2('c'): 改 'c' 为 'b' (t: 1->0) -> {a,c,b} 超过 k=2，新开一段 (+1)，cur={b}
//   i=3('c'): cur={b,c}；i=4('a'): {b,c,a} 超过 k=2，新开一段 (+1)，cur={a}
//   i=5 结束返回 1，总分割数 = 1 + 1 + 1 = 3。
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma| * k)，实际可达状态稀疏；空间复杂度 O(n * |Sigma| * k)。
// ============================================================================
// clang-format on

class Solution {
    private Map<List<Integer>, Integer> f = new HashMap<>();
    private String s;
    private int k;

    public int maxPartitionsAfterOperations(String s, int k) {
        this.s = s;
        this.k = k;
        return dfs(0, 0, 1);
    }

    private int dfs(int i, int cur, int t) {
        if (i >= s.length()) {
            return 1;
        }
        var key = List.of(i, cur, t);
        if (f.containsKey(key)) {
            return f.get(key);
        }
        int v = 1 << (s.charAt(i) - 'a');
        int nxt = cur | v;
        // 不修改 s[i]：若加入后不同字符数超过 k 则新开一段
        int ans = Integer.bitCount(nxt) > k ? dfs(i + 1, v, t) + 1 : dfs(i + 1, nxt, t);
        // 若仍有修改机会，枚举将 s[i] 替换为 26 个字母之一
        if (t > 0) {
            for (int j = 0; j < 26; ++j) {
                nxt = cur | (1 << j);
                if (Integer.bitCount(nxt) > k) {
                    ans = Math.max(ans, dfs(i + 1, 1 << j, 0) + 1);
                } else {
                    ans = Math.max(ans, dfs(i + 1, nxt, 0));
                }
            }
        }
        // 缓存当前状态的最大分割数
        f.put(key, ans);
        return ans;
    }
}
