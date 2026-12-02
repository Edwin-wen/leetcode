// ============================================================================
// 40. 组合总和 II - 方法一：排序 + 剪枝 + 回溯
//
// 【算法思路】
// 本题中每个元素在组合中至多使用一次，且 candidates 可能含重复数字。先对数组升序排序，使相同元素相邻并支持大小剪枝。
// 在 dfs(i, s) 中：若 s == 0 则收集路径；若 i >= n 或 s < candidates[i] 则剪枝返回。
// 遍历 j in [i, n)：若 j > i 且 candidates[j] == candidates[j - 1]，说明同一递归层中该值已搜索过，跳过以去重；选定后递归调用 dfs(j + 1, s - candidates[j])，保证同一元素不被复用。
//
// 【图示推演】
// candidates = [1, 1, 2, 5, 6, 7, 10], target = 8 (排序后)
//   层 i=0:
//     j=0 选 1 -> dfs(1, 7): 可用后一个 1 -> 凑出 [1, 1, 6], [1, 2, 5], [1, 7]
//     j=1 值仍为 1 (j > i 且 nums[1]==nums[0]) -> 同层跳过! 避免再出重复 [1, 2, 5]/[1, 7]
//     j=2 选 2 -> dfs(3, 6) -> 凑出 [2, 6]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，每个元素至多选或不选，剪枝后实际搜索量远低于最坏上界。
// 空间复杂度：O(n)，递归栈与路径数组最大深度均为 n。
// ============================================================================

class Solution {
    /**
     * @param integer[] $candidates
     * @param integer $target
     * @return integer[][]
     */

    function combinationSum2($candidates, $target) {
        $result = [];
        $currentCombination = [];
        $startIndex = 0;

        // 先升序排列候选数组
        sort($candidates);
        $this->findCombinations($candidates, $target, $startIndex, $currentCombination, $result);
        return $result;
    }

    function findCombinations($candidates, $target, $startIndex, $currentCombination, &$result) {
        if ($target === 0) {
            $result[] = $currentCombination;
            return;
        }

        for ($i = $startIndex; $i < count($candidates); $i++) {
            $num = $candidates[$i];
            // 数组已排序，当前值大于剩余目标和时后续更大，直接跳出
            if ($num > $target) {
                break;
            }

            // 同层去重：若与同一层前一个考察过的数相等则跳过
            if ($i > $startIndex && $candidates[$i] === $candidates[$i - 1]) {
                continue;
            }
            $currentCombination[] = $num;

            // 传入 $i + 1 防止同一元素被重复使用
            $this->findCombinations(
                $candidates,
                $target - $num,
                $i + 1,
                $currentCombination,
                $result,
            );
            array_pop($currentCombination);
        }
    }
}
