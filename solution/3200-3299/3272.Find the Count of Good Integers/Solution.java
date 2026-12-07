// clang-format off
// ============================================================================
// 3272. 统计好整数的数目 - 方法一：枚举 + 组合数学
// 【算法思路】
// 长度为 n 的回文数由其前半部分（长度为 ceil(n/2)）唯一决定，枚举范围 [base, 10*base)（其中 base = 10^((n-1)//2)），反转拼接（n 为奇数时跳过中间重复位）即得全部无前导零的 n 位回文数。
// 若该回文数能被 k 整除，则将其各位数字排序成规范串 t 存入集合 vis 去重；对每个未统计过的数位多重集合，用组合公式 (n - cnt[0]) * (n - 1)! / (cnt[0]! * ... * cnt[9]!) 计算无前导零的不同排列数并累加。
// 【图示推演】
// 以 n = 3, k = 5 为例，base = 10，枚举前半 i ∈ [10, 99]：
// i = 51 -> 回文 「515」，515 % 5 == 0 -> 排序串 「155」
// 数位计数 cnt[1]=1, cnt[5]=2, cnt[0]=0 -> 排列数 = (3-0)*2! / (1!*2!) = 3（155,515,551）
// 遍历全部 k 回文数并按排序串去重累加，共得 27 个好整数。
// 【复杂度分析】
// 时间复杂度 O(10^m * n log n)，空间复杂度 O(10^m * n)，其中 m = floor((n - 1) / 2)。
// ============================================================================
// clang-format on

class Solution {
    public long countGoodIntegers(int n, int k) {
        long[] fac = new long[n + 1];
        fac[0] = 1;
        for (int i = 1; i <= n; i++) {
            fac[i] = fac[i - 1] * i;
        }

        long ans = 0;
        Set<String> vis = new HashSet<>();
        int base = (int) Math.pow(10, (n - 1) / 2);

        for (int i = base; i < base * 10; i++) {
            String s = String.valueOf(i);
            StringBuilder sb = new StringBuilder(s).reverse();
            // 反转前半部分并拼接构造完整的 n 位回文数
            s += sb.substring(n % 2);
            if (Long.parseLong(s) % k != 0) {
                continue;
            }

            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String t = new String(arr);
            // 用排序后的数字串去重同一数位多重集合
            if (vis.contains(t)) {
                continue;
            }
            vis.add(t);
            int[] cnt = new int[10];
            for (char c : arr) {
                cnt[c - '0']++;
            }

            // 组合公式计算无前导零的合法排列数
            long res = (n - cnt[0]) * fac[n - 1];
            for (int x : cnt) {
                res /= fac[x];
            }
            ans += res;
        }

        return ans;
    }
}
