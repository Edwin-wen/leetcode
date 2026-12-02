// ============================================================================
// 1340. 跳跃游戏 V - 方法二：排序 + 动态规划
// 【算法思路】
// 由于每次跳跃只能从高柱跳向严格更矮的柱子，状态转移天然满足按柱高从小到大的拓扑序。
// 将所有下标按 arr[i] 升序排列后依次计算 f[i]（初值 1），向左、向右各扫描至多 d 步并在遇到 >= arr[i] 时停止，用 f[i] = max(f[i], 1 + f[j]) 更新。
// 【图示推演】
// 示例: arr = [6, 4, 14, 6, 8], d = 2
// 按高度升序处理下标: 1(4) -> 0(6) -> 3(6) -> 4(8) -> 2(14)
// f[1]=1; f[0]=1+f[1]=2; f[3]=1; f[4]=1+f[3]=2
// f[2]=max(1+f[0], 1+f[1], 1+f[3], 1+f[4]) = 3 -> 返回 max(f) = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n * d)，排序耗时 O(n log n)，DP 转移耗时 O(n * d)。
// 空间复杂度：O(n)，存储排序下标数组与 DP 数组 f。
// ============================================================================

impl Solution {
    pub fn max_jumps(arr: Vec<i32>, d: i32) -> i32 {
        let n = arr.len();
        let d = d as usize;

        let mut idx: Vec<usize> = (0..n).collect();
        // 按柱高升序排序下标
        idx.sort_by_key(|&i| arr[i]);

        let mut f = vec![1; n];

        for &i in &idx {
            let mut j = i as i32 - 1;
            while j >= 0 {
                let k = j as usize;

                // 向左扫描遇超距或阻挡时停止
                if i - k > d || arr[k] >= arr[i] {
                    break;
                }

                f[i] = f[i].max(1 + f[k]);
                j -= 1;
            }

            let mut j = i + 1;
            while j < n {
                // 向右扫描遇超距或阻挡时停止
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
