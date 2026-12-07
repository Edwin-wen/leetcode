// ============================================================================
// 690. 员工的重要性 - 方法一：哈希表 + DFS
//
// 【题目描述】
// 你有一个保存员工信息的数据结构，它包含了员工唯一的 id ，重要度和直系下属的 id 。
//
// 给定一个员工数组 employees，其中：
//
// - employees[i].id 是第 i 个员工的 ID。
//
// - employees[i].importance 是第 i 个员工的重要度。
//
// - employees[i].subordinates 是第 i 名员工的直接下属的 ID 列表。
//
// 给定一个整数 id 表示一个员工的 ID，返回这个员工和他所有下属的重要度的 总和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：employees = [[1,5,[2,3]],[2,3,[]],[3,3,[]]], id = 1
// 输出：11
// 解释：
// 员工 1 自身的重要度是 5 ，他有两个直系下属 2 和 3 ，而且 2 和 3 的重要度均为 3 。因此员工 1 的总重要度是 5 + 3 + 3 = 11 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：employees = [[1,2,[5]],[5,-3,[]]], id = 5
// 输出：-3
// 解释：员工 5 的重要度为 -3 并且没有直接下属。
// 因此，员工 5 的总重要度为 -3。
//
// 提示：
//
// - 1 <= employees.length <= 2000
//
// - 1 <= employees[i].id <= 2000
//
// - 所有的 employees[i].id 互不相同。
//
// - -100 <= employees[i].importance <= 100
//
// - 一名员工最多有一名直接领导，并可能有多名下属。
//
// - employees[i].subordinates 中的 ID 都有效。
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
 * class Employee {
 *     id: number
 *     importance: number
 *     subordinates: number[]
 *     constructor(id: number, importance: number, subordinates: number[]) {
 *         this.id = (id === undefined) ? 0 : id;
 *         this.importance = (importance === undefined) ? 0 : importance;
 *         this.subordinates = (subordinates === undefined) ? [] : subordinates;
 *     }
 * }
 */

function getImportance(employees: Employee[], id: number): number {
    const d = new Map<number, Employee>();
    // 用 Map 建立员工 id 到对象的快速索引
    for (const e of employees) {
        d.set(e.id, e);
    }
    const dfs = (i: number): number => {
        // 记录当前员工重要度并递归累加所有下属的贡献
        let s = d.get(i)!.importance;
        for (const j of d.get(i)!.subordinates) {
            s += dfs(j);
        }
        return s;
    };
    // 从给定员工 id 开始递归求解
    return dfs(id);
}
