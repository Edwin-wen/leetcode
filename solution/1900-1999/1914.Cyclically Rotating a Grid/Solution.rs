// ============================================================================
// 1914. 循环轮转矩阵 - 方法一：逐层模拟
//
// 【算法思路】
// 矩阵由 min(m, n) / 2 个互不相交的同心环组成，每一层的循环轮转相互独立。
// 对第 p 层按顺时针顺序依次收集上、右、下、左四条边的元素存入一维数组 nums，记环长为 l。
// 逆时针轮转 k 次等价于将顺时针数组循环左移 k % l 位，因此只需从下标 k % l 开始依次写回四条边即可。
//
// 【图示推演】
// 以 grid = [[40,10],[30,20]], k = 1 为例（仅第 0 层）：
// 顺时针收集四边：上[40] → 右[10] → 下[20] → 左[30]，得 nums = [40, 10, 20, 30]，l = 4
// k % l = 1，从 nums[1] 开始循环写回四边：
//   上: 10  右: 20  下: 30  左: 40  =>  [[10,20],[40,30]]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，矩阵中每个元素被收集和写回各一次。
// 空间复杂度：O(m + n)，临时数组 nums 最多存储最外层的 2(m + n - 2) 个元素。
// ============================================================================

impl Solution {
    pub fn rotate_grid(grid: Vec<Vec<i32>>, k: i32) -> Vec<Vec<i32>> {
        let mut grid = grid;
        let m = grid.len();
        let n = grid[0].len();

        let mut rotate = |p: usize, mut k: usize| {
            let mut nums = Vec::new();
            // 按顺时针依次收集第 p 层的上、右、下、左四条边元素
            for j in p..n - p - 1 {
                nums.push(grid[p][j]);
            }
            for i in p..m - p - 1 {
                nums.push(grid[i][n - p - 1]);
            }
            for j in (p + 1..n - p).rev() {
                nums.push(grid[m - p - 1][j]);
            }
            for i in (p + 1..m - p).rev() {
                nums.push(grid[i][p]);
            }
            let l = nums.len();
            if l == 0 {
                return;
            }
            // 对环长 l 取模，消除整圈无效旋转
            k %= l;
            if k == 0 {
                return;
            }
            for j in p..n - p - 1 {
                // 从偏移量 k 开始循环写回四条边，完成逆时针轮转
                grid[p][j] = nums[k];
                k = (k + 1) % l;
            }
            for i in p..m - p - 1 {
                grid[i][n - p - 1] = nums[k];
                k = (k + 1) % l;
            }
            for j in (p + 1..n - p).rev() {
                grid[m - p - 1][j] = nums[k];
                k = (k + 1) % l;
            }
            for i in (p + 1..m - p).rev() {
                grid[i][p] = nums[k];
                k = (k + 1) % l;
            }
        };

        // 计算总层数 min(m/2, n/2) 并从外到内逐层旋转
        let layers = std::cmp::min(m / 2, n / 2);
        for i in 0..layers {
            rotate(i, k as usize);
        }
        grid
    }
}
