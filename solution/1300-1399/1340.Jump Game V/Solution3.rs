// ============================================================================
// 1340. 跳跃游戏 V - 方法三：排序 + 动态规划
// 【算法思路】
// 定义 f[i] 表示从下标 i 出发最多可访问的下标数，初始全为 1；因为只能跳到严格更矮的柱子，f[i] 仅依赖更矮下标的状态。
// 将下标按 arr[i] 升序排序后自底向上递推：处理 i 时左右窗口内所有更矮柱子的 f[j] 均已确定，左右扫描至多 d 步（遇 >= arr[i] 即停）更新 f[i] = max(f[i], 1 + f[j])。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// 高度升序索引: [1, 0, 3, 4, 2]
// 依次更新: f[1]=1 -> f[0]=2 -> f[3]=1 -> f[4]=2 -> f[2]=3
// 最终答案为 max(f) = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n * d)，排序 O(n log n) 与左右扫描转移 O(n * d)。
// 空间复杂度：O(n)，用于存储索引数组与 DP 数组 f。
// ============================================================================

impl Solution {
    pub fn max_jumps(arr: Vec<i32>, d: i32) -> i32 {
        let n = arr.len();
        let d = d as usize;

        let mut idx: Vec<usize> = (0..n).collect();
        // 按高度升序排序索引
        idx.sort_by_key(|&i| arr[i]);

        let mut f = vec![1; n];

        for &i in &idx {
            let mut j = i as i32 - 1;
            while j >= 0 {
                let k = j as usize;

                // 向左扫描，超距或遇阻挡中断
                if i - k > d || arr[k] >= arr[i] {
                    break;
                }

                f[i] = f[i].max(1 + f[k]);
                j -= 1;
            }

            let mut j = i + 1;
            while j < n {
                // 向右扫描，超距或遇阻挡中断
                if j - i > d || arr[j] >= arr[i] {
                    break;
                }

                f[i] = f[i].max(1 + f[j]);
                j += 1;
            }
        }

        *f.iter().max().unwrap()
    }
}
