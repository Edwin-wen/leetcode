// ============================================================================
// 216. 组合总和 III - 方法二：剪枝 + 回溯（枚举下一位）
//
// 【题目描述】
// 找出所有相加之和为 n 的 k 个数的组合，且满足下列条件：
//
// - 只使用数字1到9
//
// - 每个数字 最多使用一次
//
// 返回 所有可能的有效组合的列表 。该列表不能包含相同的组合两次，组合可以以任何顺序返回。
//
// 示例 1:
//
// 输入: k = 3, n = 7
// 输出: [[1,2,4]]
// 解释:
// 1 + 2 + 4 = 7
// 没有其他符合的组合了。
//
// 示例 2:
//
// 输入: k = 3, n = 9
// 输出: [[1,2,6], [1,3,5], [2,3,4]]
// 解释:
// 1 + 2 + 6 = 9
// 1 + 3 + 5 = 9
// 2 + 3 + 4 = 9
// 没有其他符合的组合了。
//
// 示例 3:
//
// 输入: k = 4, n = 1
// 输出: []
// 解释: 不存在有效的组合。
// 在[1,9]范围内使用4个不同的数字，我们可以得到的最小和是1+2+3+4 = 10，因为10 > 1，没有有效的组合。
//
// 提示:
//
// - 2 <= k <= 9
//
// - 1 <= n <= 60
//
// 【算法思路】
// 与「选或不选」等价，但从组合树角度每次显式枚举下一个要加入组合的最小数字 j ∈ [i, 9]，避免出现顺序不同的重复组合。
// 若当前剩余和 s == 0 且路径长度等于 k，记录合法组合；若 i > 9、i > s 或路径已满 k 个数，立即剪枝返回。
// 循环中将 j 放入路径后递归 dfs(j + 1, s - j)，返回后弹出 j 进行回溯。
//
// 【图示推演】
// 例：k = 3, n = 7
//   root: 选 1 -> [1] (剩6): 选 2 -> [1,2] (剩4): 试 3 (剩1, 下层4>1剪枝), 试 4 -> [1,2,4] (剩0, 收录!)
//                            选 3 -> [1,3] (剩3): 试 4 (4>3 剪枝)
//         选 2 -> [2] (剩5): 选 3 -> [2,3] (剩2, 下层4>2剪枝)
//   最终唯一解为 [[1, 2, 4]]
//
// 【复杂度分析】
// 时间复杂度：O(k · C(9, k))，组合搜索树叶子节点总数受限于 C(9, k)。
// 空间复杂度：O(k)，回溯路径和递归栈深度不超过 k。
//
// 【语言实现说明】
// Rust 版本采用方法二（for 循环枚举下一个数字）并预构建了 1..=9 的候选向量。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn combination_sum3(k: i32, n: i32) -> Vec<Vec<i32>> {
        let mut ret = Vec::new();
        let mut candidates = (1..=9).collect();
        let mut cur_vec = Vec::new();
        Self::dfs(n, k, 0, 0, &mut cur_vec, &mut candidates, &mut ret);
        ret
    }

    #[allow(dead_code)]
    fn dfs(
        target: i32,
        length: i32,
        cur_index: usize,
        cur_sum: i32,
        cur_vec: &mut Vec<i32>,
        candidates: &Vec<i32>,
        ans: &mut Vec<Vec<i32>>,
    ) {
        // 和超标或已选个数超过 k 时剪枝返回
        if cur_sum > target || cur_vec.len() > (length as usize) {
            // No answer for this
            return;
        }
        // 恰好凑满长度与目标和，克隆当前组合写入答案
        if cur_sum == target && cur_vec.len() == (length as usize) {
            // We get an answer
            ans.push(cur_vec.clone());
            return;
        }
        // 从 cur_index 起枚举下一个可选数字，递归时起点后移避免重复
        for i in cur_index..candidates.len() {
            cur_vec.push(candidates[i]);
            Self::dfs(
                target,
                length,
                i + 1,
                cur_sum + candidates[i],
                cur_vec,
                candidates,
                ans,
            );
            cur_vec.pop().unwrap();
        }
    }
}
