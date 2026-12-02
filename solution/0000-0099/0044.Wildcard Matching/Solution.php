// ============================================================================
// 44. 通配符匹配 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示 s[i..] 与 p[j..] 这一对后缀能否完全匹配，原问题等价于 dfs(0, 0)。
// 遇到普通字符或「?」时只能一对一消耗并转移到 (i + 1, j + 1)；遇到「*」时可匹配多字符 (i + 1, j)、单字符 (i + 1, j + 1) 或空串 (i, j + 1)。
// 利用记忆化表缓存每个 (i, j) 的匹配结果，消除「*」分叉带来的大量重复子问题搜索。
//
// 【图示推演】
// 以 s = 「adceb」, p = 「*a*b」 为例：
// dfs(0, 0) 遇 '*': 尝试跳过「*」-> dfs(0, 1)('a'匹配'a') -> dfs(1, 2)('*')
// dfs(1, 2) 遇 '*': 连续吞掉 'd','c','e' -> dfs(4, 2) -> 跳过「*」-> dfs(4, 3)
// dfs(4, 3)('b'=='b') -> dfs(5, 4) 双串同时到达末尾 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(mn)：状态数为 mn，每个状态在记忆化下只计算常数次转移。
// 空间复杂度 O(mn)：记忆化表格与递归调用栈空间均为 O(mn) 量级。
// ============================================================================

class Solution {
    /**
     * @param string $s
     * @param string $p
     * @return boolean
     */
    private $f;
    private $s;
    private $p;
    private $m;
    private $n;

    function isMatch($s, $p) {
        $this->s = $s;
        $this->p = $p;
        $this->m = strlen($s);
        $this->n = strlen($p);
        $this->f = [];
        for ($i = 0; $i < $this->m; $i++) {
            $this->f[$i] = array_fill(0, $this->n, null);
        }
        return $this->dfs(0, 0);
    }

    function dfs($i, $j) {
        // s 耗尽时检查 p 是否结束或余下全为通配符「*」
        if ($i >= $this->m) {
            return $j >= $this->n || ($this->p[$j] == '*' && $this->dfs($i, $j + 1));
        }
        if ($j >= $this->n) {
            return false;
        }
        // 读取记忆化缓存，防止「*」造成指数级重复搜索
        if ($this->f[$i][$j] !== null) {
            return $this->f[$i][$j];
        }
        if ($this->p[$j] == '*') {
            // 「*」可对应匹配多字符、单字符或空序列
            $this->f[$i][$j] =
                $this->dfs($i + 1, $j) || $this->dfs($i + 1, $j + 1) || $this->dfs($i, $j + 1);
        } else {
            // 普通字符与「?」需匹配当前字符并递归验证后缀
            $this->f[$i][$j] =
                ($this->p[$j] == '?' || $this->s[$i] == $this->p[$j]) && $this->dfs($i + 1, $j + 1);
        }
        return $this->f[$i][$j];
    }
}
