// ============================================================================
// 2418. 按身高排序 - 方法二：二元组绑定排序
// 【算法思路】
// 将每个人的身高与下标（或姓名）打包为二元组，按身高降序对二元组列表排序。
// 最后按排序后的顺序提取对应姓名组成结果数组返回。
// 【图示推演】
// 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
//   打包二元组：[(180, 「Mary」), (165, 「John」), (170, 「Emma」)]
//   按身高降序：[(180, 「Mary」), (170, 「Emma」), (165, 「John」)]
//   提取姓名：[「Mary」, 「Emma」, 「John」]
// 【复杂度分析】
// 时间复杂度：O(n log n)，二元组排序耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储二元组数组。
// ============================================================================

impl Solution {
    pub fn sort_people(names: Vec<String>, heights: Vec<i32>) -> Vec<String> {
        // 将姓名与身高打包为二元组向量
        let mut combine: Vec<(String, i32)> = names.into_iter().zip(heights.into_iter()).collect();
        // 按身高降序排序后提取姓名
        combine.sort_by(|a, b| b.1.cmp(&a.1));
        combine.iter().map(|s| s.0.clone()).collect()
    }
}
