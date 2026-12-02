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

class Solution {

    /**
     * @param String $s
     * @param String[] $words
     * @return Integer[]
     */
    function findSubstring($s, $words) {
        // 预处理 words 的目标词频映射
        $cnt = [];
        foreach ($words as $w) {
            if (isset($cnt[$w])) {
                $cnt[$w]++;
            } else {
                $cnt[$w] = 1;
            }
        }

        $ans = [];
        $m = strlen($s);
        $n = count($words);
        $k = strlen($words[0]);

        // 以步长 k 划分出 k 条互不重叠的滑动路径
        for ($i = 0; $i < $k; $i++) {
            $l = $i;
            $r = $i;
            $cnt1 = [];
            while ($r + $k <= $m) {
                $t = substr($s, $r, $k);
                $r += $k;

                // 读到不在 words 中的单词时整窗作废，重新开始统计
                if (!isset($cnt[$t])) {
                    $cnt1 = [];
                    $l = $r;
                    continue;
                }

                if (isset($cnt1[$t])) {
                    $cnt1[$t]++;
                } else {
                    $cnt1[$t] = 1;
                }

                // 某单词计数超限则从左端逐个剔除，直到恢复不超过 cnt[t]
                while ($cnt1[$t] > $cnt[$t]) {
                    $w = substr($s, $l, $k);
                    $cnt1[$w]--;
                    if ($cnt1[$w] == 0) {
                        unset($cnt1[$w]);
                    }
                    $l += $k;
                }

                // 满足无超频词且总长度等于 n * k，记录当前左边界
                if ($r - $l == $n * $k) {
                    $ans[] = $l;
                }
            }
        }

        return $ans;
    }
}
