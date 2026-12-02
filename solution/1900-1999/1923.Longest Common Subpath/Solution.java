// clang-format off
// ============================================================================
// 1923. 最长公共子路径 - 方法一：二分答案 + 字符串滚动哈希
//
// 【算法思路】
// 若存在长度为 k 的公共子路径，则必存在长度小于 k 的公共子路径，答案具有单调性，可在 [0, min(len(path))] 上二分。
// 判定函数 check(mid) 计算每条路径中所有长度为 mid 的子路径哈希值；为避免同一条路径内重复子路径被多次计数，每条路径内部需去重。
// 统计每个哈希值出现在多少条不同路径中，若存在哈希值的出现次数等于路径总数 m，则说明长度 mid 可行。
//
// 【图示推演】
// 以 paths = [[0,1,2,3,4], [2,3,4], [4,0,1,2,3]] 为例，二分范围 [0, 3]：
//   mid = 2：各路径长度为 2 的子路径哈希集合均包含 [2,3]，计数 == 3 → 可行，l = 2
//   mid = 3：路径 1 仅有 [2,3,4]，路径 2 无 [2,3,4]，最大计数 < 3 → 不可行，r = 2
// 循环结束，返回最长公共子路径长度 2。
//
// 【复杂度分析】
// 时间复杂度：O(L log(min_len))，其中 L 为所有路径长度之和，每次二分判定扫描全部路径一次。
// 空间复杂度：O(L)，用于存储前缀哈希数组及哈希表计数。
// ============================================================================
// clang-format on

class Solution {
    int N = 100010;
    long[] h = new long[N];
    long[] p = new long[N];
    private int[][] paths;
    Map<Long, Integer> cnt = new HashMap<>();
    Map<Long, Integer> inner = new HashMap<>();

    public int longestCommonSubpath(int n, int[][] paths) {
        int left = 0, right = N;
        for (int[] path : paths) {
            right = Math.min(right, path.length);
        }
        this.paths = paths;
        while (left < right) {
            // 向上取整二分最大可行公共子路径长度
            int mid = (left + right + 1) >> 1;
            if (check(mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    private boolean check(int mid) {
        cnt.clear();
        inner.clear();
        p[0] = 1;
        for (int j = 0; j < paths.length; ++j) {
            int n = paths[j].length;
            for (int i = 1; i <= n; ++i) {
                // 利用 long 自然溢出（模 2^64）递推计算进制幂与前缀哈希
                p[i] = p[i - 1] * 133331;
                h[i] = h[i - 1] * 133331 + paths[j][i - 1];
            }
            for (int i = mid; i <= n; ++i) {
                long val = get(i - mid + 1, i);
                // 用 inner 记录哈希值上次出现的路径下标，实现单条路径内去重
                if (!inner.containsKey(val) || inner.get(val) != j) {
                    inner.put(val, j);
                    cnt.put(val, cnt.getOrDefault(val, 0) + 1);
                }
            }
        }
        int max = 0;
        for (int val : cnt.values()) {
            max = Math.max(max, val);
        }
        return max == paths.length;
    }

    private long get(int l, int r) {
        // O(1) 计算子路径 [l, r] 的滚动哈希值
        return h[r] - h[l - 1] * p[r - l + 1];
    }
}