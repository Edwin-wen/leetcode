// ============================================================================
// 39. 组合总和 - 方法一：排序 + 剪枝 + 回溯
//
// 【算法思路】
// 先对 candidates 升序排序，便于后续可行性剪枝；为避免同一组合因选取顺序不同而重复出现，规定每层只能从当前下标 i 及之后的位置选取。
// 定义 dfs(i, s) 表示从下标 i 开始搜索、还需凑出剩余和 s：
// 若 s == 0 则收集当前路径 t；若 s < candidates[i]，因数组已排序后续元素更大，整支直接剪枝返回；否则枚举 j >= i 放入路径并递归 dfs(j, s - candidates[j])（传 j 表示当前元素可重复选取），返回后弹出回溯。
//
// 【图示推演】
// candidates = [2, 3, 6, 7], target = 7
//   dfs(0, 7)
//   ├─ 选 2 -> dfs(0, 5) -> 选 2 -> dfs(0, 3) -> 选 2 -> dfs(0, 1) (1 < 2 剪枝)
//   │                                        └─ 选 3 -> dfs(1, 0) -> 收录 [2, 2, 3]
//   ├─ 选 3 -> dfs(1, 4) -> 选 3 -> dfs(1, 1) (1 < 3 剪枝)
//   └─ 选 7 -> dfs(3, 0) -> 收录 [7]
//
// 【复杂度分析】
// 时间复杂度：O(S * 2^n)（上界常简记为 O(n * 2^n)，其中 n 为数组长度，实际受排序剪枝远小于上界）。
// 空间复杂度：O(target)（递归栈与路径最大深度取决于目标和与最小元素的比值，题目范围下为 O(n) 级别）。
// ============================================================================

class Solution {
    /**
     * @param integer[] $candidates
     * @param integer $target
     * @return integer[][]
     */

    function combinationSum($candidates, $target) {
        $result = [];
        $currentCombination = [];
        $startIndex = 0;

        // 先排序再搜索，利用单调性剪枝
        sort($candidates);
        $this->findCombinations($candidates, $target, $startIndex, $currentCombination, $result);
        return $result;
    }

    function findCombinations($candidates, $target, $startIndex, $currentCombination, &$result) {
        // 剩余目标和为 0，收集当前组合
        if ($target === 0) {
            $result[] = $currentCombination;
            return;
        }

        for ($i = $startIndex; $i < count($candidates); $i++) {
            $num = $candidates[$i];
            // 升序排列下当前元素已超过剩余目标值，后续元素也必超，直接跳出循环
            if ($num > $target) {
                break;
            }
            $currentCombination[] = $num;

            // 递归起始下标仍传 $i，允许重复选取当前元素
            $this->findCombinations($candidates, $target - $num, $i, $currentCombination, $result);
            array_pop($currentCombination);
        }
    }
}
