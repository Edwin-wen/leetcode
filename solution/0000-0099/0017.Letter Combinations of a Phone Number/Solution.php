// ============================================================================
// 17. 电话号码的字母组合 - 方法二：DFS
//
// 【题目描述】
// 给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。
//
// 给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。
//
// [图示见题面]
//
// 示例 1：
//
// 输入：digits = "23"
// 输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
//
// 示例 2：
//
// 输入：digits = "2"
// 输出：["a","b","c"]
//
// 提示：
//
// - 1 <= digits.length <= 4
//
// - digits[i] 是范围 ['2', '9'] 的一个数字。
//
// 【算法思路】
// 为了避免方法一在逐层扩展时保存所有中间前缀列表，可改用深度优先搜索（回溯）按单个路径生成组合；输入为空时直接返回空列表。
// 维护当前路径字符串 t 与递归下标 i：当 i 到达 digits 末尾时，说明已为每位数字选定字母，将路径加入答案并回溯。
// 否则取出 digits[i] 对应的字母集合，依次将每个字母追加到路径 t 末尾、递归处理 i + 1，返回后再弹出末尾字母恢复现场。
//
// 【图示推演】
// 示例：digits = 「23」
// dfs(0): 选 'a' -> dfs(1): 选 'd' -> 「ad」；回溯选 'e' -> 「ae」；选 'f' -> 「af」
// 回溯至 dfs(0): 换选 'b' -> 生成 「bd」,「be」,「bf」；换选 'c' -> 生成 「cd」,「ce」,「cf」
//
// 【复杂度分析】
// - 时间复杂度：O(n * 4^n)，共有最多 4^n 个叶节点，每次到达叶节点拷贝长度为 n 的路径。
// - 空间复杂度：O(n)，仅占用深度为 n 的递归调用栈与当前路径缓冲（不计返回结果）。
// ============================================================================

class Solution {
    /**
     * @param string $digits
     * @return string[]
     */

    function letterCombinations($digits) {
        $digitMap = [
            '2' => ['a', 'b', 'c'],
            '3' => ['d', 'e', 'f'],
            '4' => ['g', 'h', 'i'],
            '5' => ['j', 'k', 'l'],
            '6' => ['m', 'n', 'o'],
            '7' => ['p', 'q', 'r', 's'],
            '8' => ['t', 'u', 'v'],
            '9' => ['w', 'x', 'y', 'z'],
        ];

        $combinations = [];

        // 从下标 0 开始深度优先回溯构造所有组合
        $this->backtrack($digits, '', 0, $digitMap, $combinations);

        return $combinations;
    }

    function backtrack($digits, $current, $index, $digitMap, &$combinations) {
        // 到达串尾且非空时收集当前完整字母组合
        if ($index === strlen($digits)) {
            if ($current !== '') {
                $combinations[] = $current;
            }
            return;
        }

        $digit = $digits[$index];
        $letters = $digitMap[$digit];

        // 枚举当前数字对应的所有字母并向下一位递归
        foreach ($letters as $letter) {
            $this->backtrack($digits, $current . $letter, $index + 1, $digitMap, $combinations);
        }
    }
}
