// ============================================================================
// 1504. 统计全 1 子矩形 - 方法二：单调栈
// 【算法思路】
// 在预处理每行向左连续 1 宽度 g[i][j] 的基础上，按列从上到下扫描，用单调递增栈保存三元组 (宽度 w, 行号 r, 以 (r,j) 为右下角的矩形数 c)。
// 弹出栈顶所有宽度 >= cur 的元素后：若栈空则 0..i 行最小宽度均为 cur，贡献 cur * (i + 1)；否则栈顶 r 及以上贡献直接复用 c，r+1..i 行贡献 cur * (i - r)，将每格向上扫描优化为摊还 O(1)。
// 【图示推演】
// 某列宽度序列 g[*][j] = [1, 2, 2]
// i=0(cur=1): 栈空, cnt=1*1=1, 入栈 (1, 0, 1)
// i=1(cur=2): 栈顶(1,0,1)<2, cnt=1+2*(1-0)=3, 入栈 (2, 1, 3)
// i=2(cur=2): 弹出(2,1,3), 栈顶(1,0,1), cnt=1+2*(2-0)=5
// 【复杂度分析】
// 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
// ============================================================================

impl Solution {
    pub fn num_submat(mat: Vec<Vec<i32>>) -> i32 {
        let m = mat.len();
        let n = mat[0].len();
        let mut g = vec![vec![0; n]; m];
        for i in 0..m {
            for j in 0..n {
                if mat[i][j] == 1 {
                    g[i][j] = if j == 0 { 1 } else { 1 + g[i][j - 1] };
                }
            }
        }
        let mut ans = 0;
        for j in 0..n {
            let mut stk: Vec<(i32, i32, i32)> = Vec::new();
            for i in 0..m {
                let cur = g[i][j];
                // 弹出宽度 >= cur 的栈顶元素
                while !stk.is_empty() && stk.last().unwrap().0 >= cur {
                    stk.pop();
                }
                let cnt = if stk.is_empty() {
                    cur * (i as i32 + 1)
                } else {
                    let t = stk.last().unwrap();
                    // 复用栈顶行及以上的贡献并加上中间行贡献
                    t.2 + cur * (i as i32 - t.1)
                };
                ans += cnt;
                // 将当前状态三元组压入单调栈
                stk.push((cur, i as i32, cnt));
            }
        }
        ans
    }
}
