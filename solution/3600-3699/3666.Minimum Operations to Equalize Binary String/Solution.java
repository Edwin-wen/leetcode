// clang-format off
// ============================================================================
// 3666. 使二进制字符串全为 1 的最少操作次数 - 方法一：BFS + 有序集合
// 【算法思路】
// 将状态抽象为当前字符串中 '0' 的个数 cur。若一次操作翻转 x 个 '0' 与 k - x 个 '1'，新状态为 cur + k - 2x；由于 x ∈ [max(k - n + cur, 0), min(cur, k)]，所有可达新状态构成同奇偶区间 [l, r]。
// 按奇偶性将未访问状态 0..n 存入两个有序集合 ts[0]、ts[1] 中，从初始 '0' 的个数 cnt0 出发做按层 BFS：每次在 ts[l % 2] 中二分定位到 >= l 的元素，将区间 [l, r] 内所有未访问状态入队并从集合删除，首次到达状态 0 的层数即为最少操作次数。
// 【图示推演】
// 示例 s = 「0101」, n = 4, k = 3, 初始 cnt0 = 2：
//   第 0 层 cur=2 -> x∈[1,2] -> 新状态区间 [1, 3] (奇数) -> 入队 1, 3
//   第 1 层 cur=3 -> x∈[2,3] -> 新状态区间 [0, 2] (偶数) -> 入队 0
//   第 2 层弹出 0 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个状态 0..n 至多入队并从有序集合删除一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(String s, int k) {
        int n = s.length();

        TreeSet<Integer>[] ts = new TreeSet[2];
        Arrays.setAll(ts, i -> new TreeSet<>());

        for (int i = 0; i <= n; i++) {
            // 按奇偶性将所有未访问的 '0' 计数状态存入两个 TreeSet
            ts[i % 2].add(i);
        }

        int cnt0 = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                cnt0++;
            }
        }

        ts[cnt0 % 2].remove(cnt0);

        Deque<Integer> q = new ArrayDeque<>();
        q.offer(cnt0);

        int ans = 0;
        while (!q.isEmpty()) {
            for (int size = q.size(); size > 0; --size) {
                int cur = q.poll();
                if (cur == 0) {
                    return ans;
                }

                // 计算一次翻转 k 位后 '0' 个数的可达同奇偶区间 [l, r]
                int l = cur + k - 2 * Math.min(cur, k);
                int r = cur + k - 2 * Math.max(k - n + cur, 0);

                TreeSet<Integer> t = ts[l % 2];

                Integer next = t.ceiling(l);
                while (next != null && next <= r) {
                    // 将区间 [l, r] 内所有未访问状态入队并立即删除，避免重复访问
                    q.offer(next);
                    t.remove(next);
                    next = t.ceiling(l);
                }
            }
            ans++;
        }

        return -1;
    }
}
