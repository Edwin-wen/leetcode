// clang-format off
// ============================================================================
// 1419. 数青蛙 - 方法一：计数 + 模拟
// 【算法思路】
// 每只青蛙必须严格按 c -> r -> o -> a -> k 的顺序发声，且有效字符串长度必为 5 的倍数。
// 将 c, r, o, a, k 映射为下标 0..4，用 cnt[i] 表示当前处于第 i 阶段的青蛙数，x 表示当前正在鸣叫（未完成 k）的青蛙总数，ans 记录 x 的历史最大值。
// 遍历字符对应下标 i：若 i == 0（遇到 c），新开一只青蛙，x 加 1 并更新 ans；否则必须有处于前驱阶段 i - 1 的青蛙，将 cnt[i - 1] 减 1（若减后小于 0 说明序列非法直接返回 -1），且当 i == 4（遇到 k）时一只青蛙完成鸣叫，x 减 1。
// 遍历结束后，若仍有未完成鸣叫的青蛙（x > 0）则返回 -1，否则返回 ans。
// 【图示推演】
// croakOfFrogs = 「crcoakroak」
// c: cnt=[1,0,0,0,0], x=1, ans=1
// r: cnt=[0,1,0,0,0], x=1
// c: cnt=[1,1,0,0,0], x=2, ans=2 (并发两只青蛙)
// o->a->k: 第一只完成 x=1; 后续 r->o->a->k: 第二只完成 x=0 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，只需一次线性扫描。
// 空间复杂度：O(C)，仅需固定长度的映射数组与状态计数数组（C = 26）。
// ============================================================================
// clang-format on

class Solution {
    public int minNumberOfFrogs(String croakOfFrogs) {
        int n = croakOfFrogs.length();
        // 剪枝：长度非 5 的倍数直接返回 -1
        if (n % 5 != 0) {
            return -1;
        }
        int[] idx = new int[26];
        String s = "croak";
        for (int i = 0; i < 5; ++i) {
            idx[s.charAt(i) - 'a'] = i;
        }
        int[] cnt = new int[5];
        int ans = 0, x = 0;
        for (int k = 0; k < n; ++k) {
            int i = idx[croakOfFrogs.charAt(k) - 'a'];
            ++cnt[i];
            if (i == 0) {
                // 遇到 c 说明新青蛙开始鸣叫，更新同时鸣叫的最大数
                ans = Math.max(ans, ++x);
            } else {
                // 后续字母必须衔接前一阶段，若无可用前驱则非法
                if (--cnt[i - 1] < 0) {
                    return -1;
                }
                if (i == 4) {
                    // 遇到 k 结束一只青蛙的鸣叫，并发数减 1
                    --x;
                }
            }
        }
        return x > 0 ? -1 : ans;
    }
}