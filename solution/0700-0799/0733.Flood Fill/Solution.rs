// ============================================================================
// 733. 图像渲染 - 方法一：深度优先搜索 (DFS)
//
// 【算法思路】
// 记录起点像素的原始颜色 oc = image[sr][sc]。若 oc == color，说明无需任何修改，直接返回原图即可（也避免了无限递归）。
// 否则从 (sr, sc) 开始 DFS：先把当前格改为新颜色 color（兼作已访问标记，防止重复访问），再枚举上下左右四个方向。
// 若相邻坐标未越界且像素值仍等于原始颜色 oc，则递归渲染该相邻像素。
//
// 【图示推演】
// image = [[1,1,1],[1,1,0],[1,0,1]], sr=1, sc=1, color=2 (oc=1)
// DFS(1,1) -> 染 2, 扩向 (0,1),(2,1)[0跳过],(1,0),(1,2)[0跳过]
// DFS(0,1) -> 染 2 -> DFS(0,0) -> 染 2 -> DFS(1,0) -> 染 2 -> DFS(2,0) -> 染 2; DFS(0,2) -> 染 2
// 结果: [[2,2,2],[2,2,0],[2,0,1]] (右下角 (2,2) 不连通，保持 1)
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)（递归调用栈深度），其中 m、n 为图像行数和列数。
// ============================================================================

impl Solution {
    pub fn flood_fill(mut image: Vec<Vec<i32>>, sr: i32, sc: i32, color: i32) -> Vec<Vec<i32>> {
        let m = image.len();
        let n = image[0].len();
        let sr = sr as usize;
        let sc = sc as usize;

        let oc = image[sr][sc];
        // 起点原色等于目标色时无需染色，直接返回
        if oc == color {
            return image;
        }
        let dirs = [-1, 0, 1, 0, -1];
        fn dfs(
            image: &mut Vec<Vec<i32>>,
            i: usize,
            j: usize,
            oc: i32,
            color: i32,
            m: usize,
            n: usize,
            dirs: &[i32; 5],
        ) {
            // 立即更新当前像素颜色以标记已访问
            image[i][j] = color;
            for k in 0..4 {
                let x = i as isize + dirs[k] as isize;
                let y = j as isize + dirs[k + 1] as isize;
                // 用 isize 处理带负偏移的坐标，再强转 usize 访问与 oc 同色的邻格
                if x >= 0 && x < m as isize && y >= 0 && y < n as isize {
                    let x = x as usize;
                    let y = y as usize;
                    if image[x][y] == oc {
                        dfs(image, x, y, oc, color, m, n, dirs);
                    }
                }
            }
        }

        dfs(&mut image, sr, sc, oc, color, m, n, &dirs);
        image
    }
}
