// clang-format off
// ============================================================================
// 4053. 使每个元素变为回文数的最少操作次数 - 方法一：预处理回文数 + 二分查找
// 【算法思路】
// 每次操作加 2 或减 2 不改变奇偶性，且各元素相互独立，因此每个 x 只需变为最近的同奇偶正回文数 p，操作次数为 |x - p| / 2。
// 枚举前缀 1..10^5 分别镜像拼接偶数长度与奇数长度回文数，按奇偶分组排序。查询时在同奇偶有序表中二分首个 >= x 的回文，与前驱回文比较取最小距离除以 2 累加。
// 【图示推演】
// 预处理分组: ps[0](偶回文) = [2, 4, 6, 8, 22, 44, ...], ps[1](奇回文) = [1, 3, ..., 121, 131, ...]
// 示例: nums = [10, 12, 14, 16] (均为偶数，查 ps[0])
// x=10: 前驱8(差2), 后继22(差12) -> min=2 -> 2/2 = 1 次
// x=12: 前驱8(差4), 后继22(差10) -> min=4 -> 4/2 = 2 次
// x=14: 前驱8(差6), 后继22(差8) -> 3次; x=16: 后继22(差6) -> 3次, 总计 9 次
// 【复杂度分析】
// 时间复杂度：预处理 O(M log M)，查询 O(n log M)；空间复杂度：O(M)，M 约 2*10^5。
// ============================================================================
// clang-format on

class Solution {
    static List<Long>[] ps = new ArrayList[2];

    // 静态代码块预处理全部正回文数并按奇偶分组排序
    static {
        ps[0] = new ArrayList<>();
        ps[1] = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            String s = String.valueOf(i);
            String t1 = new StringBuilder(s).reverse().toString();
            String t2 = new StringBuilder(s.substring(0, s.length() - 1)).reverse().toString();
            // 由前缀镜像生成偶数位和奇数位回文并按奇偶分类
            long x = Long.parseLong(s + t1);
            ps[(int) (x & 1)].add(x);
            long y = Long.parseLong(s + t2);
            ps[(int) (y & 1)].add(y);
        }
        ps[0].sort(Long::compare);
        ps[1].sort(Long::compare);
    }

    public long minOperations(int[] nums) {
        long ans = 0;
        for (int x : nums) {
            List<Long> p = ps[x & 1];
            int l = 0, r = p.size();
            // 二分查找同奇偶列表中首个大于等于 x 的回文下标
            while (l < r) {
                int m = (l + r) >>> 1;
                if (p.get(m) < x) {
                    l = m + 1;
                } else {
                    r = m;
                }
            }
            long t = Long.MAX_VALUE;
            if (l < p.size()) {
                t = p.get(l) - x;
            }
            if (l > 0) {
                t = Math.min(t, (long) x - p.get(l - 1));
            }
            // 取左右相邻回文的较小差值除以 2 计入答案
            ans += t / 2;
        }
        return ans;
    }
}
