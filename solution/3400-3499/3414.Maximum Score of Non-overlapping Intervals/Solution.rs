// ============================================================================
// 3414. 不重叠区间的最大得分 - 方法一：排序 + 二分查找 + 动态规划
//
// 【算法思路】
// 将每个区间附加原始下标后按左端点升序排序，并用二分查找预处理 nxt[i]，表示第一个左端点严格大于区间 i 右端点的位置（端点重合视为重叠）。
// 定义 f[i][k] 表示从排序后第 i 个区间起最多选 k 个不重叠区间的最大权重和，g[i][k] 记录对应的字典序最小原始下标有序列表。
// 倒序转移：不选第 i 个区间继承 (f[i+1][k], g[i+1][k])；选第 i 个区间则从 (f[nxt[i]][k-1], g[nxt[i]][k-1]) 转移并有序插入当前原始下标，权重更大或同权字典序更小时更新。
//
// 【图示推演】
// 排序后区间 (l, r, w, orig_idx) 与 nxt[i] 转移示意:
//   i=0 [1,3,2,0] -> nxt[0]=2 ([4,5] 起不重叠)
//   i=1 [1,5,5,2] -> nxt[1]=3 ([6,9] 起不重叠)
//   转移 f[i][k] = max(不选: f[i+1][k], 选: f[nxt[i]][k-1] + w_i)
//   同分时比较升序原始下标序列 g[i][k]，最终返回 g[0][4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分均为 O(n log n)，DP 状态数 4n 且下标列表长度不超过 4。
// 空间复杂度：O(n)，用于存储排序数组、nxt 数组及 DP 状态表。
// ============================================================================

impl Solution {
    pub fn maximum_weight(intervals: Vec<Vec<i32>>) -> Vec<i32> {
        let n = intervals.len();
        let mut arr: Vec<[i32; 4]> = intervals
            .iter()
            .enumerate()
            .map(|(i, e)| [e[0], e[1], e[2], i as i32])
            .collect();
        // 附加原始下标后按左端点升序排序
        arr.sort_unstable();
        let mut nxt = vec![0; n];
        for i in 0..n {
            let mut l = i + 1;
            let mut r = n;
            // 二分查找首个左端点严格大于当前右端点的不重叠区间 nxt[i]
            while l < r {
                let mid = (l + r) >> 1;
                if arr[mid][0] > arr[i][1] {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            nxt[i] = l;
        }
        let mut f = vec![[0i64; 5]; n + 1];
        let mut g: Vec<[Vec<i32>; 5]> = vec![Default::default(); n + 1];
        for i in (0..n).rev() {
            for k in 1..5 {
                let s1 = f[i + 1][k];
                let a1 = g[i + 1][k].clone();
                let mut a2 = g[nxt[i]][k - 1].clone();
                let x = arr[i][3];
                // 使用 partition_point 将当前原始下标有序插入方案列表
                let j = a2.partition_point(|&v| v < x);
                a2.insert(j, x);
                let s2 = f[nxt[i]][k - 1] + arr[i][2] as i64;
                // 优先取权重更大者，权重相同时取下标序列字典序更小者
                if s2 > s1 || (s2 == s1 && a2 < a1) {
                    f[i][k] = s2;
                    g[i][k] = a2;
                } else {
                    f[i][k] = s1;
                    g[i][k] = a1;
                }
            }
        }
        g[0][4].clone()
    }
}
