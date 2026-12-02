// ============================================================================
// 690. 员工的重要性 - 方法一：哈希表 + DFS
//
// 【算法思路】
// 每个员工只有直系下属的 id 列表，而输入的 employees 数组并未按 id 排序或直接提供索引。
// 先遍历一遍 employees，利用哈希表建立「员工 id -> 员工对象」的 O(1) 映射，方便在递归过程中快速定位任意下属。
// 随后从目标员工 id 出发执行深度优先搜索 dfs(i)：累加当前员工的 importance，并递归加上其所有直系下属 j 的 dfs(j) 返回值，由于管理结构为树（每人至多一名直接领导），无需额外去重。
//
// 【图示推演】
// 示例：employees = [[1, 5, [2, 3]], [2, 3, []], [3, 3, []]], id = 1
// 哈希表 d：{1: Emp(5,[2,3]), 2: Emp(3,[]), 3: Emp(3,[])}
// dfs(1) = 5 + dfs(2) + dfs(3)
//   ├─ dfs(2) = 3（无下属）
//   └─ dfs(3) = 3（无下属）
// 汇总返回：5 + 3 + 3 = 11
//
// 【复杂度分析】
// - 时间复杂度：O(n)，建表与 DFS 各访问每个员工至多一次，n 为员工总数。
// - 空间复杂度：O(n)，哈希表与递归调用栈共占用 O(n) 空间。
// ============================================================================

/**
 * Definition for Employee.
 * function Employee(id, importance, subordinates) {
 *     this.id = id;
 *     this.importance = importance;
 *     this.subordinates = subordinates;
 * }
 */

/**
 * @param {Employee[]} employees
 * @param {number} id
 * @return {number}
 */
var GetImportance = function (employees, id) {
    const d = new Map();
    // 用 Map 建立员工 id 到员工对象的索引
    for (const e of employees) {
        d.set(e.id, e);
    }
    const dfs = i => {
        // 累加当前员工重要度，并递归加上所有直系下属子树和
        let s = d.get(i).importance;
        for (const j of d.get(i).subordinates) {
            s += dfs(j);
        }
        return s;
    };
    // 从给定 id 开始计算总重要度
    return dfs(id);
};
