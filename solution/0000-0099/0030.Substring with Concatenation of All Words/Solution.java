// clang-format off
// ============================================================================
// 30. 串联所有单词的子串 - 方法一：哈希表 + 滑动窗口
//
// 【算法思路】
// 设 words 共有 n 个单词且每个长度均为 k，串联子串总长固定为 n * k。
// 由于每次只能整词移动步长 k，所有窗口起点按模 k 分成互不干扰的 k 组（余数 i = 0..k-1）。
// 对每组从 l = r = i 开始滑动窗口：右端每次读入一个长为 k 的词 t；若 t 不在目标频次表 cnt 中则整窗清零重置；若某词窗口计数超出目标频次，则不断右移左边界 l 弹出多余单词；当窗口宽度恰好为 n * k 时记录起点 l。
//
// 【图示推演】
// s = 「barfoothefoobarman」, words = [「foo」,「bar」] (n=2, k=3, cnt={foo:1, bar:1})
//   余数 i = 0 (按步长 3 切词: bar | foo | the | foo | bar | man):
//   r=0..3 「bar」: cnt1={bar:1}
//   r=3..6 「foo」: cnt1={bar:1, foo:1}, 窗宽 r-l=6 == n*k -> 记录 l=0
//   r=6..9 「the」: 不在 cnt 中 -> 清空 cnt1, l 跳至 r=9
//   r=9..15 「foo」「bar」: 依次入窗, 窗宽再次达 6 -> 记录 l=9
//
// 【复杂度分析】
// 时间复杂度：O(m * k)，共有 k 组滑动窗口，每组扫描 O(m ╱ k) 个单词，每次单词哈希操作均摊 O(k)。
// 空间复杂度：O(n * k)，哈希表最多存放 words 中的 n 个长度为 k 的单词。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        // 统计 words 中各单词的目标频次
        Map<String, Integer> cnt = new HashMap<>();
        for (var w : words) {
            cnt.merge(w, 1, Integer::sum);
        }
        List<Integer> ans = new ArrayList<>();
        int m = s.length(), n = words.length, k = words[0].length();
        // 枚举余数 i，每次以步长 k 推进左右边界
        for (int i = 0; i < k; ++i) {
            int l = i, r = i;
            Map<String, Integer> cnt1 = new HashMap<>();
            while (r + k <= m) {
                var t = s.substring(r, r + k);
                r += k;
                // 当前词不在 words 词典中，直接清空窗口计数并将 l 重置到 r
                if (!cnt.containsKey(t)) {
                    cnt1.clear();
                    l = r;
                    continue;
                }
                cnt1.merge(t, 1, Integer::sum);
                // 若该单词加入后超出目标次数，不断从左端移出单词直至平衡
                while (cnt1.get(t) > cnt.get(t)) {
                    String w = s.substring(l, l + k);
                    if (cnt1.merge(w, -1, Integer::sum) == 0) {
                        cnt1.remove(w);
                    }
                    l += k;
                }
                // 窗口恰包含 n 个合法单词时，将起始下标 l 收入答案
                if (r - l == n * k) {
                    ans.add(l);
                }
            }
        }
        return ans;
    }
}
